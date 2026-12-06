package com.SistemaVentas.SpringBoot.controller;

import com.SistemaVentas.SpringBoot.model.*;
import com.SistemaVentas.SpringBoot.service.*;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.time.LocalDate;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final ClienteService clienteService;
    private final PlanService planService;
    private final SolicitudService solicitudService;
    private final InstalacionService instalacionService;
    private final EmpleadoService empleadoService;

    public AdminController(ClienteService clienteService, PlanService planService, SolicitudService solicitudService,
            InstalacionService instalacionService, EmpleadoService empleadoService) {
        this.clienteService = clienteService;
        this.planService = planService;
        this.solicitudService = solicitudService;
        this.instalacionService = instalacionService;
        this.empleadoService = empleadoService;
    }

    @GetMapping
    public String panel(Model model, Authentication auth) {
        boolean esAdmin = tieneRol(auth, "ROLE_ADMINISTRADOR");
        boolean esAtencion = esAdmin || tieneRol(auth, "ROLE_ATENCION_CLIENTE");
        boolean esTecnico = esAdmin || tieneRol(auth, "ROLE_TECNICO_CAMPO");

        model.addAttribute("usuario", auth.getName());
        model.addAttribute("esAdmin", esAdmin);
        model.addAttribute("esAtencion", esAtencion);
        model.addAttribute("esTecnico", esTecnico);

        // Solo se carga (y por lo tanto solo puede llegar a la vista) lo que
        // corresponde al rol.
        if (esAtencion) {
            model.addAttribute("solicitudes", solicitudService.listar());
            model.addAttribute("contrataciones", solicitudService.listarContrataciones());
        }
        if (esTecnico) {
            // Un técnico recibe solo las instalaciones asignadas a él; el administrador,
            // todas.
            model.addAttribute("instalaciones", instalacionService.listarPara(auth.getName()));
        }
        if (esAdmin) {
            // Datos para programar instalaciones (solo el administrador las programa y
            // asigna).
            model.addAttribute("tecnicos", empleadoService.listarTecnicos());
            model.addAttribute("clientes", clienteService.listar());
            model.addAttribute("planes", planService.listar());
            model.addAttribute("empleados", empleadoService.listar());
            model.addAttribute("tiposPlan", TipoPlan.values());
            model.addAttribute("roles", RolEmpleado.values());
        }
        model.addAttribute("hoy", LocalDate.now());
        return "admin";
    }

    private boolean tieneRol(Authentication auth, String rol) {
        return auth.getAuthorities().stream().map(GrantedAuthority::getAuthority).anyMatch(rol::equals);
    }

    @PostMapping("/planes/guardar")
    public String guardarPlan(@RequestParam(required = false) Integer idPlan, @RequestParam String nombre,
            @RequestParam TipoPlan tipo, @RequestParam Double precio,
            @RequestParam(required = false) String descripcion, RedirectAttributes ra) {
        return ejecutar(ra, "planes", "Plan guardado.",
                () -> planService.guardar(idPlan, nombre, tipo, precio, descripcion));
    }

    @PostMapping("/planes/{id}/eliminar")
    public String eliminarPlan(@PathVariable Integer id, RedirectAttributes ra) {
        return ejecutar(ra, "planes", "Plan eliminado.", () -> planService.eliminar(id));
    }

    @PostMapping("/solicitudes/{id}/resolver")
    public String resolverSolicitud(@PathVariable Integer id, @RequestParam EstadoSolicitud estado,
            Authentication auth, RedirectAttributes ra) {
        return ejecutar(ra, "solicitudes", "Solicitud " + estado.name().toLowerCase() + ".",
                () -> solicitudService.resolver(id, estado, auth.getName()));
    }

    @PostMapping("/solicitudes/{id}/eliminar")
    public String eliminarSolicitud(@PathVariable Integer id, RedirectAttributes ra) {
        return ejecutar(ra, "solicitudes", "Solicitud eliminada.", () -> solicitudService.eliminarSolicitud(id));
    }

    @PostMapping("/contrataciones/{id}/eliminar")
    public String eliminarContratacion(@PathVariable Integer id, RedirectAttributes ra) {
        return ejecutar(ra, "contrataciones", "Contrato eliminado.", () -> solicitudService.eliminarContratacion(id));
    }

    @PostMapping("/instalaciones/programar")
    public String programarInstalacion(@RequestParam Integer idContratacion,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha,
            @RequestParam Integer idTecnico, Authentication auth, RedirectAttributes ra) {
        return ejecutar(ra, "instalaciones", "Instalación programada.",
                () -> instalacionService.programar(idContratacion, fecha, idTecnico, auth.getName()));
    }

    @PostMapping("/instalaciones/{id}/estado")
    public String estadoInstalacion(@PathVariable Integer id, @RequestParam EstadoInstalacion estado,
            Authentication auth, RedirectAttributes ra) {
        return ejecutar(ra, "instalaciones", "Instalación actualizada.",
                () -> instalacionService.actualizarEstado(id, estado, auth.getName()));
    }

    @PostMapping("/instalaciones/{id}/eliminar")
    public String eliminarInstalacion(@PathVariable Integer id, RedirectAttributes ra) {
        return ejecutar(ra, "instalaciones", "Instalación eliminada.", () -> instalacionService.eliminar(id));
    }

    @PostMapping("/empleados/guardar")
    public String crearEmpleado(@RequestParam String nombre, @RequestParam String userName,
            @RequestParam String correo, @RequestParam RolEmpleado rol,
            @RequestParam String password, RedirectAttributes ra) {
        return ejecutar(ra, "empleados", "Empleado creado.",
                () -> empleadoService.crear(nombre, userName, correo, rol, password));
    }

    @PostMapping("/empleados/{id}/actualizar")
    public String actualizarEmpleado(@PathVariable Integer id, @RequestParam String nombre,
            @RequestParam String userName,
            @RequestParam String correo, @RequestParam RolEmpleado rol,
            @RequestParam(required = false) String password,
            Authentication auth, RedirectAttributes ra) {
        return ejecutar(ra, "empleados", "Empleado actualizado.",
                () -> empleadoService.actualizar(id, nombre, userName, correo, rol, password, auth.getName()));
    }

    @PostMapping("/empleados/{id}/eliminar")
    public String eliminarEmpleado(@PathVariable Integer id, Authentication auth, RedirectAttributes ra) {
        return ejecutar(ra, "empleados", "Empleado eliminado.", () -> empleadoService.eliminar(id, auth.getName()));
    }

    @PostMapping("/clientes/{id}/actualizar")
    public String actualizarCliente(@PathVariable Integer id, @RequestParam String nombre,
            @RequestParam String userName,
            @RequestParam String dni, @RequestParam String telefono,
            @RequestParam String correo, @RequestParam String direccion, RedirectAttributes ra) {
        return ejecutar(ra, "clientes", "Cliente actualizado.",
                () -> clienteService.actualizarPorAdministrador(id, nombre, userName, dni, telefono, correo,
                        direccion));
    }

    @PostMapping("/clientes/{id}/eliminar")
    public String eliminarCliente(@PathVariable Integer id, RedirectAttributes ra) {
        return ejecutar(ra, "clientes", "Cliente eliminado.", () -> clienteService.eliminar(id));
    }

    private String ejecutar(RedirectAttributes ra, String pestana, String exito, Runnable accion) {
        try {
            accion.run();
            ra.addFlashAttribute("ok", exito);
        } catch (RuntimeException ex) {
            ra.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/admin#" + pestana;
    }
}
