package com.inventory_api.inventori_api.services;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.inventory_api.inventori_api.dto.Response.CategoryResponse;
import com.inventory_api.inventori_api.dto.request.CategoryRequest;
import com.inventory_api.inventori_api.entity.Category;
import com.inventory_api.inventori_api.exception.DuplicateResourceException;
import com.inventory_api.inventori_api.exception.ResourceNotFoundException;
import com.inventory_api.inventori_api.mapper.CategoryMapper;
import com.inventory_api.inventori_api.repository.CategoryRepository;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    public CategoryService(CategoryRepository categoryRepository, CategoryMapper categoryMapper) {
        this.categoryRepository = categoryRepository;
        this.categoryMapper = categoryMapper;
    }

    //Crear un registro
    @Transactional
    public CategoryResponse create(CategoryRequest request) {

        String name = request.name().trim();// Normalizar nombre
        if (categoryRepository.existsByNameIgnoreCase(name)) {
            throw new DuplicateResourceException( "A category with this name already exists");
        }

        Category category = categoryMapper.toEntity(request); // Convertir Request a Entity
        category.setName(name); // Asignar nombre normalizado
        Category savedCategory = categoryRepository.save(category);  // Persistir categoría
        return categoryMapper.toResponse(savedCategory);// Convertir Entity a Response
    }

    //Buscar todos los registros
    @Transactional(readOnly = true)
    public List<CategoryResponse> findAll() {
        return categoryRepository.findAllByActiveTrueOrderByNameAsc()
            .stream()
            .map(categoryMapper::toResponse)
            .toList();
    }

    //buscar por ID
    @Transactional(readOnly = true)
    public CategoryResponse findById(Long id) {
        Category category = categoryRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Category not found with id: " + id
            ));
        return categoryMapper.toResponse(category);
    }

    //actualizar un registro
    @Transactional
    public CategoryResponse update(Long id, CategoryRequest request) {

        Category category = categoryRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "El ID de esta categoria no fue encontrado: " + id
        ));

        String name = request.name().trim();
        if (categoryRepository.existsByNameIgnoreCaseAndIdNot(name, id)) {
            throw new DuplicateResourceException("Este nombre ya es usado en otra categoria");
        }

        category.setName(name);
        category.setDescription(request.description());
        Category updatedCategory = categoryRepository.save(category);
        return categoryMapper.toResponse(updatedCategory);
    }

    //actualizar el estado de un registro
    @Transactional
    public CategoryResponse updateStatus(Long id, boolean active) {
        return null;

    }
}