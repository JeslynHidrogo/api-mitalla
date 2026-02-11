package com.hidrogo.apimitalla.service.impl;

import com.hidrogo.apimitalla.entity.Talla;
import com.hidrogo.apimitalla.repository.TallaRepository;
import com.hidrogo.apimitalla.service.TallaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TallaServiceImpl implements TallaService {

    @Autowired
    private TallaRepository repository;

    @Override
    @Transactional(readOnly = true)
    public Page<Talla> findAll(Pageable pageable) {
        // En tu ejemplo esto retornaba null, aquí lo corregimos para que funcione
        return repository.findAll(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Talla> search(String texto, Pageable pageable) {
        if (texto == null || texto.isBlank()) {
            return repository.findAll(pageable);
        }
        // Este método busca por nombre ignorando mayúsculas (definido en el repository)
        return repository.findByNombreContainingIgnoreCase(texto, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Talla findById(Integer id) { // Cambiado a Integer
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Talla no encontrada con ID: " + id));
    }

    @Override
    @Transactional
    public Talla create(Talla talla) {
        // Si no envían el estado activo, lo ponemos en true por defecto
        if (talla.getActivo() == null) {
            talla.setActivo(true);
        }
        return repository.save(talla);
    }

    @Override
    @Transactional
    public Talla update(Integer id, Talla talla) { // Cambiado a Integer
        // 1. Buscamos el existente
        Talla existente = findById(id);

        // 2. Actualizamos sus campos con los datos nuevos
        existente.setNombre(talla.getNombre());
        existente.setRelacion(talla.getRelacion());
        existente.setPrenda(talla.getPrenda());
        existente.setTalla(talla.getTalla());   // El valor "30", "M", etc.
        existente.setNotas(talla.getNotas());
        existente.setActivo(talla.getActivo()); // Importante para la lógica de vigente/no vigente

        // 3. Guardamos los cambios
        return repository.save(existente);
    }

    @Override
    @Transactional
    public void deleteById(Integer id) { // Cambiado a Integer
        // Borrado físico (elimina la fila de la BD)
        repository.deleteById(id);
    }
}