package br.com.infnet.classificationService.domain.dtos;

import br.com.infnet.classificationService.domain.enums.ClassificationCategory;
import br.com.infnet.classificationService.domain.enums.RiskLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter@Setter
public class ClassificationResponse {
    private ClassificationCategory category;
    private double confidence;
    private RiskLevel riskLevel;
    private String rationale;

    public ClassificationResponse(ClassificationCategory category, double confidence, RiskLevel riskLevel, String rationale) {
        this.category = category;
        this.confidence = confidence;
        this.riskLevel = riskLevel;
        this.rationale = rationale;
    }

    public ClassificationCategory getCategory() {
        return category;
    }

    public void setCategory(ClassificationCategory category) {
        this.category = category;
    }

    public double getConfidence() {
        return confidence;
    }

    public void setConfidence(double confidence) {
        this.confidence = confidence;
    }

    public RiskLevel getRiskLevel() {
        return riskLevel;
    }

    public void setRiskLevel(RiskLevel riskLevel) {
        this.riskLevel = riskLevel;
    }

    public String getRationale() {
        return rationale;
    }

    public void setRationale(String rationale) {
        this.rationale = rationale;
    }
}
