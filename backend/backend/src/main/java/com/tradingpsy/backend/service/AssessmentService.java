package com.tradingpsy.backend.service;

import com.tradingpsy.backend.dto.*;
import com.tradingpsy.backend.entity.AnswerOption;
import com.tradingpsy.backend.entity.AssessmentResult;
import com.tradingpsy.backend.entity.Question;
import com.tradingpsy.backend.entity.User;
import com.tradingpsy.backend.model.Archetype;
import com.tradingpsy.backend.model.ColorType;
import com.tradingpsy.backend.repository.AnswerOptionRepository;
import com.tradingpsy.backend.repository.ArchetypeRepository;
import com.tradingpsy.backend.repository.AssessmentAnswerRepository;
import com.tradingpsy.backend.repository.AssessmentResultRepository;
import com.tradingpsy.backend.repository.QuestionRepository;
import com.tradingpsy.backend.entity.AssessmentAnswer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Service class for handling assessment logic.
 */
@Service
public class AssessmentService {

    private static final Logger logger = LoggerFactory.getLogger(AssessmentService.class);

    private final QuestionRepository questionRepository;
    private final AssessmentResultRepository resultRepository;
    private final AnswerOptionRepository answerOptionRepository;

    private final ArchetypeRepository archetypeRepository;
    private final AssessmentAnswerRepository assessmentAnswerRepository;

    public AssessmentService(QuestionRepository questionRepository, AssessmentResultRepository resultRepository,
            AnswerOptionRepository answerOptionRepository, ArchetypeRepository archetypeRepository,
            AssessmentAnswerRepository assessmentAnswerRepository) {
        this.questionRepository = questionRepository;
        this.resultRepository = resultRepository;
        this.answerOptionRepository = answerOptionRepository;
        this.archetypeRepository = archetypeRepository;
        this.assessmentAnswerRepository = assessmentAnswerRepository;
    }

