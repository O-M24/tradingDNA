package com.tradingpsy.backend.dto;

import com.tradingpsy.backend.model.ColorType;

public class AssessmentResponseDto {
    private String archetypeName;
    private ColorType primaryColor;
    private ColorType secondaryColor;
    private String description;
    private String superpower;
    private String weakness;
    private String advice;
    private java.util.Map<ColorType, Integer> scores;

    public AssessmentResponseDto() {
    }

    public AssessmentResponseDto(String archetypeName, ColorType primaryColor, ColorType secondaryColor,
            String description, String superpower, String weakness, String advice,
            java.util.Map<ColorType, Integer> scores) {
        this.archetypeName = archetypeName;
        this.primaryColor = primaryColor;
        this.secondaryColor = secondaryColor;
        this.description = description;
        this.superpower = superpower;
        this.weakness = weakness;
        this.advice = advice;
        this.scores = scores;
    }

    public String getArchetypeName() {
        return archetypeName;
    }

    public void setArchetypeName(String archetypeName) {
        this.archetypeName = archetypeName;
    }

    public ColorType getPrimaryColor() {
        return primaryColor;
    }

    public void setPrimaryColor(ColorType primaryColor) {
        this.primaryColor = primaryColor;
    }

    public ColorType getSecondaryColor() {
        return secondaryColor;
    }

    public void setSecondaryColor(ColorType secondaryColor) {
        this.secondaryColor = secondaryColor;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getSuperpower() {
        return superpower;
    }

    public void setSuperpower(String superpower) {
        this.superpower = superpower;
    }

    public String getWeakness() {
        return weakness;
    }

    public void setWeakness(String weakness) {
        this.weakness = weakness;
    }

    public String getAdvice() {
        return advice;
    }

    public void setAdvice(String advice) {
        this.advice = advice;
    }

    public java.util.Map<ColorType, Integer> getScores() {
        return scores;
    }

    public void setScores(java.util.Map<ColorType, Integer> scores) {
        this.scores = scores;
    }
}
