package com.tradingpsy.backend.dto;

import java.util.List;

public class QuestionDto {
    private Long id;
    private String text;
    private String category;
    private List<AnswerOptionDto> options;

    public QuestionDto() {
    }

    public QuestionDto(Long id, String text, String category, List<AnswerOptionDto> options) {
        this.id = id;
        this.text = text;
        this.category = category;
        this.options = options;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public List<AnswerOptionDto> getOptions() {
        return options;
    }

    public void setOptions(List<AnswerOptionDto> options) {
        this.options = options;
    }
}
