package com.example.demo.entities;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "SalesOrderDetail", schema = "Sales")
public class Venta {

    @Id
    @Column(name = "SalesOrderDetailID")
    private Integer salesOrderDetailId;

    @Column(name = "SalesOrderID")
    private Integer salesOrderId;

    @Column(name = "ProductID")
    private Integer productId;

    @Column(name = "OrderQty")
    private Integer orderQty;

    @Column(name = "UnitPrice")
    private BigDecimal unitPrice;

    // Getters y Setters
    public Integer getSalesOrderDetailId() { return salesOrderDetailId; }
    public void setSalesOrderDetailId(Integer salesOrderDetailId) { this.salesOrderDetailId = salesOrderDetailId; }

    public Integer getSalesOrderId() { return salesOrderId; }
    public void setSalesOrderId(Integer salesOrderId) { this.salesOrderId = salesOrderId; }

    public Integer getProductId() { return productId; }
    public void setProductId(Integer productId) { this.productId = productId; }

    public Integer getOrderQty() { return orderQty; }
    public void setOrderQty(Integer orderQty) { this.orderQty = orderQty; }

    public BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }
}