package com.example.demo.repositories;

import com.example.demo.entities.VentaCabecera;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface VentaCabeceraRepository extends JpaRepository<VentaCabecera, Integer> {

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO Sales.SalesOrderHeader (" +
            "RevisionNumber, OrderDate, DueDate, ShipDate, Status, OnlineOrderFlag, " +
            "CustomerID, SalesPersonID, TerritoryID, BillToAddressID, ShipToAddressID, " +
            "ShipMethodID, SubTotal, TaxAmt, Freight) " +
            "VALUES (" +
            "8, GETDATE(), DATEADD(day, 12, GETDATE()), DATEADD(day, 7, GETDATE()), 1, 1, " +
            ":customerId, :salesPersonId, 1, 1, 1, " +
            ":shipMethodId, 0, 0, 0)", nativeQuery = true)
    void insertarOrdenNativa(
            @Param("customerId") Integer customerId,
            @Param("salesPersonId") Integer salesPersonId,
            @Param("shipMethodId") Integer shipMethodId
    );
}