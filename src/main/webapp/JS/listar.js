$(document).ready(function() {

    // ================= FLAGS ================= // 
    let cpfJaExiste = false;
    let emailExiste = false;
    let telefoneExiste = false;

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

    // ================= FUNÇÕES DE VALIDAÇÃO ================= //

    function validarCpf(cpf) {
        if (!cpf) return false;
        if (cpf.length !== 14) return false;
        if (cpf[3] !== "." || cpf[7] !== "." || cpf[11] !== "-") return false;
        return true;
    }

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

        // Aceita tanto YYYY-MM-DD quanto DD/MM/YYYY
        let dia, mes, ano;

        // Se vier com barras (DD/MM/YYYY)
        if (data.includes('/')) {
            const partes = data.split('/');
            if (partes.length !== 3) return false;
            dia = parseInt(partes[0]);
            mes = parseInt(partes[1]) - 1;
            ano = parseInt(partes[2]);
        } else {
            // (YYYY-MM-DD)
            const partes = data.split('-');
            if (partes.length !== 3) return false;
            dia = parseInt(partes[2]);
            mes = parseInt(partes[1]) - 1;
            ano = parseInt(partes[0]);
        }

        if (isNaN(dia) || isNaN(mes) || isNaN(ano)) return false;

        const nascimento = new Date(ano, mes, dia);
        const hoje = new Date();

        if (nascimento > hoje) return false;

        let idade = hoje.getFullYear() - nascimento.getFullYear();
        let mesAtual = hoje.getMonth() - nascimento.getMonth();

        if (mesAtual < 0 || (mesAtual === 0 && hoje.getDate() < nascimento.getDate())) {
            idade--;
        }

        return idade >= 3;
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

    // ================= VALIDAÇÃO SEÇÃO 1 ================= //

    function validarSecao1() {
        return (
            validarCpf($("#cpf").val()) &&
            validarNome($("#name").val()) &&
            validarEmail($("#email").val()) &&
            validarTelefone($("#telefone").val()) &&
            validarSenha($("#senha").val()) &&
            validarEndereco($("#endereco").val()) &&
            validarCidade($("#cidade").val()) &&
            validarEstado($("#estado").val()) &&
            validarCep($("#cep").val()) &&
            validarNascimento($("#nascimento").val()) &&
            cpfJaExiste == false &&
            emailExiste == false &&
            telefoneExiste == false
        );
    }

    function atualizarBotaoContinuar() {
        if (validarSecao1()) {
            ativarBotao("#btnContinuar");
        } else {
            desativarBotao("#btnContinuar");
        }
    }

    // ================= VALIDAÇÃO SEÇÃO 2 ================= //

    // Função responsável por validar todos os campos da seção 2
    function validarSecao2() {

        // Assume que todos os campos estão válidos
        let valido = true;

        // Array contendo os IDs dos inputs que serão validados
        const campos = [
            'matricula',
            'dataMatricula',
            'anoEscolar',
            'turma',
            'turno',
            'responsavel'
        ];

        // Percorre cada elemento do array "campos"
        campos.forEach(function(id) {

            // Pega o valor do input correspondente ao ID e remove espaços extras
            const valor = $('#' + id).val().trim();

            // Monta automaticamente o ID da mensagem de erro
            // Exemplo:
            // matricula -> #ierroMatricula
            const errorId = '#ierro' + id.charAt(0).toUpperCase() + id.slice(1);

            // Verifica se o campo está vazio
            if (!valor) {

                // Exibe a mensagem de erro
                $(errorId).text('Campo obrigatório');

                // Destaca o campo com erro
                $('#' + id).addClass('input-error');

                // Marca a validação como inválida
                valido = false;

            } else {

                // Remove a mensagem de erro
                $(errorId).text('');

                // Remove o destaque de erro
                $('#' + id).removeClass('input-error');
            }
        });

        // Pega o valor da matrícula
        const matricula = $("#matricula").val().trim();

        // Verifica se a matrícula possui entre 8 e 10 caracteres
        if (matricula && (matricula.length < 8 || matricula.length > 10)) {

            // Exibe a mensagem de erro
            $("#ierroMatricula").text("Matrícula deve ter entre 8 e 10 dígitos");

            // Destaca o campo
            $("#matricula").addClass('input-error');

            // Marca a validação como inválida
            valido = false;
        }

        // Pega a data informada no campo de matrícula
        const dataMatricula = $("#dataMatricula").val();

        // Só faz a validação se o usuário preencheu o campo
        if (dataMatricula) {

            // Obtém a data atual
            const hoje = new Date();

            // Converte a data digitada para um objeto Date
            const dataMat = new Date(dataMatricula);

            // Verifica se a data informada é futura
            if (dataMat > hoje) {

                // Exibe a mensagem de erro
                $("#ierroDataMatricula").text("Data não pode ser futura");

                // Destaca o campo
                $("#dataMatricula").addClass('input-error');

                // Marca a validação como inválida
                valido = false;
            }
        }

        // Retorna true se todas as validações passaram
        // ou false se algum erro foi encontrado
        return valido;
    }

    function atualizarBotaoCadastrar() {
        if (validarSecao2()) {
            ativarBotao("#btnCadastrar");
        } else {
            desativarBotao("#btnCadastrar");
        }
    }

    // ================= INICIALIZAÇÃO ================= //

    desativarBotao("#btnCadastrar");
    desativarBotao("#btnContinuar");

    $("#ierroCpf, #ierroNome, #ierroEmail, #ierroTelefone").text("");

    // ================= CARREGAR TURMAS VIA AJAX ================= //

    // Array que armazenará todas as turmas recebidas do servidor
    let todasTurmas = [];

    // Função responsável por buscar as turmas no servidor
    function carregarTurmas() {

        // Faz uma requisição AJAX para o Servlet "SvBuscarTurmas"
        $.ajax({

            url: "SvBuscarTurmas",
            type: "GET",
            dataType: "json",
            success: function(response) {

                // Salva todas as turmas no array
                todasTurmas = response;

                // Seleciona o elemento <select> das turmas
                const select = $("#turma");

                // Remove todas as opções existentes
                select.empty();

                // Adiciona a opção padrão
                select.append('<option value="">Selecione uma turma</option>');

                // Verifica se existem turmas retornadas pelo servidor
                if (response && response.length > 0) {

                    // Percorre cada turma recebida
                    $.each(response, function(index, turma) {

                        // Adiciona uma nova opção ao select
                        // value = id da turma
                        // texto = nome da turma
                        select.append(
                            '<option value="' + turma.id + '">' + turma.nome + '</option>'
                        );
                    });

                } else {

                    // Caso não existam turmas
                    select.append('<option value="">Nenhuma turma disponível</option>');
                }
            },

            // Executado caso ocorra algum erro na requisição
            error: function() {

                // Seleciona o select
                const select = $("#turma");

                // Remove as opções existentes
                select.empty();

                // Exibe uma mensagem de erro no select
                select.append('<option value="">Erro ao carregar turmas</option>');

                // Mostra o erro no console do navegador
                console.error("Erro ao buscar turmas");
            }
        });
    }
    // Carrega turmas ao iniciar
    carregarTurmas();

    // ================= CPF ================= //

    $("#cpf").keyup(function() {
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
        atualizarBotaoContinuar();
    });

    $("#cpf").blur(function() {
        const campo = $(this);
        const cpf = campo.val();

        if (!validarCpf(cpf)) {
            $("#ierroCpf").text("CPF inválido");
            campo.css("border-color", "red");
            atualizarBotaoContinuar();
            return;
        }

        campo.css("border-color", "green");

        $.ajax({
            url: "SvBuscarCpf",
            type: "GET",
            data: { cpf: cpf },
            success: function(response) {
                cpfJaExiste = (response == "true");
                if (cpfJaExiste) {
                    $("#ierroCpf").text("CPF já cadastrado!");
                    campo.css("border-color", "red");
                } else {
                    $("#ierroCpf").text("");
                    campo.css("border-color", "green");
                }
                atualizarBotaoContinuar();
            },
            error: function() {
                alert("Erro AJAX CPF");
            }
        });
    });

    // ================= NOME ================= //

    $("#name").keyup(function() {
        let nome = $(this).val();
        nome = limparNome(nome);
        $(this).val(nome);
        atualizarBotaoContinuar();
    });

    $("#name").blur(function() {
        const campo = $(this);
        if (!validarNome(campo.val())) {
            $("#ierroNome").text("Nome inválido");
            campo.css("border-color", "red");
        } else {
            $("#ierroNome").text("");
            campo.css("border-color", "green");
        }
        atualizarBotaoContinuar();
    });

    // ================= EMAIL ================= //

    $("#email").blur(function() {
        const campo = $(this);
        const email = campo.val();

        if (!validarEmail(email)) {
            $("#ierroEmail").text("Email inválido");
            campo.css("border-color", "red");
            atualizarBotaoContinuar();
            return;
        }

        campo.css("border-color", "green");

        $.ajax({
            url: "SvBuscarEmail",
            type: "GET",
            data: { email: email },
            success: function(response) {
                emailExiste = (response == "true");
                if (emailExiste) {
                    $("#ierroEmail").text("Email já cadastrado!");
                    campo.css("border-color", "red");
                } else {
                    $("#ierroEmail").text("");
                    campo.css("border-color", "green");
                }
                atualizarBotaoContinuar();
            },
            error: function() {
                alert("Erro AJAX Email");
            }
        });
    });

    // ================= TELEFONE ================= //

    $("#telefone").on("input", function() {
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
            $("#ierroTelefone").text("Telefone inválido");
            campo.css("border-color", "red");
        } else if (formatado.length === 16) {
            $("#ierroTelefone").text("");
            campo.css("border-color", "green");
        } else if (formatado.length > 0) {
            $("#ierroTelefone").text("Telefone incompleto");
            campo.css("border-color", "yellow");
        } else {
            $("#ierroTelefone").text("");
            campo.css("border-color", "");
        }

        atualizarBotaoContinuar();
    });

    $("#telefone").blur(function() {
        const campo = $(this);
        const telefone = campo.val();

        if (telefone.length == 0) {
            $("#ierroTelefone").text("Telefone obrigatório");
            campo.css("border-color", "red");
            atualizarBotaoContinuar();
            return;
        }

        if (!validarTelefone(telefone)) {
            $("#ierroTelefone").text("Telefone inválido");
            campo.css("border-color", "red");
            atualizarBotaoContinuar();
            return;
        }

        campo.css("border-color", "green");

        $.ajax({
            url: "SvBuscarTelefone",
            type: "GET",
            data: { telefone: telefone },
            success: function(response) {
                telefoneExiste = (response == "true");
                if (telefoneExiste) {
                    $("#ierroTelefone").text("Telefone já cadastrado!");
                    campo.css("border-color", "red");
                } else {
                    $("#ierroTelefone").text("");
                    campo.css("border-color", "green");
                }
                atualizarBotaoContinuar();
            },
            error: function() {
                alert("Erro AJAX Telefone");
            }
        });
    });

    // ================= CEP ================= //

    function limpaFormularioCep() {
        $("#endereco").val("");
        $("#estado").val("");
        $("#cidade").val("");
        $("#endereco").css("border-color", "");
        $("#estado").css("border-color", "");
        $("#cidade").css("border-color", "");
    }

    $("#cep").on("input", function() {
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
            $("#ierroCep").text("");
            $(this).css("border-color", "green");
        } else if (formatado.length > 0) {
            $("#ierroCep").text("CEP incompleto");
            $(this).css("border-color", "yellow");
        } else {
            $("#ierroCep").text("");
            $(this).css("border-color", "");
        }

        atualizarBotaoContinuar();
    });

    $("#cep").blur(function() {
        const campo = $(this);
        const cep = campo.val();

        if (cep.length == 0) {
            $("#ierroCep").text("CEP obrigatório");
            campo.css("border-color", "red");
            limpaFormularioCep();
            atualizarBotaoContinuar();
            return;
        }

        if (!validarCep(cep)) {
            $("#ierroCep").text("CEP inválido - formato: 00000-000");
            campo.css("border-color", "red");
            limpaFormularioCep();
            atualizarBotaoContinuar();
            return;
        }

        campo.css("border-color", "green");
        limpaFormularioCep();

        $.getJSON(
            "https://viacep.com.br/ws/" + cep + "/json/",
            function(dados) {
                if (!dados.erro) {
                    $("#endereco").val(dados.logradouro);
                    $("#cidade").val(dados.localidade);
                    $("#estado").val(dados.uf);

                    $("#endereco").css("border-color", "green");
                    $("#cidade").css("border-color", "green");
                    $("#estado").css("border-color", "green");

                    $("#ierroCep").text("");
                    $("#ierroEndereco").text("");
                    $("#ierroCidade").text("");
                    $("#ierroEstado").text("");
                } else {
                    limpaFormularioCep();
                    $("#ierroCep").text("CEP não encontrado");
                    campo.css("border-color", "red");
                }
                atualizarBotaoContinuar();
            }
        ).fail(function() {
            limpaFormularioCep();
            $("#ierroCep").text("Erro ao buscar CEP");
            campo.css("border-color", "red");
            atualizarBotaoContinuar();
        });
    });

    // ================= SENHA ================= //

    $("#senha").on("input", function() {
        const campo = $(this);

        if (campo.val().length > 0 && campo.val().length < 8) {
            $("#ierroSenha").text("Mínimo de 8 caracteres");
            campo.css("border-color", "yellow");
        } else if (campo.val().length >= 8 && validarSenha(campo.val())) {
            $("#ierroSenha").text("");
            campo.css("border-color", "green");
        } else if (campo.val().length >= 8 && !validarSenha(campo.val())) {
            $("#ierroSenha").text("Senha deve ter letra maiúscula e número");
            campo.css("border-color", "red");
        } else {
            $("#ierroSenha").text("");
            campo.css("border-color", "");
        }

        atualizarBotaoContinuar();
    });

    $("#senha").blur(function() {
        const campo = $(this);

        if (campo.val().length == 0) {
            $("#ierroSenha").text("Senha obrigatória");
            campo.css("border-color", "red");
        } else if (!validarSenha(campo.val())) {
            if (campo.val().length < 8) {
                $("#ierroSenha").text("Mínimo de 8 caracteres");
            } else {
                $("#ierroSenha").text("Senha deve ter letra maiúscula e número");
            }
            campo.css("border-color", "red");
        } else {
            $("#ierroSenha").text("");
            campo.css("border-color", "green");
        }

        atualizarBotaoContinuar();
    });

    // ================= ENDEREÇO ================= //

    $("#endereco").on("input", function() {
        const campo = $(this);

        if (campo.val().length > 0 && !validarEndereco(campo.val())) {
            $("#ierroEndereco").text("Endereço inválido");
            campo.css("border-color", "yellow");
        } else if (campo.val().length > 0 && validarEndereco(campo.val())) {
            $("#ierroEndereco").text("");
            campo.css("border-color", "green");
        } else {
            $("#ierroEndereco").text("");
            campo.css("border-color", "");
        }

        atualizarBotaoContinuar();
    });

    $("#endereco").blur(function() {
        const campo = $(this);

        if (campo.val().length == 0) {
            $("#ierroEndereco").text("Endereço obrigatório");
            campo.css("border-color", "red");
        } else if (!validarEndereco(campo.val())) {
            $("#ierroEndereco").text("Endereço inválido");
            campo.css("border-color", "red");
        } else {
            $("#ierroEndereco").text("");
            campo.css("border-color", "green");
        }

        atualizarBotaoContinuar();
    });

    // ================= CIDADE ================= //

    $("#cidade").on("input", function() {
        const campo = $(this);

        if (campo.val().length > 0 && !validarCidade(campo.val())) {
            $("#ierroCidade").text("Cidade inválida");
            campo.css("border-color", "yellow");
        } else if (campo.val().length > 0 && validarCidade(campo.val())) {
            $("#ierroCidade").text("");
            campo.css("border-color", "green");
        } else {
            $("#ierroCidade").text("");
            campo.css("border-color", "");
        }

        atualizarBotaoContinuar();
    });

    $("#cidade").blur(function() {
        const campo = $(this);

        if (campo.val().length == 0) {
            $("#ierroCidade").text("Cidade obrigatória");
            campo.css("border-color", "red");
        } else if (!validarCidade(campo.val())) {
            $("#ierroCidade").text("Cidade inválida");
            campo.css("border-color", "red");
        } else {
            $("#ierroCidade").text("");
            campo.css("border-color", "green");
        }

        atualizarBotaoContinuar();
    });

    // ================= ESTADO ================= //

    $("#estado").on("input", function() {
        const campo = $(this);
        let valor = campo.val().toUpperCase();
        campo.val(valor);

        if (valor.length > 0 && valor.length < 2) {
            $("#ierroEstado").text("Digite 2 caracteres (UF)");
            campo.css("border-color", "yellow");
        } else if (valor.length === 2 && validarEstado(valor)) {
            $("#ierroEstado").text("");
            campo.css("border-color", "green");
        } else if (valor.length > 0 && !validarEstado(valor)) {
            $("#ierroEstado").text("Estado inválido");
            campo.css("border-color", "red");
        } else {
            $("#ierroEstado").text("");
            campo.css("border-color", "");
        }

        atualizarBotaoContinuar();
    });

    $("#estado").blur(function() {
        const campo = $(this);

        if (campo.val().length == 0) {
            $("#ierroEstado").text("Estado obrigatório");
            campo.css("border-color", "red");
        } else if (!validarEstado(campo.val())) {
            $("#ierroEstado").text("Estado inválido - use 2 letras (UF)");
            campo.css("border-color", "red");
        } else {
            $("#ierroEstado").text("");
            campo.css("border-color", "green");
        }

        atualizarBotaoContinuar();
    });

    // ================= NASCIMENTO ================= //

    $("#nascimento").on("change", function() {
        const campo = $(this);
        const dataValue = campo.val();

        if (dataValue) {
            if (!validarNascimento(dataValue)) {
                $("#ierroNascimento").text("Data inválida (idade mínima 3 anos)");
                campo.css("border-color", "red");
            } else {
                $("#ierroNascimento").text("");
                campo.css("border-color", "green");
            }
        } else {
            $("#ierroNascimento").text("");
            campo.css("border-color", "");
        }

        atualizarBotaoContinuar();
    });

    $("#nascimento").blur(function() {
        const campo = $(this);
        const dataValue = campo.val();

        if (dataValue.length == 0) {
            $("#ierroNascimento").text("Data de nascimento obrigatória");
            campo.css("border-color", "red");
        } else {
            if (!validarNascimento(dataValue)) {
                $("#ierroNascimento").text("Data inválida (idade mínima 3 anos)");
                campo.css("border-color", "red");
            } else {
                $("#ierroNascimento").text("");
                campo.css("border-color", "green");
            }
        }

        atualizarBotaoContinuar();
    });

    // ================= SEÇÃO 2 - VALIDAÇÕES ================= //

    // Matrícula - limite de 10 caracteres
    $("#matricula").on("input", function() {
        const campo = $(this);
        let valor = campo.val();
        valor = valor.replace(/\D/g, '');
        if (valor.length > 10) {
            valor = valor.substring(0, 10);
        }
        campo.val(valor);

        if (valor.length > 0 && valor.length < 8) {
            $("#ierroMatricula").text("Mínimo 8 dígitos");
            campo.addClass("input-error");
        } else if (valor.length >= 8 && valor.length <= 10) {
            $("#ierroMatricula").text("");
            campo.removeClass("input-error");
        } else {
            $("#ierroMatricula").text("");
            campo.removeClass("input-error");
        }

        atualizarBotaoCadastrar();
    });

    // Data Matrícula
    $("#dataMatricula").on("change", function() {
        const campo = $(this);
        const dataValue = campo.val();

        if (dataValue) {
            const hoje = new Date();
            const dataMat = new Date(dataValue);
            if (dataMat > hoje) {
                $("#ierroDataMatricula").text("Data não pode ser futura");
                campo.addClass("input-error");
            } else {
                $("#ierroDataMatricula").text("");
                campo.removeClass("input-error");
            }
        } else {
            $("#ierroDataMatricula").text("");
            campo.removeClass("input-error");
        }

        atualizarBotaoCadastrar();
    });

    // Ano Escolar
    $("#anoEscolar").on("change", function() {
        const campo = $(this);
        const valor = campo.val();

        if (!valor) {
            $("#ierroAnoEscolar").text("Campo obrigatório");
            campo.addClass("input-error");
        } else {
            $("#ierroAnoEscolar").text("");
            campo.removeClass("input-error");
        }

        atualizarBotaoCadastrar();
    });

    // Turma
    $("#turma").on("change", function() {
        const campo = $(this);
        const valor = campo.val();

        if (!valor) {
            $("#ierroTurma").text("Campo obrigatório");
            campo.addClass("input-error");
        } else {
            $("#ierroTurma").text("");
            campo.removeClass("input-error");
        }

        atualizarBotaoCadastrar();
    });

    // Turno
    $("#turno").on("change", function() {
        const campo = $(this);
        const valor = campo.val();

        if (!valor) {
            $("#ierroTurno").text("Campo obrigatório");
            campo.addClass("input-error");
        } else {
            $("#ierroTurno").text("");
            campo.removeClass("input-error");
        }

        atualizarBotaoCadastrar();
    });

    // Responsável
    $("#responsavel").on("input", function() {
        const campo = $(this);
        const valor = campo.val().trim();

        if (valor.length > 0 && valor.length < 3) {
            $("#ierroResponsavel").text("Mínimo 3 caracteres");
            campo.addClass("input-error");
        } else if (valor.length >= 3) {
            $("#ierroResponsavel").text("");
            campo.removeClass("input-error");
        } else {
            $("#ierroResponsavel").text("");
            campo.removeClass("input-error");
        }

        atualizarBotaoCadastrar();
    });

    $("#responsavel").blur(function() {
        const campo = $(this);
        const valor = campo.val().trim();

        if (valor.length == 0) {
            $("#ierroResponsavel").text("Campo obrigatório");
            campo.addClass("input-error");
        } else if (valor.length < 3) {
            $("#ierroResponsavel").text("Mínimo 3 caracteres");
            campo.addClass("input-error");
        } else {
            $("#ierroResponsavel").text("");
            campo.removeClass("input-error");
        }

        atualizarBotaoCadastrar();
    });

    // ================= FILTRAR TURMAS POR ANO ================= //

    $("#anoEscolar").on("change", function() {
        const anoSelecionado = $(this).val();
        const selectTurma = $("#turma");

        selectTurma.empty();
        selectTurma.append('<option value="">Selecione uma turma</option>');

        if (anoSelecionado && todasTurmas.length > 0) {
            let encontrou = false;
            $.each(todasTurmas, function(index, turma) {
                if (turma.ano === anoSelecionado) {
                    selectTurma.append('<option value="' + turma.id + '">' + turma.nome + '</option>');
                    encontrou = true;
                }
            });

            if (!encontrou) {
                selectTurma.append('<option value="">Nenhuma turma para este ano</option>');
            }
        } else if (todasTurmas.length > 0) {
            $.each(todasTurmas, function(index, turma) {
                selectTurma.append('<option value="' + turma.id + '">' + turma.nome + '</option>');
            });
        }

        $("#turma").trigger('change');
        atualizarBotaoCadastrar();
    });

    // ================= NAVEGAÇÃO ENTRE SEÇÕES ================= //

    // Botão Continuar - SÓ AVANÇA SE A SEÇÃO 1 FOR VÁLIDA
    $("#btnContinuar").click(function() {
        if (!validarSecao1()) {
            $("#msgErroGeral").text("Preencha todos os dados pessoais corretamente.").css("color", "#f87171");
            return;
        }

        // Avança para a seção 2
        $("#secao1").slideUp(400, function() {
            $("#secao2").slideDown(400);
        });

        // Atualiza os steps
        $("#step1").removeClass("active");
        $("#step2").addClass("active");

        // Atualiza o botão cadastrar
        atualizarBotaoCadastrar();
    });

    // Botão Voltar
    $("#btnVoltar").click(function() {
        $("#secao2").slideUp(400, function() {
            $("#secao1").slideDown(400);
        });

        $("#step2").removeClass("active");
        $("#step1").addClass("active");
    });

    // ================= CADASTRO FINAL ================= //

    $("#btnCadastrar").click(function(e) {
        e.preventDefault();

        if (!validarSecao2()) {
            $("#msgErroGeral").text("Preencha todos os campos de matrícula corretamente.").css("color", "#f87171");
            return;
        }

        const dados = {
            cpf: $("#cpf").val(),
            name: $("#name").val(),
            email: $("#email").val(),
            telefone: $("#telefone").val(),
            senha: $("#senha").val(),
            endereco: $("#endereco").val(),
            cidade: $("#cidade").val(),
            estado: $("#estado").val(),
            cep: $("#cep").val(),
            nascimento: $("#nascimento").val(),
            matricula: $("#matricula").val(),
            dataMatricula: $("#dataMatricula").val(),
            anoEscolar: $("#anoEscolar").val(),
            turma: $("#turma").val(),
            turno: $("#turno").val(),
            responsavel: $("#responsavel").val()
        };

        const btn = $(this);
        const textoOriginal = btn.text();
        btn.text("Cadastrando...").prop("disabled", true);

        $.ajax({
            url: "SvCadastrar",
            type: "POST",
            data: dados,
            success: function(response) {
                alert("✅ " + response);

                $("input").val("");
                $("select").val("");
                $("input").css("border-color", "");
                $(".error-msg").text("");
                $(".input-error").removeClass("input-error");

                cpfJaExiste = false;
                emailExiste = false;
                telefoneExiste = false;

                $("#secao2").hide();
                $("#secao1").show();
                $("#step2").removeClass("active");
                $("#step1").addClass("active");

                desativarBotao("#btnCadastrar");
                desativarBotao("#btnContinuar");

                btn.text(textoOriginal).prop("disabled", false);
            },
            error: function(xhr) {
                alert("❌ " + xhr.responseText);
                btn.text(textoOriginal).prop("disabled", false);
            }
        });
    });

    console.log('✅ Formulário de Aluno inicializado!');
});