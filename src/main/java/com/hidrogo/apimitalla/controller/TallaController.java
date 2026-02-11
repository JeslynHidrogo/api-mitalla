package com.hidrogo.apimitalla.controller;

import com.hidrogo.apimitalla.entity.Talla;
import com.hidrogo.apimitalla.service.TallaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tallas") // URL de prueba: localhost:8080/api/tallas
public class TallaController {

    @Autowired
    private TallaService service;

    @GetMapping
    public Page<Talla> getAll(
            @RequestParam(required = false) String search,
            @PageableDefault(size = 10, sort = "id") Pageable pageable
    ) {
        // Llama a tu servicio que ya tiene la lógica de buscar por nombre o devolver todo
        return service.search(search, pageable);
    }

    @GetMapping("/{id}")
    public Talla getById(@PathVariable Integer id) { // ID es Integer
        return service.findById(id);
    }

    @PostMapping
    public ResponseEntity<Talla> create(@RequestBody Talla talla) {
        Talla created = service.create(talla);
        return ResponseEntity.status(201).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Talla> update(@PathVariable Integer id, @RequestBody Talla talla) {
        // En el service ya implementamos la actualización de todos los campos (prenda, relación, etc.)
        return ResponseEntity.ok(service.update(id, talla));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}