package com.tradingpsy.backend.endpoint;

import com.tradingpsy.backend.dto.AssessmentResponseDto;
import com.tradingpsy.backend.dto.AssessmentResultDto;
import com.tradingpsy.backend.dto.QuestionDto;
import com.tradingpsy.backend.dto.SubmitAssessmentRequest;
import com.tradingpsy.backend.entity.User;
import com.tradingpsy.backend.service.AssessmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller for handling assessment-related operations.
 */
@RestController
@RequestMapping("/api/assessment")
public class AssessmentController {

    private final AssessmentService assessmentService;

    public AssessmentController(AssessmentService assessmentService) {
        this.assessmentService = assessmentService;
    }

    /**
     * Retrieves the list of questions for the assessment.
     *
     * @return the list of questions wrapped in a ResponseEntity
     */
    @GetMapping
    public ResponseEntity<List<QuestionDto>> getQuestionnaire() {
        return ResponseEntity.ok(assessmentService.getQuestionnaire());
    }

    /**
     * Submits the user's assessment answers and calculates the result.
     *
     * @param user    the authenticated user submitting the assessment
     * @param request the request containing the selected answers
     * @return the assessment result wrapped in a ResponseEntity
     */
    @PostMapping
    public ResponseEntity<AssessmentResponseDto> submitAssessment(
            @AuthenticationPrincipal(errorOnInvalidType = false) User user,
            @RequestBody SubmitAssessmentRequest request) {
        return ResponseEntity.ok(assessmentService.submitAssessment(user, request));
    }

    /**
     * Retrieves the latest assessment result for the authenticated user.
     *
     * @param user the authenticated user
     * @return the assessment result or 404 if not found
     */
    @GetMapping("/latest")
    public ResponseEntity<AssessmentResponseDto> getLatestResult(
            @AuthenticationPrincipal(errorOnInvalidType = false) User user) {
        AssessmentResponseDto result = assessmentService.getLatestResult(user);
        if (result == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(result);
    }
}
