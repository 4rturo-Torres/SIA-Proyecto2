package com.example.demo.repositories;

import com.example.demo.entities.ReporteVentaDTO;
import com.example.demo.entities.Venta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface VentaRepository extends JpaRepository<Venta, Integer> {

    @Query(value = "SELECT " +
            "COALESCE(p.Name, cPer.FirstName + ' ' + cPer.LastName, ePer.FirstName + ' ' + ePer.LastName, sm.Name, 'General') AS nombre, " +
            "SUM(sod.LineTotal) AS totalVendido, " +
            "SUM(sod.OrderQty) AS cantidadVendida " +
            "FROM Sales.SalesOrderDetail sod " +
            "JOIN Sales.SalesOrderHeader soh ON sod.SalesOrderID = soh.SalesOrderID " +
            "LEFT JOIN Production.Product p ON sod.ProductID = p.ProductID " +
            "LEFT JOIN Sales.Customer c ON soh.CustomerID = c.CustomerID " +
            "LEFT JOIN Person.Person cPer ON c.PersonID = cPer.BusinessEntityID " + // Nombre del cliente
            "LEFT JOIN HumanResources.Employee e ON soh.SalesPersonID = e.BusinessEntityID " +
            "LEFT JOIN Person.Person ePer ON e.BusinessEntityID = ePer.BusinessEntityID " + // Nombre del empleado
            "LEFT JOIN Purchasing.ShipMethod sm ON soh.ShipMethodID = sm.ShipMethodID " +
            "WHERE (:producto IS NULL OR p.Name LIKE %:producto%) " +
            "AND (:cliente IS NULL OR (cPer.FirstName + ' ' + cPer.LastName) LIKE %:cliente%) " +
            "AND (:empleado IS NULL OR (ePer.FirstName + ' ' + ePer.LastName) LIKE %:empleado%) " +
            "AND (:transportista IS NULL OR sm.Name LIKE %:transportista%) " +
            "AND (:fechaInicio IS NULL OR soh.OrderDate >= :fechaInicio) " +
            "AND (:fechaFin IS NULL OR soh.OrderDate <= :fechaFin) " +
            "GROUP BY COALESCE(p.Name, cPer.FirstName + ' ' + cPer.LastName, ePer.FirstName + ' ' + ePer.LastName, sm.Name, 'General') " +
            "ORDER BY totalVendido DESC", nativeQuery = true)
    List<ReporteVentaDTO> generarReporte(
            @Param("producto") String producto,
            @Param("cliente") String cliente,
            @Param("empleado") String empleado,
            @Param("transportista") String transportista,
            @Param("fechaInicio") LocalDate fechaInicio,
            @Param("fechaFin") LocalDate fechaFin
    );
}