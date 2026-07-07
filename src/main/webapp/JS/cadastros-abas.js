$(document).ready(function() {

    // ================= CONTROLE DE ABAS ================= //

    // Botões de seleção
    const btnAluno = $('#btnCadastroAluno');
    const btnTurma = $('#btnCadastroTurma');
    const btnProfessor = $('#btnCadastroProfessor');
    const formAluno = $('#formAluno');
    const formTurma = $('#formTurma');
    const formProfessor = $('#formProfessor');
    const containerTitulo = $('#container h2');

    // Alternar para formulário de Aluno
    btnAluno.click(function() {
        btnAluno.addClass('ativo');
        btnTurma.removeClass('ativo');
        btnProfessor.removeClass('ativo');

        formAluno.show();
        formTurma.hide(); // oculta
        formProfessor.hide(); // oculta

        containerTitulo.text('Cadastro de Aluno');
        $('#msgErroGeral').text('');
    });

    // Alternar para formulário de Turma
    btnTurma.click(function() {
        btnTurma.addClass('ativo');
        btnAluno.removeClass('ativo');
        btnProfessor.removeClass('ativo');

        formTurma.show();
        formAluno.hide();
        formProfessor.hide();

        containerTitulo.text('Cadastro de Turma');
        $('#msgErroGeral').text('');

        if (typeof carregarProfessores === 'function') {
            carregarProfessores();
        }
    });

    // Alternar para formulário de Professor
    btnProfessor.click(function() {
        btnProfessor.addClass('ativo');
        btnAluno.removeClass('ativo');
        btnTurma.removeClass('ativo');

        formProfessor.show();
        formAluno.hide();
        formTurma.hide();

        containerTitulo.text('Cadastro de Professor');
        $('#msgErroGeral').text('');
    });

    console.log('✅ Controle de Abas inicializado!');
});