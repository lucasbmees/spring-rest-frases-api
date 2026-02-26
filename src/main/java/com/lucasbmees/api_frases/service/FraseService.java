package com.lucasbmees.api_frases.service;

import com.lucasbmees.api_frases.dto.FraseDTO;
import com.lucasbmees.api_frases.model.Frase;
import com.lucasbmees.api_frases.repository.FraseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FraseService {
    @Autowired
    private FraseRepository repositorio;

    public FraseDTO fraseAleatoria() {
        Frase f = repositorio.findFraseAleatoria();
        return new FraseDTO(f.getTitulo(), f.getFrase(), f.getPersonagem(), f.getPoster());
    }
}
