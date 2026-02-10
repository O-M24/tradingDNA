package com.tradingpsy.backend.dto;

import com.tradingpsy.backend.model.ColorType;

public class AnswerOptionDto {
    private Long id;
    private String text;
    private ColorType colorType;

    public AnswerOptionDto() {
    }

    public AnswerOptionDto(Long id, String text, ColorType colorType) {
        this.id = id;
        this.text = text;
        this.colorType = colorType;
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

    public ColorType getColorType() {
        return colorType;
    }

    public void setColorType(ColorType colorType) {
        this.colorType = colorType;
    }
}
