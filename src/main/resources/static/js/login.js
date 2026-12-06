document.addEventListener("DOMContentLoaded", function() {

    const parametros = new URLSearchParams(window.location.search);
    const alerta = document.getElementById("alertaLogin");

    if (!alerta) {
        return;
    }

    if (parametros.has("error")) {

        alerta.textContent = "Correo o contraseña incorrectos. Inténtalo nuevamente.";
        alerta.className = "auth-alerta auth-alerta-error mostrar";

    } else if (parametros.has("registrado")) {

        alerta.textContent = "Registro exitoso. Ahora puedes iniciar sesión.";
        alerta.className = "auth-alerta auth-alerta-exito mostrar";

    } else if (parametros.has("logout")) {

        alerta.textContent = "Sesión cerrada correctamente.";
        alerta.className = "auth-alerta auth-alerta-info mostrar";

    } else if (parametros.has("acceso")) {

        alerta.textContent = "Debes iniciar sesión para continuar.";
        alerta.className = "auth-alerta auth-alerta-info mostrar";

    } else if (parametros.has("cuentaEliminada")) {

        alerta.textContent = "Tu cuenta fue eliminada correctamente.";
        alerta.className = "auth-alerta auth-alerta-info mostrar";

    } else if (parametros.has("recuperacionEnviada")) {

        alerta.textContent = "Si el correo está registrado, te enviamos las instrucciones para recuperar tu cuenta.";
        alerta.className = "auth-alerta auth-alerta-exito mostrar";

    }

});

document.addEventListener("DOMContentLoaded", function () {
    const form = document.getElementById("formRecuperar");
    if (!form) return;
    form.addEventListener("submit", function (e) {
        e.preventDefault();
        window.location.href = "/login?recuperacionEnviada";
    });
});
