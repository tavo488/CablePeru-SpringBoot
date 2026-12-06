/*
 * Lee la cookie XSRF-TOKEN (generada por Spring Security)
 * y la coloca en los campos ocultos "_csrf" de los formularios,
 * ya que estas páginas son HTML estático (sin motor de plantillas)
 * y no pueden recibir el token directamente desde el backend.
 */

function obtenerCookie(nombre) {

    const coincidencia = document.cookie.match(
        "(^|;)\\s*" + nombre + "\\s*=\\s*([^;]+)"
    );

    return coincidencia ? decodeURIComponent(coincidencia.pop()) : "";
}

document.addEventListener("DOMContentLoaded", function() {

    const token = obtenerCookie("XSRF-TOKEN");

    document.querySelectorAll('input[name="_csrf"]').forEach(function(campo) {
        campo.value = token;
    });

});

// Mostrar/ocultar contraseña: envuelve cada <input type="password"> en un
// contenedor con un botón de ojo que alterna entre texto oculto y visible.
document.querySelectorAll('input[type="password"]').forEach((input) => {
    const envoltura = document.createElement('div');
    envoltura.className = 'auth-campo-password';
    input.parentNode.insertBefore(envoltura, input);
    envoltura.appendChild(input);

    const boton = document.createElement('button');
    boton.type = 'button';
    boton.className = 'auth-toggle-password';
    boton.setAttribute('aria-label', 'Mostrar contraseña');
    boton.innerHTML = '<i class="bi bi-eye"></i>';
    envoltura.appendChild(boton);

    boton.addEventListener('click', () => {
        const oculta = input.type === 'password';
        input.type = oculta ? 'text' : 'password';
        boton.innerHTML = oculta ? '<i class="bi bi-eye-slash"></i>' : '<i class="bi bi-eye"></i>';
        boton.setAttribute('aria-label', oculta ? 'Ocultar contraseña' : 'Mostrar contraseña');
    });
});
