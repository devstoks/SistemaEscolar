<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="pt-BR">

<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Listar Alunos</title>

<!-- Google Fonts -->
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="preconnect" href="https://fonts.gstatic.com">
<link
	href="https://fonts.googleapis.com/css2?family=Inter:opsz,wght@14..32,300;14..32,400;14..32,500;14..32,600;14..32,700&display=swap"
	rel="stylesheet">

<link rel="stylesheet" href="CSS/listar.css">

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
			<li><a href="cadastro.jsp">Cadastrar</a></li>
			<li><a class="ativo" href="listar.jsp">Listar</a></li>
		</ul>
	</nav>

	<main>

		<div class="container">

			<div class="acoes-topo">
				<!-- Grupo de botões à esquerda -->
				<div class="grupo-botoes">
					<button id="btnAtualizar">Atualizar</button>
					<button id="btnTodos" class="filtro-ativo">Todos</button>
					<button id="btnDesativados">Desativados</button>

					<!-- Botões de filtro por turma -->
					<div class="filtro-turmas">
						<select id="filtroTurma">
							<option value="">Todas as Turmas</option>
						</select>
					</div>
				</div>

				<!-- Barra de pesquisa à direita -->
				<div id="abrirPesquisa">
					<span>🔍</span>
					<p>Filtrar...</p>
				</div>
			</div>

			<div id="listaAlunos">
				<!-- Cards serão gerados pelo JavaScript -->
				<p style="text-align: center; color: #94a3b8; padding: 40px;">Carregando
					alunos...</p>
			</div>
		</div>
	</main>

	<!-- MODAL -->
	<div id="modalAluno">
		<div class="modal-content">
			<button id="fecharModal">✕</button>
			<h2>Informações do Aluno</h2>
			<div class="info">
				<strong>Nome</strong>
				<p id="modalNome"></p>
			</div>
			<div class="info">
				<strong>CPF</strong>
				<p id="modalCpf"></p>
			</div>
			<div class="info">
				<strong>Email</strong>
				<p id="modalEmail"></p>
			</div>
			<div class="info">
				<strong>Telefone</strong>
				<p id="modalTelefone"></p>
			</div>
			<div class="info">
				<strong>Data de Nascimento</strong>
				<p id="modalNascimento"></p>
			</div>
			<div class="info">
				<strong>CEP</strong>
				<p id="modalCep"></p>
			</div>
			<div class="info">
				<strong>Endereço</strong>
				<p id="modalEndereco"></p>
			</div>
			<div class="info">
				<strong>Cidade</strong>
				<p id="modalCidade"></p>
			</div>
			<div class="info">
				<strong>Estado</strong>
				<p id="modalEstado"></p>
			</div>
			<div class="info">
				<strong>Turma</strong>
				<p id="modalTurma"></p>
			</div>
			<div class="acoes">
				<button id="btnEditar">Editar</button>
				<button id="btnExcluir">Excluir</button>
			</div>
		</div>
	</div>

	<!-- Overlay Pesquisa -->
	<div id="pesquisaOverlay">
		<div class="pesquisa-box">
			<input type="text" placeholder="Pesquisar aluno..."
				id="inputPesquisa">
			<div class="resultadoPesquisa" id="resultadoPesquisa">
				<!-- Resultados da pesquisa aparecerão aqui -->
			</div>
		</div>
	</div>

	<script src="JS/listar.js"></script>
	<script type="text/javascript" src="JS/listar2.js"></script>
</body>

<footer> 2026 Sistema de Alunos — Desenvolvido por Matheus
	Camilo </footer>

</html>