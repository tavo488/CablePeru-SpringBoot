/* JS de las páginas internas (navbar, filtro de planes y formulario de contacto simulado). */

const $ = (id) => document.getElementById(id);
const alerta = (tipo, html) => `<div class="alert alert-${tipo} mt-3 mb-0">${html}</div>`;
const esc = (t) => String(t).replace(/[&<>"']/g, (c) => ({ "&": "&amp;", "<": "&lt;", ">": "&gt;", '"': "&quot;", "'": "&#39;" }[c]));

/* Navbar: compacta al hacer scroll */
window.addEventListener("scroll", () => {
    const nav = document.querySelector(".navbar-cable");
    if (nav) nav.style.padding = window.scrollY > 50 ? "10px 0" : "15px 0";
});

/* Planes: filtro por TipoPlan (INTERNET / TV / COMBO) */
document.querySelectorAll("[data-filtro]").forEach((btn) => {
    btn.addEventListener("click", () => {
        document.querySelectorAll("[data-filtro]").forEach((b) => b.classList.remove("activo"));
        btn.classList.add("activo");
        const f = btn.dataset.filtro;
        let visibles = 0;
        document.querySelectorAll("[data-tipo]").forEach((card) => {
            const mostrar = f === "TODOS" || card.dataset.tipo === f;
            card.classList.toggle("d-none", !mostrar);
            if (mostrar) visibles++;
        });
        $("sinPlanes")?.classList.toggle("d-none", visibles > 0);
    });
});

/* Contacto (simulado) */
$("formContacto")?.addEventListener("submit", (e) => {
    e.preventDefault();
    $("resultadoContacto").innerHTML = alerta("success", "¡Gracias! Recibimos tu mensaje y te responderemos pronto.");
    e.target.reset();
});

/* Preguntas frecuentes: filtro por categoría (planes / instalación / pagos / promociones) */
document.querySelectorAll("[data-filtro]").forEach((btn) => {
    if (!document.getElementById("acordeonFaq")) return;
    btn.addEventListener("click", () => {
        document.querySelectorAll("[data-filtro]").forEach((b) => b.classList.remove("activo"));
        btn.classList.add("activo");
        const f = btn.dataset.filtro;
        let visibles = 0;
        document.querySelectorAll("#acordeonFaq [data-categoria]").forEach((item) => {
            const mostrar = f === "TODAS" || item.dataset.categoria === f;
            item.classList.toggle("d-none", !mostrar);
            if (mostrar) visibles++;
        });
        document.getElementById("sinPreguntas")?.classList.toggle("d-none", visibles > 0);
    });
});


/* Ojo para ver/ocultar contraseña (botones .toggle-password junto a cada campo) */
document.querySelectorAll(".toggle-password").forEach((btn) => {
    btn.addEventListener("click", () => {
        const input = btn.parentElement.querySelector("input");
        const oculta = input.type === "password";
        input.type = oculta ? "text" : "password";
        btn.innerHTML = oculta ? '<i class="bi bi-eye-slash"></i>' : '<i class="bi bi-eye"></i>';
        btn.setAttribute("aria-label", oculta ? "Ocultar contraseña" : "Mostrar contraseña");
    });
});
