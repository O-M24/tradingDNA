package com.tradingpsy.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "archetypes", uniqueConstraints = {
        @UniqueConstraint(columnNames = { "primary_color", "secondary_color" })
})
public class Archetype {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String headline;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String superpower;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String weakness;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String description;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String advice;

    @Enumerated(EnumType.STRING)
    @Column(name = "primary_color", nullable = false)
    private ColorType primaryColor;

    @Enumerated(EnumType.STRING)
    @Column(name = "secondary_color")
    private ColorType secondaryColor;

    public Archetype() {
    }

    public Archetype(String name, String headline, String description, String superpower, String weakness,
            String advice, ColorType primaryColor,
            ColorType secondaryColor) {
        this.name = name;
        this.headline = headline;
        this.description = description;
        this.superpower = superpower;
        this.weakness = weakness;
        this.advice = advice;
        this.primaryColor = primaryColor;
        this.secondaryColor = secondaryColor;
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getHeadline() {
        return headline;
    }

    public void setHeadline(String headline) {
        this.headline = headline;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAdvice() {
        return advice;
    }

    public void setAdvice(String advice) {
        this.advice = advice;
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
}
