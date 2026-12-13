package com.example.demo.controllers;

import com.example.demo.entities.Venta;
import com.example.demo.entities.VentaCabecera;
import com.example.demo.repositories.VentaCabeceraRepository;
import com.example.demo.repositories.VentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/ventas")
public class VentaController {

    @Autowired
    private VentaRepository ventaRepository;

    @Autowired
    private VentaCabeceraRepository ventaCabeceraRepository;

    @GetMapping
    public String listar(@RequestParam(defaultValue = "0") int page, Model model) {
        // Trae 50 registros por página, ordenados por el ID de detalle de forma descendente
        Page<Venta> paginaVentas = ventaRepository.findAll(
                PageRequest.of(page, 50, Sort.by("salesOrderDetailId").descending())
        );

        model.addAttribute("ventas", paginaVentas.getContent());
        model.addAttribute("paginaActual", page);
        model.addAttribute("totalPaginas", paginaVentas.getTotalPages());

        return "ventas/lista";
    }

    @GetMapping("/nueva-orden")
    public String mostrarFormularioOrden(Model model) {
        model.addAttribute("orden", new VentaCabecera());
        return "ventas/formulario";
    }

    @PostMapping("/guardar-orden")
    public String guardarOrden(@ModelAttribute VentaCabecera orden) {
        ventaCabeceraRepository.insertarOrdenNativa(
                orden.getCustomerId(),
                orden.getSalesPersonId() != null ? orden.getSalesPersonId() : 275, // 275 es un empleado válido
                orden.getShipMethodId()
        );

        return "redirect:/ventas";
    }

    @GetMapping("/ordenes")
    public String listarOrdenes(Model model) {
        // Traem las órdenes ordenadas por ID de forma descendente (las más nuevas primero)
        model.addAttribute("ordenes",
                ventaCabeceraRepository.findAll(
                        PageRequest.of(0, 50, Sort.by("salesOrderId").descending())
                ).getContent()
        );
        return "ventas/lista-ordenes";
    }
}