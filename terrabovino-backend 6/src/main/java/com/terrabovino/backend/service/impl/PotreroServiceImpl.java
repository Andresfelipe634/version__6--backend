package com.terrabovino.backend.service.impl;

import com.terrabovino.backend.dto.request.PotreroRequestDTO;
import com.terrabovino.backend.dto.response.PotreroResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.Finca;
import com.terrabovino.backend.model.Potrero;
import com.terrabovino.backend.repository.FincaRepository;
import com.terrabovino.backend.repository.PotreroRepository;
import com.terrabovino.backend.service.PotreroService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class PotreroServiceImpl implements PotreroService {

    private final PotreroRepository potreroRepository;
    private final FincaRepository fincaRepository;

    @Override
    @Transactional(readOnly = true)
    public List<PotreroResponseDTO> obtenerTodos() {
        return potreroRepository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<PotreroResponseDTO> obtenerPorFinca(Long fincaId) {
        return potreroRepository.findByFincaId(fincaId).stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public PotreroResponseDTO crear(PotreroRequestDTO request) {
        Finca finca = fincaRepository.findById(request.getFincaId())
                .orElseThrow(() -> new ResourceNotFoundException("Finca no encontrada"));

        Potrero p = Potrero.builder()
                .finca(finca)
                .nombre(request.getNombre())
                .codigoPotrero(request.getCodigoPotrero())
                .areaHectareas(request.getAreaHectareas())
                .tipoPasto(request.getTipoPasto())
                .capacidadBovinos(request.getCapacidadBovinos())
                .estado(request.getEstado() != null ? request.getEstado() : "Disponible")
                .observaciones(request.getObservaciones())
                .build();

        return mapToDTO(potreroRepository.save(p));
    }

    private PotreroResponseDTO mapToDTO(Potrero p) {
        return PotreroResponseDTO.builder()
                .id(p.getId())
                .fincaId(p.getFinca() != null ? p.getFinca().getId() : null)
                .fincaNombre(p.getFinca() != null ? p.getFinca().getNombre() : null)
                .nombre(p.getNombre())
                .codigoPotrero(p.getCodigoPotrero())
                .areaHectareas(p.getAreaHectareas())
                .tipoPasto(p.getTipoPasto())
                .capacidadBovinos(p.getCapacidadBovinos())
                .estado(p.getEstado())
                .observaciones(p.getObservaciones())
                .build();
    }
}
