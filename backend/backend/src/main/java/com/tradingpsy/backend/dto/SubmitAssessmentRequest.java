package com.tradingpsy.backend.dto;

import java.util.List;

public class SubmitAssessmentRequest {
    private List<SelectedAnswer> answers;

    public SubmitAssessmentRequest() {
    }

    public List<SelectedAnswer> getAnswers() {
        return answers;
    }

    public void setAnswers(List<SelectedAnswer> answers) {
        this.answers = answers;
    }
}
