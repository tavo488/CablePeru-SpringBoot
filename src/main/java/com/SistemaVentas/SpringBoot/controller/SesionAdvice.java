package com.SistemaVentas.SpringBoot.controller;

import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.ui.Model;

/**
 * Pone los datos de la sesión en el modelo de las páginas con menú principal, para que el
 * navbar muestre "Mi cuenta / Cerrar sesión" mientras el usuario siga logueado.
 */
@ControllerAdvice(assignableTypes = {PaginasController.class, ClienteController.class})
public class SesionAdvice {

    @ModelAttribute
    public void datosDeSesion(Authentication auth, Model model) {
        if (auth == null || auth instanceof AnonymousAuthenticationToken || !auth.isAuthenticated()) {
            return;
        }
        boolean admin = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMINISTRADOR"));
        boolean cliente = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_CLIENTE"));

        model.addAttribute("usuarioActual", auth.getName());
        model.addAttribute("areaUrl", admin ? "/admin" : cliente ? "/cliente" : "/");
        model.addAttribute("areaNombre", admin ? "Panel admin" : cliente ? "Mi cuenta" : "Inicio");
    }
}
