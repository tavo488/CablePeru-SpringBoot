document.addEventListener("DOMContentLoaded", function() {

    const parametros = new URLSearchParams(window.location.search);
    const alerta = document.getElementById("alertaRegistro");

    if (alerta && parametros.get("error") === "usuarioExistente") {

        alerta.textContent = "Ese nombre de usuario ya está en uso. Elige otro.";
        alerta.className = "auth-alerta auth-alerta-error mostrar";

    } else if (alerta && parametros.get("error") === "correoExistente") {

        alerta.textContent = "Ya existe una cuenta registrada con ese correo.";
        alerta.className = "auth-alerta auth-alerta-error mostrar";

    } else if (alerta && parametros.get("error") === "dniExistente") {

        alerta.textContent = "Ya existe una cuenta registrada con ese DNI.";
        alerta.className = "auth-alerta auth-alerta-error mostrar";

    } else if (alerta && parametros.get("error") === "telefonoInvalido") {

        alerta.textContent = "El número de celular ingresado no es válido.";
        alerta.className = "auth-alerta auth-alerta-error mostrar";

    }


    const formulario = document.getElementById("formRegistro");
    const password = document.getElementById("password");
    const confirmarPassword = document.getElementById("confirmarPassword");

    if (formulario) {

        formulario.addEventListener("submit", function(event) {

            if (password.value !== confirmarPassword.value) {

                event.preventDefault();

                alerta.textContent = "Las contraseñas no coinciden.";
                alerta.className = "auth-alerta auth-alerta-error mostrar";

                window.scrollTo({ top: 0, behavior: "smooth" });

            }

        });

    }

});
