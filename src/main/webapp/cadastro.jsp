<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="pt-BR">

<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Cadastro de Alunos</title>

<!-- Google Fonts -->
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="preconnect" href="https://fonts.gstatic.com">
<link
	href="https://fonts.googleapis.com/css2?family=Inter:opsz,wght@14..32,300;14..32,400;14..32,500;14..32,600;14..32,700&display=swap"
	rel="stylesheet">

<link rel="stylesheet" href="CSS/cadastro.css">

<!-- Importando jQuery -->
<script
	src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
</head>

<body>

	<header>
		<h1>🎓 Sistema de Alunos</h1>
		<p>Gerencie seus alunos com praticidade e eficiência</p>
	</header>

	<nav>
		<ul>
			<li><a href="index.jsp">Início</a></li>
			<li><a class="ativo" href="cadastro.jsp">Cadastrar</a></li>
			<li><a href="listar.jsp">Listar</a></li>
		</ul>
	</nav>

	<main>

		<div id="container">

			<h2>Cadastro</h2>

			<!-- ===== BOTÕES DE SELEÇÃO ===== -->
			<div class="tipo-cadastro">
				<button type="button" id="btnCadastroAluno" class="btn-tipo ativo">
					👤 Cadastrar Aluno</button>
				<button type="button" id="btnCadastroTurma" class="btn-tipo">
					🏫 Cadastrar Turma</button>
				<button type="button" id="btnCadastroProfessor" class="btn-tipo">
					🧑‍🏫 Cadastrar Professor</button>
			</div>

			<!-- ===== FORMULÁRIO DE CADASTRO DE ALUNO ===== -->
			<div id="formAluno" class="form-container">

				<!-- Indicador de Progresso -->
				<div class="progress-indicator">
					<div class="step active" id="step1">
						<span class="step-number">1</span> <span class="step-label">Dados
							Pessoais</span>
					</div>
					<div class="step-line"></div>
					<div class="step" id="step2">
						<span class="step-number">2</span> <span class="step-label">Matrícula</span>
					</div>
				</div>

				<form id="form-cadastro-aluno" method="post"
					action="SvCadastrar">

					<!-- ===== SEÇÃO 1: DADOS PESSOAIS ===== -->
					<div id="secao1" class="secao">
						<h3>Dados Pessoais</h3>

						<!-- Linha 1: CPF + Nome -->
						<div class="form-row">
							<div class="form-group">
								<label>CPF</label> <input id="cpf" name="cpf" type="text"
									placeholder="000.000.000-00">
								<p class="error-msg" id="ierroCpf"></p>
							</div>
							<div class="form-group">
								<label>Nome Completo</label> <input id="name" name="name"
									type="text" placeholder="Digite o nome do aluno">
								<p class="error-msg" id="ierroNome"></p>
							</div>
						</div>

						<!-- Linha 2: Email + Telefone -->
						<div class="form-row">
							<div class="form-group">
								<label>E-mail</label> <input id="email" name="email" type="text"
									placeholder="Digite o e-mail">
								<p class="error-msg" id="ierroEmail"></p>
							</div>
							<div class="form-group">
								<label>Telefone</label> <input id="telefone" name="telefone"
									type="text" placeholder="(21) 00000-0000">
								<p class="error-msg" id="ierroTelefone"></p>
							</div>
						</div>

						<!-- Linha 3: Data Nascimento + CEP -->
						<div class="form-row">
							<div class="form-group">
								<label>Data de Nascimento</label> <input id="nascimento"
									name="nascimento" type="date">
								<p class="error-msg" id="ierroNascimento"></p>
							</div>
							<div class="form-group">
								<label>CEP</label> <input id="cep" name="cep" type="text"
									placeholder="00000-000">
								<p class="error-msg" id="ierroCep"></p>
							</div>
						</div>

						<!-- Linha 4: Endereço (Full Width) -->
						<div class="form-row full-width">
							<div class="form-group">
								<label>Endereço</label> <input id="endereco" name="endereco"
									type="text" placeholder="Rua, número">
								<p class="error-msg" id="ierroEndereco"></p>
							</div>
						</div>

						<!-- Linha 5: Cidade + Estado -->
						<div class="form-row">
							<div class="form-group">
								<label>Cidade</label> <input id="cidade" name="cidade"
									type="text" placeholder="Digite a cidade">
								<p class="error-msg" id="ierroCidade"></p>
							</div>
							<div class="form-group">
								<label>Estado</label> <input id="estado" name="estado"
									type="text" placeholder="UF">
								<p class="error-msg" id="ierroEstado"></p>
							</div>
						</div>

						<!-- Linha 6: Senha (Full Width) -->
						<div class="form-row full-width">
							<div class="form-group">
								<label>Senha</label> <input id="senha" name="senha"
									type="password" placeholder="Digite uma senha">
								<p class="error-msg" id="ierroSenha"></p>
							</div>
						</div>

						<button type="button" id="btnContinuar"
							class="btn-continuar btn-desativado">Continuar
							→</button>
					</div>

					<!-- ===== SEÇÃO 2: DADOS DA MATRÍCULA ===== -->
					<div id="secao2" class="secao" style="display: none;">
						<h3>Dados da Matrícula</h3>

						<!-- Linha 1 -->
						<div class="form-row">
							<div class="form-group">
								<label>Matrícula</label> <input id="matricula" name="matricula"
									type="text" placeholder="Ex: 20250001">
								<p class="error-msg" id="ierroMatricula"></p>
							</div>

							<div class="form-group">
								<label>Data da Matrícula</label> <input id="dataMatricula"
									name="dataMatricula" type="date">
								<p class="error-msg" id="ierroDataMatricula"></p>
							</div>
						</div>

						<!-- Linha 2 -->
						<div class="form-row">
							<div class="form-group">
								<label>Ano Escolar</label> <select id="anoEscolar"
									name="anoEscolar">
									<option value="">Selecione</option>
									<option>1º Ano</option>
									<option>2º Ano</option>
									<option>3º Ano</option>
									<option>4º Ano</option>
									<option>5º Ano</option>
									<option>6º Ano</option>
									<option>7º Ano</option>
									<option>8º Ano</option>
									<option>9º Ano</option>
								</select>
								<p class="error-msg" id="ierroAnoEscolar"></p>
							</div>

							<div class="form-group">
								<label>Turma</label> <select id="turma" name="turma">
									<option value="">Carregando turmas...</option>
								</select>
								<p class="error-msg" id="ierroTurma"></p>
							</div>
						</div>

						<!-- Linha 3 -->
						<div class="form-row">
							<div class="form-group">
								<label>Turno</label> <select id="turno" name="turno">
									<option value="">Selecione</option>
									<option>Manhã</option>
									<option>Tarde</option>
									<option>Integral</option>
								</select>
								<p class="error-msg" id="ierroTurno"></p>
							</div>

							<div class="form-group">
								<label>Nome do Responsável</label> <input id="responsavel"
									name="responsavel" type="text"
									placeholder="Nome do responsável">
								<p class="error-msg" id="ierroResponsavel"></p>
							</div>
						</div>

						<div class="form-actions">
							<button type="button" id="btnVoltar" class="btn-voltar">
								← Voltar</button>

							<button type="submit" id="btnCadastrar"
								class="btn-cadastrar btn-desativado" >📝
								Cadastrar Aluno</button>
						</div>
					</div>
				</form>
			</div>

			<!-- ===== FORMULÁRIO DE CADASTRO DE TURMA ===== -->
			<div id="formTurma" class="form-container" style="display: none;">

				<form id="form-cadastro-turma" method="post"
					action="SvCadastrarTurma">

					<h3>Dados da Turma</h3>

					<!-- Linha 1: Nome da Turma -->
					<div class="form-row">
						<div class="form-group">
							<label>Nome da Turma</label> <input id="nomeTurma"
								name="nomeTurma" type="text" placeholder="Ex: Turma A - Manhã">
							<p class="error-msg" id="ierroNomeTurma"></p>
						</div>
					</div>

					<!-- Linha 2: Ano + Turno -->
					<div class="form-row">
						<div class="form-group">
							<label>Ano</label> <select id="anoTurma" name="anoTurma">
								<option value="">Selecione</option>
								<option>1º Ano</option>
								<option>2º Ano</option>
								<option>3º Ano</option>
								<option>4º Ano</option>
								<option>5º Ano</option>
								<option>6º Ano</option>
								<option>7º Ano</option>
								<option>8º Ano</option>
								<option>9º Ano</option>
							</select>
							<p class="error-msg" id="ierroAnoTurma"></p>
						</div>

						<div class="form-group">
							<label>Turno</label> <select id="turnoTurma" name="turnoTurma">
								<option value="">Selecione</option>
								<option>Manhã</option>
								<option>Tarde</option>
								<option>Integral</option>
							</select>
							<p class="error-msg" id="ierroTurnoTurma"></p>
						</div>
					</div>

					<!-- Linha 3: Horário + Sala -->
					<div class="form-row">
						<div class="form-group">
							<label>Horário</label> <input id="horarioTurma"
								name="horarioTurma" type="text" placeholder="Ex: 07:00 - 11:00">
							<p class="error-msg" id="ierroHorarioTurma"></p>
						</div>

						<div class="form-group">
							<label>Sala</label> <input id="salaTurma" name="salaTurma"
								type="text" placeholder="Ex: Sala 101">
							<p class="error-msg" id="ierroSalaTurma"></p>
						</div>
					</div>

					<!-- Linha 4: Professor -->
					<div class="form-row">
						<div class="form-group">
							<label>Professor (Opcional)</label> <select id="professorTurma"
								name="professorTurma">
								<option value="">Selecione um professor</option>
								<!-- Opções carregadas via AJAX -->
							</select>
							<p class="error-msg" id="ierroProfessorTurma"></p>
						</div>
					</div>

					<div class="form-actions">
						<button type="submit" id="btnCadastrarTurma"
							class="btn-cadastrar btn-desativado" disabled>🏫
							Cadastrar Turma</button>
					</div>
				</form>
			</div>

			<!-- ===== FORMULÁRIO DE CADASTRO DE PROFESSOR ===== -->
			<div id="formProfessor" class="form-container" style="display: none;">

				<form id="form-cadastro-professor" method="post"
					action="SvCadastrarProfessor">

					<h3>Dados do Professor</h3>

					<!-- Linha 1: CPF + Nome -->
					<div class="form-row">
						<div class="form-group">
							<label>CPF</label> <input id="cpfProfessor" name="cpfProfessor"
								type="text" placeholder="000.000.000-00">
							<p class="error-msg" id="ierroCpfProfessor"></p>
						</div>
						<div class="form-group">
							<label>Nome Completo</label> <input id="nomeProfessor"
								name="nomeProfessor" type="text"
								placeholder="Digite o nome do professor">
							<p class="error-msg" id="ierroNomeProfessor"></p>
						</div>
					</div>

					<!-- Linha 2: Email + Telefone -->
					<div class="form-row">
						<div class="form-group">
							<label>E-mail</label> <input id="emailProfessor"
								name="emailProfessor" type="text" placeholder="Digite o e-mail">
							<p class="error-msg" id="ierroEmailProfessor"></p>
						</div>
						<div class="form-group">
							<label>Telefone</label> <input id="telefoneProfessor"
								name="telefoneProfessor" type="text"
								placeholder="(21) 00000-0000">
							<p class="error-msg" id="ierroTelefoneProfessor"></p>
						</div>
					</div>

					<!-- Linha 3: Data Nascimento + CEP -->
					<div class="form-row">
						<div class="form-group">
							<label>Data de Nascimento</label> <input id="nascimentoProfessor"
								name="nascimentoProfessor" type="date">
							<p class="error-msg" id="ierroNascimentoProfessor"></p>
						</div>
						<div class="form-group">
							<label>CEP</label> <input id="cepProfessor" name="cepProfessor"
								type="text" placeholder="00000-000">
							<p class="error-msg" id="ierroCepProfessor"></p>
						</div>
					</div>

					<!-- Linha 4: Endereço -->
					<div class="form-row full-width">
						<div class="form-group">
							<label>Endereço</label> <input id="enderecoProfessor"
								name="enderecoProfessor" type="text" placeholder="Rua, número">
							<p class="error-msg" id="ierroEnderecoProfessor"></p>
						</div>
					</div>

					<!-- Linha 5: Cidade + Estado -->
					<div class="form-row">
						<div class="form-group">
							<label>Cidade</label> <input id="cidadeProfessor"
								name="cidadeProfessor" type="text" placeholder="Digite a cidade">
							<p class="error-msg" id="ierroCidadeProfessor"></p>
						</div>
						<div class="form-group">
							<label>Estado</label> <input id="estadoProfessor"
								name="estadoProfessor" type="text" placeholder="UF">
							<p class="error-msg" id="ierroEstadoProfessor"></p>
						</div>
					</div>

					<!-- Linha 6: Senha -->
					<div class="form-row full-width">
						<div class="form-group">
							<label>Senha</label> <input id="senhaProfessor"
								name="senhaProfessor" type="password"
								placeholder="Digite uma senha">
							<p class="error-msg" id="ierroSenhaProfessor"></p>
						</div>
					</div>

					<!-- Linha 7: Especialidade + Formação -->
					<div class="form-row">
						<div class="form-group">
							<label>Especialidade</label> <input id="especialidadeProfessor"
								name="especialidadeProfessor" type="text"
								placeholder="Ex: Matemática, Português...">
							<p class="error-msg" id="ierroEspecialidadeProfessor"></p>
						</div>
						<div class="form-group">
							<label>Formação</label> <input id="formacaoProfessor"
								name="formacaoProfessor" type="text"
								placeholder="Ex: Licenciatura em Matemática">
							<p class="error-msg" id="ierroFormacaoProfessor"></p>
						</div>
					</div>

					<div class="form-actions">
						<button type="submit" id="btnCadastrarProfessor"
							class="btn-cadastrar btn-desativado" disabled>🧑‍🏫
							Cadastrar Professor</button>
					</div>
				</form>
			</div>

			<p id="msgErroGeral"></p>

		</div>

	</main>

	<footer> 2026 Sistema de Alunos — Desenvolvido por Matheus
		Camilo </footer>

	<!-- Scripts -->
	<script src="JS/formulario.js"></script>
	<script src="JS/cadastros-abas.js"></script>
	<script src="JS/cadastro-turmas.js"></script>
	<script src="JS/cadastro-professor.js"></script>

</body>
</html>