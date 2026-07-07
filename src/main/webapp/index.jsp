<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="pt-BR">

<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Sistema de Cadastro de Alunos</title>

<!-- Google Fonts -->
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="preconnect" href="https://fonts.gstatic.com">
<link
	href="https://fonts.googleapis.com/css2?family=Inter:opsz,wght@14..32,300;14..32,400;14..32,500;14..32,600;14..32,700&display=swap"
	rel="stylesheet">
<link rel="stylesheet" type="text/css" href="CSS/index.css">
</head>

<body>

	<header>
		<h1>🎓 Sistema de Alunos</h1>
		<p>Gerencie seus alunos com praticidade e eficiência</p>
	</header>

	<nav>
		<ul>
			<li><a class="ativo" href="index.jsp">Início</a></li>
			<li><a href="cadastro.jsp">Cadastrar</a></li>
			<li><a href="listar.jsp">Listar</a></li>
		</ul>
	</nav>

	<main>
		<div class="container">

			<h2>Bem-vindo</h2>
			<p class="subtitulo">Sistema completo para gestão de alunos</p>

			<div class="cards">
				<a class="card" href="cadastro.jsp"> <span class="icon">👤</span>
					<h3>Cadastrar</h3>
					<p>Adicione novos alunos</p>
				</a> <a class="card" href="listar.jsp"> <span class="icon">📋</span>
					<h3>Listar</h3>
					<p>Visualize todos os registros</p>
				</a> <a class="card" href="listar.jsp?buscar=1"> <span class="icon">🔍</span>
					<h3>Buscar</h3>
					<p>Encontre alunos rapidamente</p>
				</a>
			</div>

			<div class="stats">
				<div class="stat-item">
					<div class="numero" id="totalAlunos">0</div>
					<div class="label">Total de Alunos</div>
				</div>
				<div class="stat-item">
					<div class="numero" id="ativos">0</div>
					<div class="label">Ativos</div>
				</div>
				<div class="stat-item">
					<div class="numero" id="inativos">0</div>
					<div class="label">Inativos</div>
				</div>
			</div>
		</div>
	</main>

	<footer> 2026 Sistema de Alunos — Desenvolvido por Matheus
		Camilo </footer>


	<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
	<script type="text/javascript" src="JS/estatisticas.js"></script>
</body>
</html>