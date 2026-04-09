package br.com.infnet.classificationService.domain.dtos;

import br.com.infnet.classificationService.domain.enums.UrgencyLevel;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter@Setter
public class ClassificationRequest {
    @NotBlank@Size(max = 2000)
    private String description;
    @NotNull
    private LocalDateTime occurredAt;
    @NotNull@DecimalMin(value="-90.0")@DecimalMax(value = "90.0")
    private Double latitude;
    @NotNull@DecimalMin(value="-180.0")@DecimalMax(value = "180.0")
    private Double longitude;
    @NotNull
    private UrgencyLevel urgencyLevel;

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getOccurredAt() {
        return occurredAt;
    }

    public void setOccurredAt(LocalDateTime occurredAt) {
        this.occurredAt = occurredAt;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public UrgencyLevel getUrgencyLevel() {
        return urgencyLevel;
    }

    public void setUrgencyLevel(UrgencyLevel urgencyLevel) {
        this.urgencyLevel = urgencyLevel;
    }
}
