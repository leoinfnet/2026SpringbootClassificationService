package br.com.infnet.classificationService.service;

import br.com.infnet.classificationService.domain.dtos.ClassificationRequest;
import br.com.infnet.classificationService.domain.dtos.ClassificationResponse;
import br.com.infnet.classificationService.domain.enums.ClassificationCategory;
import br.com.infnet.classificationService.domain.enums.RiskLevel;
import br.com.infnet.classificationService.domain.enums.UrgencyLevel;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class ClassificationService {
    public ClassificationResponse analyze(ClassificationRequest request) {
        String text = request.getDescription().toLowerCase(Locale.ROOT);

        ClassificationCategory category = ClassificationCategory.UNKNOWN;
        double confidence = 0.55;
        RiskLevel riskLevel = RiskLevel.MEDIUM;
        String rationale = "No strong indicators were found. The event remains under uncertain classification.";

        if (containsAny(text, "drone", "quadricoptero", "quadcopter")) {
            category = ClassificationCategory.DRONE;
            confidence = 0.91;
            riskLevel = request.getUrgencyLevel() == UrgencyLevel.HIGH ? RiskLevel.MEDIUM : RiskLevel.LOW;
            rationale = "The report contains terms commonly associated with civilian or commercial drones.";
        } else if (containsAny(text, "aviao", "avião", "helicoptero", "helicóptero", "jet")) {
            category = ClassificationCategory.AIRCRAFT;
            confidence = 0.89;
            riskLevel = RiskLevel.LOW;
            rationale = "The description suggests characteristics compatible with known aircraft activity.";
        } else if (containsAny(text, "meteoro", "cometa", "estrela cadente", "meteor")) {
            category = ClassificationCategory.NATURAL_PHENOMENON;
            confidence = 0.87;
            riskLevel = RiskLevel.LOW;
            rationale = "The sighting contains elements compatible with natural luminous atmospheric or astronomical events.";
        } else if (containsAny(text, "triangular", "pairando", "sem ruido", "sem ruído", "mudanca brusca", "mudança brusca")) {
            category = ClassificationCategory.UNKNOWN;
            confidence = 0.72;
            riskLevel = request.getUrgencyLevel() == UrgencyLevel.HIGH ? RiskLevel.HIGH : RiskLevel.MEDIUM;
            rationale = "The event includes unusual movement or shape patterns that do not clearly match common explanations.";
        }

        if (request.getUrgencyLevel() == UrgencyLevel.HIGH
                && category == ClassificationCategory.UNKNOWN) {
            category = ClassificationCategory.POTENTIAL_THREAT;
            confidence = Math.max(confidence, 0.78);
            riskLevel = RiskLevel.HIGH;
            rationale = "The sighting combines high urgency with anomalous characteristics, requiring priority evaluation.";
        }

        return new ClassificationResponse(category, confidence, riskLevel, rationale);
    }

    private boolean containsAny(String text, String... keywords) {
        for (String keyword : keywords) {
            if (text.contains(keyword)) {
                return true;
            }
        }
        return false;
    }


}
