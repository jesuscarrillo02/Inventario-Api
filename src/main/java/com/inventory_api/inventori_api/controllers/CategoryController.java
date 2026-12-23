package com.inventory_api.inventori_api.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import com.inventory_api.inventori_api.dto.Response.CategoryResponse;
import com.inventory_api.inventori_api.dto.request.CategoryRequest;
import com.inventory_api.inventori_api.dto.request.CategoryStatusRequest;
import com.inventory_api.inventori_api.services.CategoryService;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    // Crear categoría
    @PostMapping
    public ResponseEntity<CategoryResponse> create(
            @Valid @RequestBody CategoryRequest request) {

        CategoryResponse response = categoryService.create(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Listar categorías activas
    @GetMapping
    public ResponseEntity<List<CategoryResponse>> findAll() {

        List<CategoryResponse> response = categoryService.findAll();

        return ResponseEntity.ok(response);
    }

    // Buscar categoría por ID
    @GetMapping("/{id}")
    public ResponseEntity<CategoryResponse> findById(
            @PathVariable Long id) {

        CategoryResponse response = categoryService.findById(id);

        return ResponseEntity.ok(response);
    }

    // Actualizar categoría
    @PutMapping("/{id}")
    public ResponseEntity<CategoryResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody CategoryRequest request) {

        CategoryResponse response = categoryService.update(id, request);

        return ResponseEntity.ok(response);
    }

    // Actualizar estado de categoría
    @PatchMapping("/{id}/status")
    public ResponseEntity<CategoryResponse> updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody CategoryStatusRequest request) {

        CategoryResponse response = categoryService.updateStatus(
                id,
                request.active()
        );

        return ResponseEntity.ok(response);
    }

}
