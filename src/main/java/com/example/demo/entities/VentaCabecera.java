package com.example.demo.entities;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "SalesOrderHeader", schema = "Sales")
public class VentaCabecera {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "SalesOrderID")
    private Integer salesOrderId;

    @Column(name = "OrderDate")
    private LocalDateTime orderDate;

    @Column(name = "DueDate")
    private LocalDateTime dueDate;

    @Column(name = "ShipDate")
    private LocalDateTime shipDate;

    @Column(name = "CustomerID")
    private Integer customerId;

    @Column(name = "SalesPersonID")
    private Integer salesPersonId;

    @Column(name = "ShipMethodID")
    private Integer shipMethodId;

    @Column(name = "Status")
    private Integer status = 1;

    @Column(name = "SubTotal")
    private BigDecimal subTotal = BigDecimal.ZERO;

    @Column(name = "TaxAmt")
    private BigDecimal taxAmt = BigDecimal.ZERO;

    @Column(name = "Freight")
    private BigDecimal freight = BigDecimal.ZERO;

    @Column(name = "TotalDue", insertable = false, updatable = false)
    private BigDecimal totalDue = BigDecimal.ZERO;

    // Getters y Setters
    public Integer getSalesOrderId() { return salesOrderId; }
    public void setSalesOrderId(Integer salesOrderId) { this.salesOrderId = salesOrderId; }

    public LocalDateTime getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDateTime orderDate) { this.orderDate = orderDate; }

    public LocalDateTime getDueDate() { return dueDate; }
    public void setDueDate(LocalDateTime dueDate) { this.dueDate = dueDate; }

    public LocalDateTime getShipDate() { return shipDate; }
    public void setShipDate(LocalDateTime shipDate) { this.shipDate = shipDate; }

    public Integer getCustomerId() { return customerId; }
    public void setCustomerId(Integer customerId) { this.customerId = customerId; }

    public Integer getSalesPersonId() { return salesPersonId; }
    public void setSalesPersonId(Integer salesPersonId) { this.salesPersonId = salesPersonId; }

    public Integer getShipMethodId() { return shipMethodId; }
    public void setShipMethodId(Integer shipMethodId) { this.shipMethodId = shipMethodId; }

    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }

    public BigDecimal getSubTotal() { return subTotal; }
    public void setSubTotal(BigDecimal subTotal) { this.subTotal = subTotal; }

    public BigDecimal getTaxAmt() { return taxAmt; }
    public void setTaxAmt(BigDecimal taxAmt) { this.taxAmt = taxAmt; }

    public BigDecimal getFreight() { return freight; }
    public void setFreight(BigDecimal freight) { this.freight = freight; }

    public BigDecimal getTotalDue() { return totalDue; }
}