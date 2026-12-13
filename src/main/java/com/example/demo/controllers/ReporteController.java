package com.example.demo.controllers;

import com.example.demo.entities.ReporteVentaDTO;
import com.example.demo.repositories.VentaRepository;
import com.example.demo.services.FiltroService;
import com.example.demo.services.IaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/reportes")
public class ReporteController {
    @Autowired
    private VentaRepository ventaRepository;

    @Autowired
    private IaService iaService;

    @Autowired
    private FiltroService filtroService; // Inyecta el servicio

    @Value("${gemini.api.key:}")
    private String apiKey;

    @GetMapping
    public String verReporte(
        @RequestParam(required = false) String producto,
        @RequestParam(required = false) String cliente,
        @RequestParam(required = false) String empleado,
        @RequestParam(required = false) String transportista,
        @RequestParam(required = false) String fechaInicio,
        @RequestParam(required = false) String fechaFin,
        Model model) {

        LocalDate start = (fechaInicio != null && !fechaInicio.isEmpty()) ? LocalDate.parse(fechaInicio) : null;
        LocalDate end = (fechaFin != null && !fechaFin.isEmpty()) ? LocalDate.parse(fechaFin) : null;

        List<ReporteVentaDTO> resultados = ventaRepository.generarReporte(
                producto, cliente, empleado, transportista, start, end);

        model.addAttribute("resultados", resultados);

        // Pasar los valores del formulario
        model.addAttribute("producto", producto);
        model.addAttribute("cliente", cliente);
        model.addAttribute("empleado", empleado);
        model.addAttribute("transportista", transportista);
        model.addAttribute("fechaInicio", fechaInicio);
        model.addAttribute("fechaFin", fechaFin);

        // Pasar las listas para los menús desplegables (Select)
        model.addAttribute("listaProductos", filtroService.getProductos());
        model.addAttribute("listaClientes", filtroService.getClientes());
        model.addAttribute("listaEmpleados", filtroService.getEmpleados());
        model.addAttribute("listaTransportistas", filtroService.getTransportistas());

        // Generación de IA
        if (!resultados.isEmpty() && apiKey != null && !apiKey.trim().isEmpty()) {
            StringBuilder contexto = new StringBuilder();
            int limite = Math.min(resultados.size(), 3);
            for (int i = 0; i < limite; i++) {
                ReporteVentaDTO r = resultados.get(i);
                contexto.append(r.getNombre()).append(": $").append(r.getTotalVendido()).append(". ");
            }
            String recomendacion = iaService.generarRecomendacion(contexto.toString());
            model.addAttribute("recomendacion", recomendacion);
        }

        return "reportes/lista";
    }

    @GetMapping("/buscar-clientes")
    @ResponseBody
    public List<String> buscarClientes(@RequestParam("q") String query) {
        return filtroService.buscarClientes(query);
    }

    @GetMapping("/buscar-empleados")
    @ResponseBody
    public List<String> buscarEmpleados(@RequestParam("q") String query) {
        return filtroService.buscarEmpleados(query);
    }
}