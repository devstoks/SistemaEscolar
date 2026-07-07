// ================= ABRIR PESQUISA ================= //

// Seleciona os elementos da página
const abrirPesquisa = $("#abrirPesquisa");
const pesquisaOverlay = $("#pesquisaOverlay");
const inputPesquisa = $("#inputPesquisa");
const pesquisaBox = $(".pesquisa-box");
const resultadoPesquisa = $("#resultadoPesquisa");

// Abrir pesquisa
if (abrirPesquisa.length) {
    abrirPesquisa.click(function() {

        pesquisaOverlay.css("display", "flex");
        inputPesquisa.focus();
        resultadoPesquisa.html(
            '<div class="itemPesquisa" style="color:#94a3b8;cursor:default;">Digite para pesquisar...</div>'
        );
    });
}


// Fechar com ESC
$(document).keydown(function(event) {

    if (event.key === "Escape") {
        pesquisaOverlay.hide();
    }
});

// ================= VERIFICAR PARÂMETRO DA URL ================= //

function getParametro(nome) {
    const urlParams = new URLSearchParams(window.location.search);
    return urlParams.get(nome);
}

// Se veio com ?buscar=1, abre automaticamente
if (getParametro("buscar") === "1") {

    setTimeout(function() {

        pesquisaOverlay.css("display", "flex");
        inputPesquisa.focus();
        resultadoPesquisa.html('<div class="itemPesquisa" style="color:#94a3b8;cursor:default;">Digite para pesquisar...</div>');

    }, 300);
}

console.log("✅ Pesquisa inicializada!");