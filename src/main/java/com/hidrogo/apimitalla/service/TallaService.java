package com.hidrogo.apimitalla.service;

import com.hidrogo.apimitalla.entity.Talla;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TallaService {

    Page<Talla> findAll(Pageable pageable);

    Page<Talla> search(String texto, Pageable pageable);

    Talla findById(Integer id); // Ojo: Aquí cambiamos Long por Integer

    Talla create(Talla talla);

    Talla update(Integer id, Talla talla); // Aquí también Integer

    void deleteById(Integer id); // Y aquí también
}