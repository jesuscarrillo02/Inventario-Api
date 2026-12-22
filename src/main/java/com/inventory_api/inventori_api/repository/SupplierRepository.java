package com.inventory_api.inventori_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.inventory_api.inventori_api.entity.Supplier;
import java.util.List;

public interface SupplierRepository extends  JpaRepository<Supplier, Long>{
    boolean existsByRut(String rut);

    boolean existsByRutAndIdNot(String rut, Long id);

    List<Supplier> findAllByActiveTrueOrderByNameAsc();
}