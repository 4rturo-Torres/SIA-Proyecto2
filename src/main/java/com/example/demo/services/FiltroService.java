package com.example.demo.services;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FiltroService {

    @PersistenceContext
    private EntityManager entityManager;

    // Consultas para llenar los <select> iniciales
    public List<String> getClientes() {
        return entityManager.createNativeQuery(
                        "SELECT p.FirstName + ' ' + p.LastName " +
                                "FROM Sales.Customer c " +
                                "JOIN Person.Person p ON c.PersonID = p.BusinessEntityID " +
                                "WHERE p.FirstName IS NOT NULL AND p.LastName IS NOT NULL", String.class)
                .setMaxResults(100) // Solo los primeros 100 para el select inicial
                .getResultList();
    }

    public List<String> getEmpleados() {
        return entityManager.createNativeQuery(
                        "SELECT p.FirstName + ' ' + p.LastName " +
                                "FROM HumanResources.Employee e " +
                                "JOIN Person.Person p ON e.BusinessEntityID = p.BusinessEntityID " +
                                "WHERE p.FirstName IS NOT NULL AND p.LastName IS NOT NULL", String.class)
                .getResultList();
    }

    public List<String> getTransportistas() {
        return entityManager.createNativeQuery("SELECT Name FROM Purchasing.ShipMethod", String.class).getResultList();
    }

    public List<String> getProductos() {
        return entityManager.createNativeQuery("SELECT Name FROM Production.Product WHERE Name IS NOT NULL", String.class).getResultList();
    }

    public List<String> buscarClientes(String query) {
        if (query == null || query.trim().isEmpty()) return getClientes(); // Si está vacío, devuelve los primeros 100

        return entityManager.createNativeQuery(
                        "SELECT TOP 50 p.FirstName + ' ' + p.LastName " + // Usamos TOP en lugar de setMaxResults
                                "FROM Sales.Customer c " +
                                "JOIN Person.Person p ON c.PersonID = p.BusinessEntityID " +
                                "WHERE p.FirstName IS NOT NULL AND p.LastName IS NOT NULL " +
                                "AND (p.FirstName + ' ' + p.LastName) LIKE :q", String.class)
                .setParameter("q", "%" + query + "%")
                .getResultList();
    }

    public List<String> buscarEmpleados(String query) {
        if (query == null || query.trim().isEmpty()) return getEmpleados();

        return entityManager.createNativeQuery(
                        "SELECT TOP 50 p.FirstName + ' ' + p.LastName " +
                                "FROM HumanResources.Employee e " +
                                "JOIN Person.Person p ON e.BusinessEntityID = p.BusinessEntityID " +
                                "WHERE p.FirstName IS NOT NULL AND p.LastName IS NOT NULL " +
                                "AND (p.FirstName + ' ' + p.LastName) LIKE :q", String.class)
                .setParameter("q", "%" + query + "%")
                .getResultList();
    }
}