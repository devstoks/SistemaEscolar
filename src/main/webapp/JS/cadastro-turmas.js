$(document).ready(function() {

    // ================= FLAGS ================= // 
    let nomeTurmaExiste = false;

    // ================= BOTÕES ================= //

    function ativarBotao(seletor) {
        $(seletor)
            .removeClass("btn-desativado")
            .addClass("btn-ativo")
            .prop("disabled", false);
    }

    function desativarBotao(seletor) {
        $(seletor)
            .removeClass("btn-ativo")
            .addClass("btn-desativado")
            .prop("disabled", true);
    }

    // ================= VALIDAÇÃO FORMULÁRIO TURMA ================= //

    function validarFormTurma() {
        return (
            validarNomeTurma($("#nomeTurma").val()) &&
            validarAnoTurma($("#anoTurma").val()) &&
            validarTurnoTurma($("#turnoTurma").val()) &&
            validarHorarioTurma($("#horarioTurma").val()) &&
            validarSalaTurma($("#salaTurma").val()) &&
            nomeTurmaExiste == false
        );
    }

    function atualizarBotaoTurma() {
        if (validarFormTurma()) {
            ativarBotao("#btnCadastrarTurma");
        } else {
            desativarBotao("#btnCadastrarTurma");
        }
    }

    // ================= FUNÇÕES DE VALIDAÇÃO ================= //

    function validarNomeTurma(nome) {
        if (!nome) return false;
        nome = nome.trim();
        if (nome.length < 3) return false;
        return true;
    }

    function validarAnoTurma(ano) {
        if (!ano) return false;
        return true;
    }

    function validarTurnoTurma(turno) {
        if (!turno) return false;
        return true;
    }

    function validarHorarioTurma(horario) {
        if (!horario) return false;
        horario = horario.trim();
        if (horario.length < 5) return false;
        return true;
    }

    function validarSalaTurma(sala) {
        if (!sala) return false;
        sala = sala.trim();
        if (sala.length < 2) return false;
        return true;
    }

    // ================= INICIALIZAÇÃO ================= //

    desativarBotao("#btnCadastrarTurma");

    // ================= CARREGAR PROFESSORES ================= //

    window.carregarProfessores = function() {
        $.ajax({
            url: "SvBuscarProfessores",
            type: "GET",
            dataType: "json",
            success: function(response) {
                const select = $("#professorTurma");
                select.empty();
                select.append('<option value="">Selecione um professor</option>');
                
                if (response && response.length > 0) {
                    for (let i = 0; i < response.length; i++) {
                        select.append('<option value="' + response[i].id + '">' + 
                                     response[i].nome + '</option>');
                    }
                } else {
                    select.append('<option value="">Nenhum professor cadastrado</option>');
                }
            },
            error: function() {
                const select = $("#professorTurma");
                select.empty();
                select.append('<option value="">Erro ao carregar professores</option>');
                console.error("Erro ao buscar professores");
            }
        });
    };

    // ================= NOME DA TURMA ================= //

    $("#nomeTurma").keyup(function() {
        const campo = $(this);
        let valor = campo.val();
        
        // Remove caracteres especiais (mantém letras, números, espaços, hífen e parênteses)
        let limpo = "";
        for (let i = 0; i < valor.length; i++) {
            let c = valor[i];
            if ((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z') || 
                (c >= '0' && c <= '9') || c === ' ' || c === '-' || c === '(' || c === ')') {
                limpo += c;
            }
        }
        campo.val(limpo);
        atualizarBotaoTurma();
    });

	$("#nomeTurma").blur(function() {
	    const campo = $(this);
	    const nome = campo.val();

	    if (!validarNomeTurma(nome)) {
	        $("#ierroNomeTurma").text("Mínimo 3 caracteres");
	        campo.css("border-color", "red");
	        atualizarBotaoTurma();
	        return;
	    }

	    campo.css("border-color", "green");

	    $.ajax({
	        url: "SvBuscarNomeTurma", 
	        type: "GET",
	        data: { nome: nome },

	        success: function(response) {
	            nomeTurmaExiste = (response == "true");

	            if (nomeTurmaExiste) {
	                $("#ierroNomeTurma").text("Nome da turma já cadastrado!");
	                campo.css("border-color", "red");
	            } else {
	                $("#ierroNomeTurma").text("");
	                campo.css("border-color", "green");
	            }

	            atualizarBotaoTurma();
	        },

	        error: function(xhr, status, error) {
	            console.error("Erro AJAX:", {
	                status: status,
	                error: error,
	                response: xhr.responseText
	            });
	            $("#ierroNomeTurma").text("Erro ao verificar nome da turma");
	            campo.css("border-color", "red");
	            atualizarBotaoTurma();
	        }
	    });
	});

    // ================= ANO ================= //

    $("#anoTurma").change(function() {
        const campo = $(this);
        const valor = campo.val();

        if (!validarAnoTurma(valor)) {
            $("#ierroAnoTurma").text("Campo obrigatório");
            campo.css("border-color", "red");
        } else {
            $("#ierroAnoTurma").text("");
            campo.css("border-color", "green");
        }

        atualizarBotaoTurma();
    });

    // ================= TURNO ================= //

    $("#turnoTurma").change(function() {
        const campo = $(this);
        const valor = campo.val();

        if (!validarTurnoTurma(valor)) {
            $("#ierroTurnoTurma").text("Campo obrigatório");
            campo.css("border-color", "red");
        } else {
            $("#ierroTurnoTurma").text("");
            campo.css("border-color", "green");
        }

        atualizarBotaoTurma();
    });

    // ================= HORÁRIO ================= //

    $("#horarioTurma").keyup(function() {
        const campo = $(this);
        const valor = campo.val();

        if (valor.length > 0 && !validarHorarioTurma(valor)) {
            $("#ierroHorarioTurma").text("Horário inválido");
            campo.css("border-color", "yellow");
        } else if (valor.length > 0 && validarHorarioTurma(valor)) {
            $("#ierroHorarioTurma").text("");
            campo.css("border-color", "green");
        } else {
            $("#ierroHorarioTurma").text("");
            campo.css("border-color", "");
        }

        atualizarBotaoTurma();
    });

    $("#horarioTurma").blur(function() {
        const campo = $(this);
        const valor = campo.val().trim();

        if (valor.length == 0) {
            $("#ierroHorarioTurma").text("Campo obrigatório");
            campo.css("border-color", "red");
        } else if (!validarHorarioTurma(valor)) {
            $("#ierroHorarioTurma").text("Horário inválido - mínimo 5 caracteres");
            campo.css("border-color", "red");
        } else {
            $("#ierroHorarioTurma").text("");
            campo.css("border-color", "green");
        }

        atualizarBotaoTurma();
    });

    // ================= SALA ================= //

    $("#salaTurma").keyup(function() {
        const campo = $(this);
        const valor = campo.val();

        if (valor.length > 0 && !validarSalaTurma(valor)) {
            $("#ierroSalaTurma").text("Sala inválida");
            campo.css("border-color", "yellow");
        } else if (valor.length > 0 && validarSalaTurma(valor)) {
            $("#ierroSalaTurma").text("");
            campo.css("border-color", "green");
        } else {
            $("#ierroSalaTurma").text("");
            campo.css("border-color", "");
        }

        atualizarBotaoTurma();
    });

    $("#salaTurma").blur(function() {
        const campo = $(this);
        const valor = campo.val().trim();

        if (valor.length == 0) {
            $("#ierroSalaTurma").text("Campo obrigatório");
            campo.css("border-color", "red");
        } else if (!validarSalaTurma(valor)) {
            $("#ierroSalaTurma").text("Sala inválida - mínimo 2 caracteres");
            campo.css("border-color", "red");
        } else {
            $("#ierroSalaTurma").text("");
            campo.css("border-color", "green");
        }

        atualizarBotaoTurma();
    });

    // ================= SUBMISSÃO FORMULÁRIO TURMA ================= //

    $("#form-cadastro-turma").submit(function(e) {
        e.preventDefault();

        if (!validarFormTurma()) {
            $("#msgErroGeral").text("Preencha todos os campos corretamente.").css("color", "#f87171");
            return;
        }

        const dados = {
            nome: $("#nomeTurma").val().trim(),
            ano: $("#anoTurma").val(),
            turno: $("#turnoTurma").val(),
            horario: $("#horarioTurma").val().trim(),
            sala: $("#salaTurma").val().trim(),
            professorId: $("#professorTurma").val()
        };

        const btn = $(this).find("#btnCadastrarTurma");
        const textoOriginal = btn.text();
        btn.text("Cadastrando...").prop("disabled", true);

        $.ajax({
            url: "SvCadastrarTurma",
            type: "POST",
            data: dados,

            success: function(response) {
                $("#msgErroGeral").text("✅ " + response).css("color", "#22c55e");

                // Limpa formulário
                $("#form-cadastro-turma")[0].reset();
                $("input").css("border-color", "");
                $(".error-msg").text("");
                $(".input-error").removeClass("input-error");

                // Reseta flags
                nomeTurmaExiste = false;

                // Desativa botão
                desativarBotao("#btnCadastrarTurma");

                btn.text(textoOriginal).prop("disabled", false);

                // Recarrega turmas no select do aluno
                if (typeof carregarTurmas === 'function') {
                    carregarTurmas();
                }
            },

            error: function() {
                $("#msgErroGeral").text("❌ Erro ao cadastrar turma. Tente novamente.").css("color", "#f87171");
                btn.text(textoOriginal).prop("disabled", false);
            }
        });
    });

    console.log('✅ Formulário de Turma inicializado!');
});