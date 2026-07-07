$(document).ready(function() {

    // ================= FLAGS ================= // 
    let cpfProfessorExiste = false;
    let emailProfessorExiste = false;
    let telefoneProfessorExiste = false;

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

    // ================= VALIDAÇÃO FORMULÁRIO PROFESSOR ================= //

    function validarFormProfessor() {
        return (
            validarNome($("#nomeProfessor").val()) &&
            validarCpf($("#cpfProfessor").val()) &&
            validarEmail($("#emailProfessor").val()) &&
            validarTelefone($("#telefoneProfessor").val()) &&
            validarSenha($("#senhaProfessor").val()) &&
            validarEndereco($("#enderecoProfessor").val()) &&
            validarCidade($("#cidadeProfessor").val()) &&
            validarEstado($("#estadoProfessor").val()) &&
            validarCep($("#cepProfessor").val()) &&
            validarNascimento($("#nascimentoProfessor").val()) &&
            validarEspecialidade($("#especialidadeProfessor").val()) &&
            cpfProfessorExiste == false &&
            emailProfessorExiste == false &&
            telefoneProfessorExiste == false
        );
    }

    function atualizarBotaoProfessor() {
        if (validarFormProfessor()) {
            ativarBotao("#btnCadastrarProfessor");
        } else {
            desativarBotao("#btnCadastrarProfessor");
        }
    }

    // ================= FUNÇÕES DE VALIDAÇÃO ================= //

    function validarNome(nome) {
        if (!nome) return false;
        nome = nome.trim();
        if (nome.length < 2) return false;

        for (let i = 0;i < nome.length;i++) {
            let c = nome[i];
            if (c >= 'A' && c <= 'Z') continue;
            if (c >= 'a' && c <= 'z') continue;
            if (c === ' ') continue;
            if (c === 'Ç' || c === 'ç') continue;
            if (c === "'") continue;
            if (c === '-') continue;
            return false;
        }
        return true;
    }

    function validarCpf(cpf) {
        if (!cpf) return false;
        if (cpf.length !== 14) return false;
        if (cpf[3] !== "." || cpf[7] !== "." || cpf[11] !== "-") return false;
        return true;
    }

    function validarEmail(email) {
        if (!email) return false;
        if (!email.includes("@")) return false;
        if (!email.includes(".")) return false;
        const partes = email.split("@");
        if (partes.length !== 2) return false;
        if (partes[0].length === 0) return false;
        if (!partes[1].includes(".")) return false;
        return true;
    }

    function validarTelefone(tel) {
        if (!tel) return false;
        if (tel.length === 0) return false;

        let numeros = "";
        for (let i = 0;i < tel.length;i++) {
            if (tel[i] >= "0" && tel[i] <= "9") {
                numeros += tel[i];
            }
        }

        if (numeros.length !== 11) return false;
        if (numeros.slice(0, 2) === "00") return false;
        if (numeros[2] !== "9") return false;

        return true;
    }

    function validarSenha(senha) {
        if (!senha) return false;
        if (senha.length < 8) return false;

        let temMaiuscula = false;
        let temNumero = false;

        for (let i = 0;i < senha.length;i++) {
            if (senha[i] >= "A" && senha[i] <= "Z") temMaiuscula = true;
            if (senha[i] >= "0" && senha[i] <= "9") temNumero = true;
        }

        return temMaiuscula && temNumero;
    }

    function validarEndereco(endereco) {
        if (!endereco) return false;
        endereco = endereco.trim();
        if (endereco.length < 3) return false;

        let temLetra = false;
        for (let i = 0;i < endereco.length;i++) {
            let c = endereco[i];
            if ((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z')) {
                temLetra = true;
                break;
            }
        }
        return temLetra;
    }

    function validarCidade(cidade) {
        if (!cidade) return false;
        if (cidade.length < 3) return false;

        for (let i = 0;i < cidade.length;i++) {
            if (cidade[i] >= "0" && cidade[i] <= "9") {
                return false;
            }
        }
        return true;
    }

    function validarEstado(estado) {
        if (!estado) return false;
        if (estado.length !== 2) return false;

        for (let i = 0;i < estado.length;i++) {
            if (!((estado[i] >= 'A' && estado[i] <= 'Z') || (estado[i] >= 'a' && estado[i] <= 'z'))) {
                return false;
            }
        }
        return true;
    }

    function validarCep(cep) {
        if (!cep) return false;
        if (cep.length !== 9) return false;
        if (cep[5] !== "-") return false;

        let quantidadeNumeros = 0;
        for (let i = 0;i < cep.length;i++) {
            if (cep[i] >= "0" && cep[i] <= "9") {
                quantidadeNumeros++;
            }
        }
        return quantidadeNumeros === 8;
    }

    function validarNascimento(data) {
        if (!data) return false;

        const partes = data.split('-');
        if (partes.length !== 3) return false;

        const dia = parseInt(partes[2]);
        const mes = parseInt(partes[1]) - 1;
        const ano = parseInt(partes[0]);

        if (isNaN(dia) || isNaN(mes) || isNaN(ano)) return false;

        const nascimento = new Date(ano, mes, dia);
        const hoje = new Date();

        if (nascimento > hoje) return false;

        let idade = hoje.getFullYear() - nascimento.getFullYear();
        let mesAtual = hoje.getMonth() - nascimento.getMonth();

        if (mesAtual < 0 || (mesAtual === 0 && hoje.getDate() < nascimento.getDate())) {
            idade--;
        }

        return idade >= 18;
    }

    function validarEspecialidade(especialidade) {
        if (!especialidade) return false;
        especialidade = especialidade.trim();
        if (especialidade.length < 3) return false;
        return true;
    }

    function limparNome(nome) {
        let res = "";
        for (let i = 0;i < nome.length;i++) {
            let c = nome[i];
            if ((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z')) {
                res += c;
            } else if (c === ' ') {
                res += c;
            } else if (c === 'Ç' || c === 'ç') {
                res += c;
            } else if (c === "'" || c === '-') {
                res += c;
            }
        }
        return res;
    }

    function limpaFormularioCepProfessor() {
        $("#enderecoProfessor").val("");
        $("#estadoProfessor").val("");
        $("#cidadeProfessor").val("");

        $("#enderecoProfessor").css("border-color", "");
        $("#estadoProfessor").css("border-color", "");
        $("#cidadeProfessor").css("border-color", "");
    }

    // ================= INICIALIZAÇÃO ================= //

    desativarBotao("#btnCadastrarProfessor");

    // ================= CPF ================= //

    $("#cpfProfessor").keyup(function() {
        let cpf = $(this).val();
        let numeros = "";

        for (let i = 0;i < cpf.length;i++) {
            if (cpf[i] >= "0" && cpf[i] <= "9") {
                numeros += cpf[i];
            }
        }

        if (numeros.length > 11) {
            numeros = numeros.substring(0, 11);
        }

        let formatado = "";
        for (let i = 0;i < numeros.length;i++) {
            if (i === 3 || i === 6) formatado += ".";
            if (i === 9) formatado += "-";
            formatado += numeros[i];
        }

        $(this).val(formatado);
        atualizarBotaoProfessor();
    });

    $("#cpfProfessor").blur(function() {
        const campo = $(this);
        const cpf = campo.val();

        if (!validarCpf(cpf)) {
            $("#ierroCpfProfessor").text("CPF inválido");
            campo.css("border-color", "red");
            atualizarBotaoProfessor();
            return;
        }

        campo.css("border-color", "green");

        $.ajax({
            url: "SvBuscarCpf",
            type: "GET",
            data: { cpf: cpf },

            success: function(response) {
                cpfProfessorExiste = (response == "true");

                if (cpfProfessorExiste) {
                    $("#ierroCpfProfessor").text("CPF já cadastrado!");
                    campo.css("border-color", "red");
                } else {
                    $("#ierroCpfProfessor").text("");
                    campo.css("border-color", "green");
                }

                atualizarBotaoProfessor();
            },

            error: function() {
                alert("Erro AJAX CPF Professor");
            }
        });
    });

    // ================= NOME ================= //

    $("#nomeProfessor").keyup(function() {
        let nome = $(this).val();
        nome = limparNome(nome);
        $(this).val(nome);
        atualizarBotaoProfessor();
    });

    $("#nomeProfessor").blur(function() {
        const campo = $(this);

        if (!validarNome(campo.val())) {
            $("#ierroNomeProfessor").text("Nome inválido");
            campo.css("border-color", "red");
        } else {
            $("#ierroNomeProfessor").text("");
            campo.css("border-color", "green");
        }

        atualizarBotaoProfessor();
    });

    // ================= EMAIL ================= //

    $("#emailProfessor").blur(function() {
        const campo = $(this);
        const email = campo.val();

        if (!validarEmail(email)) {
            $("#ierroEmailProfessor").text("Email inválido");
            campo.css("border-color", "red");
            atualizarBotaoProfessor();
            return;
        }

        campo.css("border-color", "green");

        $.ajax({
            url: "SvBuscarEmail",
            type: "GET",
            data: { email: email },

            success: function(response) {
                emailProfessorExiste = (response == "true");

                if (emailProfessorExiste) {
                    $("#ierroEmailProfessor").text("Email já cadastrado!");
                    campo.css("border-color", "red");
                } else {
                    $("#ierroEmailProfessor").text("");
                    campo.css("border-color", "green");
                }

                atualizarBotaoProfessor();
            },

            error: function() {
                alert("Erro AJAX Email Professor");
            }
        });
    });

    // ================= TELEFONE ================= //

    $("#telefoneProfessor").on("input", function() {
        const campo = $(this);

        let numeros = "";
        let valor = campo.val();

        for (let i = 0;i < valor.length;i++) {
            if (valor[i] >= "0" && valor[i] <= "9") {
                numeros += valor[i];
            }
        }

        if (numeros.length > 11) {
            numeros = numeros.substring(0, 11);
        }

        let formatado = "";
        if (numeros.length <= 2) {
            formatado = "(" + numeros;
        } else if (numeros.length <= 7) {
            formatado = "(" + numeros.slice(0, 2) + ") " + numeros.slice(2);
        } else {
            formatado = "(" + numeros.slice(0, 2) + ") " + numeros.slice(2, 7) + "-" + numeros.slice(7);
        }

        campo.val(formatado);

        if (formatado.length > 0 && !validarTelefone(formatado)) {
            $("#ierroTelefoneProfessor").text("Telefone inválido");
            campo.css("border-color", "red");
        } else if (formatado.length === 16) {
            $("#ierroTelefoneProfessor").text("");
            campo.css("border-color", "green");
        } else if (formatado.length > 0) {
            $("#ierroTelefoneProfessor").text("Telefone incompleto");
            campo.css("border-color", "yellow");
        } else {
            $("#ierroTelefoneProfessor").text("");
            campo.css("border-color", "");
        }

        atualizarBotaoProfessor();
    });

    $("#telefoneProfessor").blur(function() {
        const campo = $(this);
        const telefone = campo.val();

        if (telefone.length == 0) {
            $("#ierroTelefoneProfessor").text("Telefone obrigatório");
            campo.css("border-color", "red");
            atualizarBotaoProfessor();
            return;
        }

        if (!validarTelefone(telefone)) {
            $("#ierroTelefoneProfessor").text("Telefone inválido");
            campo.css("border-color", "red");
            atualizarBotaoProfessor();
            return;
        }

        campo.css("border-color", "green");

        $.ajax({
            url: "SvBuscarTelefone",
            type: "GET",
            data: { telefone: telefone },

            success: function(response) {
                telefoneProfessorExiste = (response == "true");

                if (telefoneProfessorExiste) {
                    $("#ierroTelefoneProfessor").text("Telefone já cadastrado!");
                    campo.css("border-color", "red");
                } else {
                    $("#ierroTelefoneProfessor").text("");
                    campo.css("border-color", "green");
                }

                atualizarBotaoProfessor();
            },

            error: function() {
                alert("Erro AJAX Telefone Professor");
            }
        });
    });

    // ================= CEP ================= //

    $("#cepProfessor").on("input", function() {
        let cep = $(this).val();
        let numeros = "";

        for (let i = 0;i < cep.length;i++) {
            if (cep[i] >= "0" && cep[i] <= "9") {
                numeros += cep[i];
            }
        }

        if (numeros.length > 8) {
            numeros = numeros.substring(0, 8);
        }

        let formatado = numeros;
        if (numeros.length > 5) {
            formatado = numeros.slice(0, 5) + "-" + numeros.slice(5);
        }

        $(this).val(formatado);

        if (formatado.length === 9) {
            $("#ierroCepProfessor").text("");
            $(this).css("border-color", "green");
        } else if (formatado.length > 0) {
            $("#ierroCepProfessor").text("CEP incompleto");
            $(this).css("border-color", "yellow");
        } else {
            $("#ierroCepProfessor").text("");
            $(this).css("border-color", "");
        }

        atualizarBotaoProfessor();
    });

    $("#cepProfessor").blur(function() {
        const campo = $(this);
        const cep = campo.val();

        if (cep.length == 0) {
            $("#ierroCepProfessor").text("CEP obrigatório");
            campo.css("border-color", "red");
            limpaFormularioCepProfessor();
            atualizarBotaoProfessor();
            return;
        }

        if (!validarCep(cep)) {
            $("#ierroCepProfessor").text("CEP inválido - formato: 00000-000");
            campo.css("border-color", "red");
            limpaFormularioCepProfessor();
            atualizarBotaoProfessor();
            return;
        }

        campo.css("border-color", "green");
        limpaFormularioCepProfessor();

        $.getJSON(
            "https://viacep.com.br/ws/" + cep + "/json/",
            function(dados) {
                if (!dados.erro) {
                    $("#enderecoProfessor").val(dados.logradouro);
                    $("#cidadeProfessor").val(dados.localidade);
                    $("#estadoProfessor").val(dados.uf);

                    $("#enderecoProfessor").css("border-color", "green");
                    $("#cidadeProfessor").css("border-color", "green");
                    $("#estadoProfessor").css("border-color", "green");

                    $("#ierroCepProfessor").text("");
                    $("#ierroEnderecoProfessor").text("");
                    $("#ierroCidadeProfessor").text("");
                    $("#ierroEstadoProfessor").text("");
                } else {
                    limpaFormularioCepProfessor();
                    $("#ierroCepProfessor").text("CEP não encontrado");
                    campo.css("border-color", "red");
                }

                atualizarBotaoProfessor();
            }
        ).fail(function() {
            limpaFormularioCepProfessor();
            $("#ierroCepProfessor").text("Erro ao buscar CEP");
            campo.css("border-color", "red");
            atualizarBotaoProfessor();
        });
    });

    // ================= SENHA ================= //

    $("#senhaProfessor").on("input", function() {
        const campo = $(this);

        if (campo.val().length > 0 && campo.val().length < 8) {
            $("#ierroSenhaProfessor").text("Mínimo de 8 caracteres");
            campo.css("border-color", "yellow");
        } else if (campo.val().length >= 8 && validarSenha(campo.val())) {
            $("#ierroSenhaProfessor").text("");
            campo.css("border-color", "green");
        } else if (campo.val().length >= 8 && !validarSenha(campo.val())) {
            $("#ierroSenhaProfessor").text("Senha deve ter letra maiúscula e número");
            campo.css("border-color", "red");
        } else {
            $("#ierroSenhaProfessor").text("");
            campo.css("border-color", "");
        }

        atualizarBotaoProfessor();
    });

    $("#senhaProfessor").blur(function() {
        const campo = $(this);

        if (campo.val().length == 0) {
            $("#ierroSenhaProfessor").text("Senha obrigatória");
            campo.css("border-color", "red");
        } else if (!validarSenha(campo.val())) {
            if (campo.val().length < 8) {
                $("#ierroSenhaProfessor").text("Mínimo de 8 caracteres");
            } else {
                $("#ierroSenhaProfessor").text("Senha deve ter letra maiúscula e número");
            }
            campo.css("border-color", "red");
        } else {
            $("#ierroSenhaProfessor").text("");
            campo.css("border-color", "green");
        }

        atualizarBotaoProfessor();
    });

    // ================= ENDEREÇO ================= //

    $("#enderecoProfessor").on("input", function() {
        const campo = $(this);

        if (campo.val().length > 0 && !validarEndereco(campo.val())) {
            $("#ierroEnderecoProfessor").text("Endereço inválido");
            campo.css("border-color", "yellow");
        } else if (campo.val().length > 0 && validarEndereco(campo.val())) {
            $("#ierroEnderecoProfessor").text("");
            campo.css("border-color", "green");
        } else {
            $("#ierroEnderecoProfessor").text("");
            campo.css("border-color", "");
        }

        atualizarBotaoProfessor();
    });

    $("#enderecoProfessor").blur(function() {
        const campo = $(this);

        if (campo.val().length == 0) {
            $("#ierroEnderecoProfessor").text("Endereço obrigatório");
            campo.css("border-color", "red");
        } else if (!validarEndereco(campo.val())) {
            $("#ierroEnderecoProfessor").text("Endereço inválido");
            campo.css("border-color", "red");
        } else {
            $("#ierroEnderecoProfessor").text("");
            campo.css("border-color", "green");
        }

        atualizarBotaoProfessor();
    });

    // ================= CIDADE ================= //

    $("#cidadeProfessor").on("input", function() {
        const campo = $(this);

        if (campo.val().length > 0 && !validarCidade(campo.val())) {
            $("#ierroCidadeProfessor").text("Cidade inválida");
            campo.css("border-color", "yellow");
        } else if (campo.val().length > 0 && validarCidade(campo.val())) {
            $("#ierroCidadeProfessor").text("");
            campo.css("border-color", "green");
        } else {
            $("#ierroCidadeProfessor").text("");
            campo.css("border-color", "");
        }

        atualizarBotaoProfessor();
    });

    $("#cidadeProfessor").blur(function() {
        const campo = $(this);

        if (campo.val().length == 0) {
            $("#ierroCidadeProfessor").text("Cidade obrigatória");
            campo.css("border-color", "red");
        } else if (!validarCidade(campo.val())) {
            $("#ierroCidadeProfessor").text("Cidade inválida");
            campo.css("border-color", "red");
        } else {
            $("#ierroCidadeProfessor").text("");
            campo.css("border-color", "green");
        }

        atualizarBotaoProfessor();
    });

    // ================= ESTADO ================= //

    $("#estadoProfessor").on("input", function() {
        const campo = $(this);
        let valor = campo.val().toUpperCase();
        campo.val(valor);

        if (valor.length > 0 && valor.length < 2) {
            $("#ierroEstadoProfessor").text("Digite 2 caracteres (UF)");
            campo.css("border-color", "yellow");
        } else if (valor.length === 2 && validarEstado(valor)) {
            $("#ierroEstadoProfessor").text("");
            campo.css("border-color", "green");
        } else if (valor.length > 0 && !validarEstado(valor)) {
            $("#ierroEstadoProfessor").text("Estado inválido");
            campo.css("border-color", "red");
        } else {
            $("#ierroEstadoProfessor").text("");
            campo.css("border-color", "");
        }

        atualizarBotaoProfessor();
    });

    $("#estadoProfessor").blur(function() {
        const campo = $(this);

        if (campo.val().length == 0) {
            $("#ierroEstadoProfessor").text("Estado obrigatório");
            campo.css("border-color", "red");
        } else if (!validarEstado(campo.val())) {
            $("#ierroEstadoProfessor").text("Estado inválido - use 2 letras (UF)");
            campo.css("border-color", "red");
        } else {
            $("#ierroEstadoProfessor").text("");
            campo.css("border-color", "green");
        }

        atualizarBotaoProfessor();
    });

    // ================= NASCIMENTO ================= //

    $("#nascimentoProfessor").on("change", function() {
        const campo = $(this);
        const dataValue = campo.val();

        if (dataValue) {
            const partes = dataValue.split('-');
            const dataFormatada = partes[2] + '/' + partes[1] + '/' + partes[0];

            if (!validarNascimento(dataValue)) {
                $("#ierroNascimentoProfessor").text("Data inválida (idade mínima 18 anos)");
                campo.css("border-color", "red");
            } else {
                $("#ierroNascimentoProfessor").text("");
                campo.css("border-color", "green");
            }
        } else {
            $("#ierroNascimentoProfessor").text("");
            campo.css("border-color", "");
        }

        atualizarBotaoProfessor();
    });

    $("#nascimentoProfessor").blur(function() {
        const campo = $(this);
        const dataValue = campo.val();

        if (dataValue.length == 0) {
            $("#ierroNascimentoProfessor").text("Data de nascimento obrigatória");
            campo.css("border-color", "red");
        } else {
            if (!validarNascimento(dataValue)) {
                $("#ierroNascimentoProfessor").text("Data inválida (idade mínima 18 anos)");
                campo.css("border-color", "red");
            } else {
                $("#ierroNascimentoProfessor").text("");
                campo.css("border-color", "green");
            }
        }

        atualizarBotaoProfessor();
    });

    // ================= ESPECIALIDADE ================= //

    $("#especialidadeProfessor").keyup(function() {
        const campo = $(this);
        const valor = campo.val();

        if (valor.length > 0 && !validarEspecialidade(valor)) {
            $("#ierroEspecialidadeProfessor").text("Mínimo 3 caracteres");
            campo.css("border-color", "yellow");
        } else if (valor.length > 0 && validarEspecialidade(valor)) {
            $("#ierroEspecialidadeProfessor").text("");
            campo.css("border-color", "green");
        } else {
            $("#ierroEspecialidadeProfessor").text("");
            campo.css("border-color", "");
        }

        atualizarBotaoProfessor();
    });

    $("#especialidadeProfessor").blur(function() {
        const campo = $(this);
        const valor = campo.val().trim();

        if (valor.length == 0) {
            $("#ierroEspecialidadeProfessor").text("Campo obrigatório");
            campo.css("border-color", "red");
        } else if (!validarEspecialidade(valor)) {
            $("#ierroEspecialidadeProfessor").text("Mínimo 3 caracteres");
            campo.css("border-color", "red");
        } else {
            $("#ierroEspecialidadeProfessor").text("");
            campo.css("border-color", "green");
        }

        atualizarBotaoProfessor();
    });

    // ================= FORMAÇÃO ================= //

    $("#formacaoProfessor").keyup(function() {
        const campo = $(this);
        const valor = campo.val();

        if (valor.length > 0 && valor.length < 3) {
            $("#ierroFormacaoProfessor").text("Mínimo 3 caracteres (opcional)");
            campo.css("border-color", "yellow");
        } else if (valor.length >= 3) {
            $("#ierroFormacaoProfessor").text("");
            campo.css("border-color", "green");
        } else {
            $("#ierroFormacaoProfessor").text("");
            campo.css("border-color", "");
        }

        atualizarBotaoProfessor();
    });

    // ================= SUBMISSÃO FORMULÁRIO PROFESSOR ================= //

    $("#form-cadastro-professor").submit(function(e) {
        e.preventDefault();

        if (!validarFormProfessor()) {
            $("#msgErroGeral").text("Preencha todos os campos corretamente.").css("color", "#f87171");
            return;
        }

        const dados = {
            nome: $("#nomeProfessor").val().trim(),
            cpf: $("#cpfProfessor").val().trim(),
            email: $("#emailProfessor").val().trim(),
            telefone: $("#telefoneProfessor").val().trim(),
            dataNascimento: $("#nascimentoProfessor").val(),
            cep: $("#cepProfessor").val().trim(),
            endereco: $("#enderecoProfessor").val().trim(),
            cidade: $("#cidadeProfessor").val().trim(),
            estado: $("#estadoProfessor").val().trim(),
            senha: $("#senhaProfessor").val(),
            especialidade: $("#especialidadeProfessor").val().trim(),
            formacao: $("#formacaoProfessor").val().trim()
        };

        const btn = $(this).find("#btnCadastrarProfessor");
        const textoOriginal = btn.text();
        btn.text("Cadastrando...").prop("disabled", true);

        $.ajax({
            url: "SvCadastrarProfessor",
            type: "POST",
            data: dados,

            success: function(response) {
                $("#msgErroGeral").text("✅ " + response).css("color", "#22c55e");

                // Limpa formulário
                $("#form-cadastro-professor")[0].reset();
                $("input").css("border-color", "");
                $(".error-msg").text("");
                $(".input-error").removeClass("input-error");

                // Reseta flags
                cpfProfessorExiste = false;
                emailProfessorExiste = false;
                telefoneProfessorExiste = false;

                // Desativa botão
                desativarBotao("#btnCadastrarProfessor");

                btn.text(textoOriginal).prop("disabled", false);
            },

            error: function() {
                $("#msgErroGeral").text("❌ Erro ao cadastrar professor. Tente novamente.").css("color", "#f87171");
                btn.text(textoOriginal).prop("disabled", false);
            }
        });
    });

    console.log('✅ Formulário de Professor inicializado!');
});