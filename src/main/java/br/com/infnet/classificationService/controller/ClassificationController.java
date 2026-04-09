package br.com.infnet.classificationService.controller;

import br.com.infnet.classificationService.domain.dtos.ClassificationRequest;
import br.com.infnet.classificationService.domain.dtos.ClassificationResponse;
import br.com.infnet.classificationService.service.ClassificationService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/classifications")
public class ClassificationController {
    private final ClassificationService classificationService;

    public ClassificationController(ClassificationService classificationService) {
        this.classificationService = classificationService;
    }

    @PostMapping("/analyze")
    public ClassificationResponse analyze(@Valid @RequestBody ClassificationRequest request){
        return classificationService.analyze(request);
    }
}
