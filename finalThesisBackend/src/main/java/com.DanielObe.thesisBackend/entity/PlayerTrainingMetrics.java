package com.DanielObe.thesisBackend.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "player_training_metrics")
public class PlayerTrainingMetrics {

    @EmbeddedId
    private PlayerTrainingMetricsId id;

    @Column(name = "rpe")
    private Integer rpe;

    @Column(name = "distance_km")
    private BigDecimal distanceKm;

    @Column(name = "sprints")
    private Integer sprints;

    @Column(name = "notes")
    private String notes;

    public PlayerTrainingMetrics() {
    }

    public PlayerTrainingMetricsId getId() {
        return id;
    }

    public void setId(PlayerTrainingMetricsId id) {
        this.id = id;
    }

    public Integer getRpe() {
        return rpe;
    }

    public void setRpe(Integer rpe) {
        this.rpe = rpe;
    }

    public BigDecimal getDistanceKm() {
        return distanceKm;
    }

    public void setDistanceKm(BigDecimal distanceKm) {
        this.distanceKm = distanceKm;
    }

    public Integer getSprints() {
        return sprints;
    }

    public void setSprints(Integer sprints) {
        this.sprints = sprints;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}