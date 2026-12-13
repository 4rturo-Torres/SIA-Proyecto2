package com.example.demo.controllers;

import com.example.demo.entities.Product;
import com.example.demo.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/productos")
public class ProductController {

    @Autowired
    private ProductRepository productRepository;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("productos", productRepository.findAll());
        return "productos/lista";
    }

    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("producto", new Product());
        return "productos/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Product producto, Model model) {
        try {
            String productNumber = "PRD-" + System.currentTimeMillis();
            java.math.BigDecimal precio = producto.getListPrice() != null ? producto.getListPrice() : java.math.BigDecimal.ZERO;

            // Si el color viene vacío, guarda null para evitar errores
            String color = (producto.getColor() != null && !producto.getColor().trim().isEmpty()) ? producto.getColor() : null;

            productRepository.insertarProductoNativo(
                    producto.getName(),
                    productNumber,
                    color,
                    precio
            );
            return "redirect:/productos";
        } catch (Exception e) {
            model.addAttribute("error", "El nombre del producto ya existe o hubo un error. Intenta con otro nombre.");
            model.addAttribute("producto", producto);
            return "productos/nuevo";
        }
    }
}