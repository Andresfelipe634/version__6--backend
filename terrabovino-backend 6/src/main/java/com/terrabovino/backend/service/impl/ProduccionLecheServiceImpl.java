package com.terrabovino.backend.service.impl;

import com.terrabovino.backend.dto.request.ProduccionLecheRequestDTO;
import com.terrabovino.backend.dto.response.ProduccionLecheResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.Bovino;
import com.terrabovino.backend.model.ProduccionLeche;
import com.terrabovino.backend.repository.BovinoRepository;
import com.terrabovino.backend.repository.ProduccionLecheRepository;
import com.terrabovino.backend.service.ProduccionLecheService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ProduccionLecheServiceImpl implements ProduccionLecheService {

    private final ProduccionLecheRepository produccionLecheRepository;
    private final BovinoRepository bovinoRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ProduccionLecheResponseDTO> obtenerTodas() {
        return produccionLecheRepository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProduccionLecheResponseDTO> obtenerPorBovino(Long bovinoId) {
        return produccionLecheRepository.findByBovinoId(bovinoId).stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public ProduccionLecheResponseDTO registrarProduccion(ProduccionLecheRequestDTO request) {
        Bovino bovino = bovinoRepository.findById(request.getBovinoId())
                .orElseThrow(() -> new ResourceNotFoundException("Bovino no encontrado con ID: " + request.getBovinoId()));

        BigDecimal total = request.getLitrosTotal();
        if (total == null && request.getLitrosManana() != null && request.getLitrosTarde() != null) {
            total = request.getLitrosManana().add(request.getLitrosTarde());
        }

        ProduccionLeche pl = ProduccionLeche.builder()
                .bovino(bovino)
                .fechaOrdeno(request.getFechaOrdeno())
                .litrosManana(request.getLitrosManana())
                .litrosTarde(request.getLitrosTarde())
                .litrosTotal(total)
                .grasaPorcentaje(request.getGrasaPorcentaje())
                .proteinaPorcentaje(request.getProteinaPorcentaje())
                .conteoCelulasSomaticas(request.getConteoCelulasSomaticas())
                .build();

        return mapToDTO(produccionLecheRepository.save(pl));
    }

    private ProduccionLecheResponseDTO mapToDTO(ProduccionLeche pl) {
        return ProduccionLecheResponseDTO.builder()
                .id(pl.getId())
                .bovinoId(pl.getBovino() != null ? pl.getBovino().getId() : null)
                .bovinoArete(pl.getBovino() != null ? pl.getBovino().getNumeroArete() : null)
                .fechaOrdeno(pl.getFechaOrdeno())
                .litrosManana(pl.getLitrosManana())
                .litrosTarde(pl.getLitrosTarde())
                .litrosTotal(pl.getLitrosTotal())
                .grasaPorcentaje(pl.getGrasaPorcentaje())
                .proteinaPorcentaje(pl.getProteinaPorcentaje())
                .conteoCelulasSomaticas(pl.getConteoCelulasSomaticas())
                .build();
    }
}
