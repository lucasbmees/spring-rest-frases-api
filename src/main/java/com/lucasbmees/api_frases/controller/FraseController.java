package com.lucasbmees.api_frases.controller;

import com.lucasbmees.api_frases.dto.FraseDTO;
import com.lucasbmees.api_frases.service.FraseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FraseController {
    @Autowired
    FraseService fraseService;


    @GetMapping("/series/frases")
    public FraseDTO fraseAleatoria() {
        return fraseService.fraseAleatoria();
    }

}
