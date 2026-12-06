package com.SistemaVentas.SpringBoot.controller;

import com.SistemaVentas.SpringBoot.model.EstadoSolicitud;
import com.SistemaVentas.SpringBoot.model.Plan;
import com.SistemaVentas.SpringBoot.model.SolicitudContratacion;
import com.SistemaVentas.SpringBoot.model.TipoPlan;
import com.SistemaVentas.SpringBoot.service.PlanService;
import com.SistemaVentas.SpringBoot.service.SolicitudService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.ArrayList;
import java.util.List;

/** Páginas públicas del sitio: cada una se alimenta del model (Plan, SolicitudContratacion, ...). */
@Controller
public class PaginasController {

    private final PlanService planService;
    private final SolicitudService solicitudService;

    public PaginasController(PlanService planService, SolicitudService solicitudService) {
        this.planService = planService;
        this.solicitudService = solicitudService;
    }

    @GetMapping("/")
    public String inicio(Model model) {
        List<Plan> planes = planService.listar();
        List<Plan> destacados = new ArrayList<>();
        for (TipoPlan tipo : TipoPlan.values()) {
            planes.stream().filter(p -> p.getTipo() == tipo).findFirst().ifPresent(destacados::add);
        }
        model.addAttribute("planes", destacados);
        return "index";
    }

    @GetMapping("/planes")
    public String planes(Model model) {
        model.addAttribute("planes", planService.listar());
        model.addAttribute("tiposPlan", TipoPlan.values());
        return "planes";
    }

    @GetMapping("/cobertura")
    public String cobertura(@RequestParam(required = false) String distrito, Model model) {
        model.addAttribute("zonas", SolicitudContratacion.ZONAS_CON_COBERTURA);
        if (distrito != null && !distrito.isBlank()) {
            model.addAttribute("distrito", distrito.trim());
            model.addAttribute("hayCobertura", solicitudService.verificarCobertura(distrito));
        }
        return "cobertura";
    }

    @GetMapping("/seguimiento")
    public String seguimiento(@RequestParam(required = false) String codigo, Model model) {
        if (codigo != null && !codigo.isBlank()) {
            model.addAttribute("codigo", codigo.trim().toUpperCase());
            model.addAttribute("solicitud", solicitudService.buscarPorCodigo(codigo).orElse(null));
            model.addAttribute("buscado", true);
            model.addAttribute("aprobada", EstadoSolicitud.APROBADA);
        }
        return "seguimiento";
    }

    @GetMapping("/{pagina:nosotros|servicios|contacto|preguntas-frecuentes}")
    public String pagina(@PathVariable String pagina) {
        return pagina;
    }
}
