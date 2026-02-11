package com.hidrogo.apimitalla.repository;

import com.hidrogo.apimitalla.entity.Talla;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TallaRepository extends JpaRepository<Talla, Integer> {

    // Busca por el nombre de la persona (ej: "María") sin importar mayúsculas
    Page<Talla> findByNombreContainingIgnoreCase(String nombre, Pageable pageable);

    // OPCIONAL: Como tienes un campo "activo", si quisieras buscar solo los NO eliminados,
    // podrías usar este otro metodo en el futuro:
    // Page<Talla> findByNombreContainingIgnoreCaseAndActivoTrue(String nombre, Pageable pageable);
}