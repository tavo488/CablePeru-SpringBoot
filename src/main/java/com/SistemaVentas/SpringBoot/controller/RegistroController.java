package com.SistemaVentas.SpringBoot.controller;

import com.SistemaVentas.SpringBoot.service.RegistroService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class RegistroController {

    private final RegistroService registroService;

    public RegistroController(RegistroService registroService) {
        this.registroService = registroService;
    }

    @PostMapping("/registro/guardar")
    public String registrar(
            @RequestParam String nombre,
            @RequestParam String userName,
            @RequestParam String dni,
            @RequestParam String telefono,
            @RequestParam String correo,
            @RequestParam String direccion,
            @RequestParam String password) {

        RegistroService.ResultadoRegistro resultado = registroService.registrarCliente(
                nombre, userName, dni, telefono, correo, direccion, password);

        if (!resultado.isExitoso()) {
            return "redirect:/registro?error=" + resultado.getCodigoError();
        }

        return "redirect:/login?registrado";
    }
}
