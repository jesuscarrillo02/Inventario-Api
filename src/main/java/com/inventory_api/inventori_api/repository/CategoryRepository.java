package com.inventory_api.inventori_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.inventory_api.inventori_api.entity.Category;
import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    boolean existsByNameIgnoreCase(String name);//Comprueba si existe una categoría con ese nombre, ignorando mayúsculas.

    boolean existsByNameIgnoreCaseAndIdNot(String name, Long id);//	Comprueba duplicados excluyendo el ID de la categoría actual.

    List<Category> findAllByActiveTrueOrderByNameAsc();//Devuelve categorías activas ordenadas alfabéticamente.
}