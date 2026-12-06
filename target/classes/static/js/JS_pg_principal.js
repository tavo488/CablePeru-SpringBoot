/* ANIMACIÓN DEL NAVBAR AL HACER SCROLL */
window.addEventListener("scroll", function () {

    const navbar = document.querySelector(".navbar-cable");

    if (!navbar) return;

    navbar.style.padding = window.scrollY > 50 ? "10px 0" : "15px 0";

});


/* CERRAR MENÚ MÓVIL AL SELECCIONAR UNA OPCIÓN */
document.querySelectorAll(".nav-link").forEach(function (link) {

    link.addEventListener("click", function () {
        const menu = document.getElementById("menuPrincipal");
        if (menu && menu.classList.contains("show")) {
            const boton = document.querySelector(".navbar-toggler");
            if (boton) boton.click();
        }
    });
});
