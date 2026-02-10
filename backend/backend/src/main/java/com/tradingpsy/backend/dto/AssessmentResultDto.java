package com.tradingpsy.backend.dto;

import com.tradingpsy.backend.model.ColorType;
import java.time.LocalDateTime;

public class AssessmentResultDto {
    private ColorType primaryType;
    private ColorType secondaryType;
    private LocalDateTime timestamp;

    public AssessmentResultDto() {
    }

    public AssessmentResultDto(ColorType primaryType, ColorType secondaryType, LocalDateTime timestamp) {
        this.primaryType = primaryType;
        this.secondaryType = secondaryType;
        this.timestamp = timestamp;
    }

    public ColorType getPrimaryType() {
        return primaryType;
    }

    public void setPrimaryType(ColorType primaryType) {
        this.primaryType = primaryType;
    }

    public ColorType getSecondaryType() {
        return secondaryType;
    }

    public void setSecondaryType(ColorType secondaryType) {
        this.secondaryType = secondaryType;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
