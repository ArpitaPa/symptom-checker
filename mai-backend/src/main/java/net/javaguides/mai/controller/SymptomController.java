package net.javaguides.mai.controller;

import net.javaguides.mai.entity.Disease;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import net.javaguides.mai.repository.DiseaseRepository;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api")
public class SymptomController {
    @Autowired
    private DiseaseRepository diseaseRepository;

    @PostMapping("/check-disease")
    public String checkDisease(@RequestBody SymptomRequest request) {
        return diseaseRepository.findDiseaseBySymptoms(request.getSymptoms())
                .map(Disease::getName)
                .orElse("No matching disease found. Please consult a doctor.");
    }
}