    /**
     * Retrieves the full questionnaire sorted by the defined order.
     *
     * @return a list of QuestionDto objects representing the questionnaire
     */
    public List<QuestionDto> getQuestionnaire() {
        logger.debug("Fetching questionnaire...");
        // Fetch questions and sort by sortOrder
        List<Question> questions = questionRepository.findAllByOrderBySortOrderAsc();

        // Map to DTOs
        return questions.stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    /**
     * Processes the user's answers and calculates the assessment result (Trading
     * Archetype).
     *
     * @param user    the user submitting the assessment
     * @param request the submission request containing selected answers
     * @return the calculated AssessmentResponseDto containing archetype feedback
     */
    public AssessmentResponseDto submitAssessment(User user, SubmitAssessmentRequest request) {
        logger.info("Processing assessment submission for user: {}", user != null ? user.getEmail() : "anonymous");

        Map<ColorType, Integer> scores = new HashMap<>();
        List<AnswerOption> selectedOptions = new ArrayList<>();

        for (SelectedAnswer selectedAnswer : request.getAnswers()) {
            AnswerOption option = answerOptionRepository.findById(selectedAnswer.getAnswerId())
                    .orElseThrow(
                            () -> new IllegalArgumentException("Invalid answer ID: " + selectedAnswer.getAnswerId()));

            scores.put(option.getColorType(), scores.getOrDefault(option.getColorType(), 0) + 1);
            selectedOptions.add(option);
        }

        // Sort by value descending
        List<Map.Entry<ColorType, Integer>> sortedEntries = new ArrayList<>(scores.entrySet());
        sortedEntries.sort(Map.Entry.<ColorType, Integer>comparingByValue().reversed());

        ColorType primary = null;
        ColorType secondary = null;

        if (!sortedEntries.isEmpty()) {
            primary = sortedEntries.get(0).getKey();
            int primaryScore = sortedEntries.get(0).getValue();

            if (sortedEntries.size() > 1) {
                secondary = sortedEntries.get(1).getKey();
                int secondaryScore = sortedEntries.get(1).getValue();

                // Calculate total votes (sum of all scores)
                int totalVotes = scores.values().stream().mapToInt(Integer::intValue).sum();

                // Threshold is 15% of total votes
                double threshold = totalVotes * 0.15;

                // If the gap between Primary and Secondary is larger than the threshold,
                // it's a PURE type (secondary becomes null).
                if ((primaryScore - secondaryScore) > threshold) {
                    logger.info("Gap ({}) > Threshold ({}). Converting to Pure Type: {}",
                            (primaryScore - secondaryScore), threshold, primary);
                    secondary = null;
                } else {
                    logger.info("Gap ({}) <= Threshold ({}). Adjusted to Hybrid Type: {} + {}",
                            (primaryScore - secondaryScore), threshold, primary, secondary);
                }
            }
        } else {
            throw new IllegalArgumentException("No valid answers provided");
        }

        // Only save results if user is authenticated
        if (user != null) {
            AssessmentResult result = new AssessmentResult();
            result.setUser(user);
            result.setPrimaryType(primary);
            result.setSecondaryType(secondary);
            result.setTimestamp(LocalDateTime.now());

            resultRepository.save(result);
            logger.info("Assessment saved for user: {}. Result: Primary={}, Secondary={}", user.getEmail(), primary,
                    secondary);

            // Save individual answers
            for (AnswerOption option : selectedOptions) {
                AssessmentAnswer answer = new AssessmentAnswer(result, option.getQuestion(), option);
                assessmentAnswerRepository.save(answer);
            }
        } else {
            logger.info("Anonymous assessment completed. Result: Primary={}, Secondary={}", primary, secondary);
        }

        // Lookup Archetype
        Archetype archetype = findArchetype(primary, secondary);

        return new AssessmentResponseDto(
                archetype.getName(),
                primary,
                secondary,
                archetype.getDescription(),
                archetype.getSuperpower(),
                archetype.getWeakness(),
                archetype.getAdvice(),
                scores);
    }

    /**
     * Retrieves the latest assessment result for a specific user.
     *
     * @param user the authenticated user
     * @return the AssessmentResponseDto if found, otherwise null
     */
    public AssessmentResponseDto getLatestResult(User user) {
        return resultRepository.findTopByUserOrderByTimestampDesc(user)
                .map(result -> {
                    // Fetch answers to reconstruct scores
                    List<AssessmentAnswer> answers = assessmentAnswerRepository
                            .findByAssessmentResultId(result.getId());
                    Map<ColorType, Integer> scores = new HashMap<>();

                    for (AssessmentAnswer answer : answers) {
                        AnswerOption option = answer.getAnswerOption();
                        scores.put(option.getColorType(), scores.getOrDefault(option.getColorType(), 0) + 1);
                    }

                    // Lookup Archetype
                    Archetype archetype = findArchetype(result.getPrimaryType(), result.getSecondaryType());

                    return new AssessmentResponseDto(
                            archetype.getName(),
                            result.getPrimaryType(), // Use stored primary/secondary (already calculated logic)
                            result.getSecondaryType(),
                            archetype.getDescription(),
                            archetype.getSuperpower(),
                            archetype.getWeakness(),
                            archetype.getAdvice(),
                            scores);
                })
                .orElse(null);
    }

    private Archetype findArchetype(ColorType primary, ColorType secondary) {
        // 1. Try exact match (Primary + Secondary)
        return archetypeRepository.findByPrimaryColorAndSecondaryColor(primary, secondary)
                .or(() -> {
                    // 2. If not found, try Pure type (Primary + null)
                    return archetypeRepository.findByPrimaryColorAndSecondaryColor(primary, null);
                })
                .orElseThrow(() -> new IllegalStateException(
                        "No archetype found for colors: Primary=" + primary + ", Secondary=" + secondary));
    }

    /**
     * Maps a Question entity to a QuestionDto.
     *
     * @param question the Question entity
     * @return the QuestionDto
     */
    private QuestionDto mapToDto(Question question) {
        List<AnswerOptionDto> optionDtos = question.getOptions().stream()
                .map(opt -> new AnswerOptionDto(opt.getId(), opt.getText(), opt.getColorType()))
                .collect(Collectors.toList());
        return new QuestionDto(question.getId(), question.getText(), question.getCategory(), optionDtos);
    }
}
