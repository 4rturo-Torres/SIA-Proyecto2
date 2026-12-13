package com.example.demo.repositories;

import com.example.demo.entities.Product;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO Production.Product (" +
            "Name, ProductNumber, Color, MakeFlag, FinishedGoodsFlag, SafetyStockLevel, " +
            "ReorderPoint, StandardCost, ListPrice, DaysToManufacture, SellStartDate, " +
            "rowguid, ModifiedDate) " +
            "VALUES (" +
            ":name, :productNumber, :color, 1, 1, 500, " +
            "750, 0, :listPrice, 0, GETDATE(), " +
            "NEWID(), GETDATE())", nativeQuery = true)
    void insertarProductoNativo(
            @Param("name") String name,
            @Param("productNumber") String productNumber,
            @Param("color") String color, // <--- NUEVO PARÁMETRO
            @Param("listPrice") java.math.BigDecimal listPrice
    );
}