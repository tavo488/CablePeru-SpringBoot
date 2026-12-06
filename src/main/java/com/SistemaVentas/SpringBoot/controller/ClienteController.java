package com.SistemaVentas.SpringBoot.controller;

import com.SistemaVentas.SpringBoot.model.Cliente;
import com.SistemaVentas.SpringBoot.model.SolicitudContratacion;
import com.SistemaVentas.SpringBoot.service.ClienteService;
import com.SistemaVentas.SpringBoot.service.PlanService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Área privada del cliente ("/cliente"): sus datos, sus solicitudes y nueva
 * solicitud.
 */
@Controller
@RequestMapping("/cliente")
public class ClienteController {

    private final ClienteService clienteService;
    private final PlanService planService;

    public ClienteController(ClienteService clienteService, PlanService planService) {
        this.clienteService = clienteService;
        this.planService = planService;
    }

    @GetMapping
    public String miCuenta(@RequestParam(required = false) Integer plan, Model model, Authentication auth) {
        Cliente cliente = clienteService.buscarPorUserName(auth.getName());
        model.addAttribute("cliente", cliente);
        model.addAttribute("solicitudes", cliente.getSolicitudes());
        model.addAttribute("planes", planService.listar());
        model.addAttribute("planSeleccionado", plan);
        model.addAttribute("zonas", SolicitudContratacion.ZONAS_CON_COBERTURA);
        return "cliente";
    }

    @PostMapping("/solicitud")
    public String nuevaSolicitud(@RequestParam Integer idPlan, @RequestParam String zona,
            Authentication auth, RedirectAttributes ra) {
        try {
            clienteService.realizarSolicitud(auth.getName(), idPlan, zona);
            ra.addFlashAttribute("ok", "Tu solicitud fue registrada y quedó pendiente de revisión.");
        } catch (RuntimeException ex) {
            ra.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/cliente";
    }

    @PostMapping("/datos")
    public String actualizarDatos(@RequestParam String nombre, @RequestParam String telefono,
            @RequestParam String correo, @RequestParam String direccion,
            @RequestParam(required = false) String passwordActual,
            @RequestParam(required = false) String passwordNueva,
            @RequestParam(required = false) String passwordConfirmar,
            Authentication auth, RedirectAttributes ra) {
        try {
            clienteService.actualizarDatos(auth.getName(), nombre, telefono, correo, direccion,
                    passwordActual, passwordNueva, passwordConfirmar);
            ra.addFlashAttribute("ok", "Datos actualizados.");
        } catch (RuntimeException ex) {
            ra.addFlashAttribute("error", "No se pudo actualizar: " + ex.getMessage());
        }
        return "redirect:/cliente";
    }

    /** Elimina la cuenta del cliente y cierra su sesión. */
    @PostMapping("/eliminar-cuenta")
    public String eliminarCuenta(Authentication auth, HttpServletRequest request, HttpServletResponse response) {
        clienteService.eliminarPropiaCuenta(auth.getName());
        new SecurityContextLogoutHandler().logout(request, response, auth);
        return "redirect:/login?cuentaEliminada";
    }
}
