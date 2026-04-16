package br.com.infnet.classificationService.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/classification-rules")
public class ClassificationRulesController {
    @Value("${eureka.instance.instance-id}")
    private String appId;


    @GetMapping("categories")
    public List<String> listCategories(){
        return List.of(
                "LUZ_NO_CEU",
                "OBJETO_METALICO",
                "FENOMENO_ATMOSFERICO",
                "DRONE",
                "AERONAVE_CONHECIDA",
                "NAO_IDENTIFICADO"
        );
    }
    @GetMapping("/risk-levels")
    public List<String> listRiskLevels() {
        return List.of(
                "LOW",
                "MEDIUM",
                "HIGH",
                "CRITICAL",
                "Classificado pela instancia" + appId
        );
    }

    @GetMapping("/explanations")
    public Map<String, String> listExplanations() {
        return Map.of(
                "LUZ_NO_CEU", "Fenômeno luminoso sem evidência de estrutura física clara.",
                "OBJETO_METALICO", "Relato ou evidência sugere corpo sólido com aparência metálica.",
                "FENOMENO_ATMOSFERICO", "Padrões compatíveis com evento natural ou meteorológico.",
                "DRONE", "Características sugerem aeronave remota de pequeno ou médio porte.",
                "AERONAVE_CONHECIDA", "Comportamento compatível com tráfego aéreo conhecido.",
                "NAO_IDENTIFICADO", "Não foi possível enquadrar com confiança nas categorias conhecidas."
        );
    }





}
