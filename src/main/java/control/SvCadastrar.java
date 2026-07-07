package control;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Aluno;
import model.Turma;
import util.ValidacaoUtil;
import util.HibernateUtil;

import java.io.IOException;

import org.hibernate.Session;

@WebServlet("/SvCadastrar")
public class SvCadastrar extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public SvCadastrar() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/plain;charset=UTF-8");
		response.setCharacterEncoding("UTF-8");

		System.out.println("=== INICIANDO CADASTRO ===");

		// 1. RECEBER PARÂMETROS
		String cpf = request.getParameter("cpf");
		String nome = request.getParameter("name");
		String email = request.getParameter("email");
		String telefone = request.getParameter("telefone");
		String senha = request.getParameter("senha");
		String endereco = request.getParameter("endereco");
		String cidade = request.getParameter("cidade");
		String estado = request.getParameter("estado");
		String cep = request.getParameter("cep");
		String nascimento = request.getParameter("nascimento");

		// CAMPOS ESCOLARES
		String matricula = request.getParameter("matricula");
		String dataMatricula = request.getParameter("dataMatricula");
		String anoEscolar = request.getParameter("anoEscolar");
		String turmaId = request.getParameter("turma");
		String turno = request.getParameter("turno");
		String responsavel = request.getParameter("responsavel");

		System.out.println("CPF: " + cpf);
		System.out.println("Nome: " + nome);
		System.out.println("Email: " + email);
		System.out.println("Telefone: " + telefone);
		System.out.println("Matrícula: " + matricula);
		System.out.println("Turma ID: " + turmaId);

		// 2. VALIDAR PARÂMETROS NÃO NULOS
		if (cpf == null || nome == null || email == null || telefone == null || senha == null || endereco == null
				|| cidade == null || estado == null || cep == null || nascimento == null || matricula == null
				|| dataMatricula == null || anoEscolar == null || turno == null || responsavel == null) {
			response.getWriter().print("Dados incompletos");
			return;
		}

		// 3. VALIDAR CPF
		if (!ValidacaoUtil.validarCpf(cpf)) {
			response.getWriter().print("CPF inválido");
			return;
		}

		// 4. VALIDAR NOME
		if (nome.length() < 2) {
			response.getWriter().print("Nome inválido");
			return;
		}

		// 5. VALIDAR EMAIL
		if (!ValidacaoUtil.validarEmail(email)) {
			response.getWriter().print("Email inválido");
			return;
		}

		// 6. VALIDAR TELEFONE
		if (!ValidacaoUtil.validarTelefone(telefone)) {
			response.getWriter().print("Telefone inválido");
			return;
		}

		// 7. VALIDAR SENHA
		if (!ValidacaoUtil.validarSenha(senha)) {
			response.getWriter().print("Senha inválida");
			return;
		}

		// 8. VALIDAR ENDEREÇO
		if (endereco.length() < 8) {
			response.getWriter().print("Endereço inválido");
			return;
		}

		// 9. VALIDAR CIDADE
		if (cidade.length() < 3) {
			response.getWriter().print("Cidade inválida");
			return;
		}

		// 10. VALIDAR ESTADO
		if (estado.length() != 2) {
			response.getWriter().print("Estado inválido");
			return;
		}

		// 11. VALIDAR CEP
		if (cep.length() != 9 || cep.charAt(5) != '-') {
			response.getWriter().print("CEP inválido");
			return;
		}

		// 12. VALIDAR NASCIMENTO
		if (nascimento.length() != 10) {
			response.getWriter().print("Data de nascimento inválida");
			return;
		}

		// 13. VALIDAR MATRÍCULA
		if (matricula.length() < 8 || matricula.length() > 10) {
			response.getWriter().print("Matrícula deve ter entre 8 e 10 dígitos");
			return;
		}

		// 14. VALIDAR RESPONSÁVEL
		if (responsavel.length() < 3) {
			response.getWriter().print("Nome do responsável deve ter pelo menos 3 caracteres");
			return;
		}

		// 15. VERIFICAR DUPLICIDADE
		Aluno verificador = new Aluno();

		if (verificador.existe("cpf", cpf)) {
			response.getWriter().print("CPF já cadastrado!");
			return;
		}

		if (verificador.existe("email", email)) {
			response.getWriter().print("Email já cadastrado!");
			return;
		}

		if (verificador.existe("telefone", telefone)) {
			response.getWriter().print("Telefone já cadastrado!");
			return;
		}

		// 16. BUSCAR TURMA PELO ID
		Turma turma = null;
		Session session = null;

		try {
			if (turmaId != null && !turmaId.trim().isEmpty()) {
				Long id = Long.parseLong(turmaId);
				session = HibernateUtil.getSession();
				turma = session.get(Turma.class, id);
				System.out.println("Turma encontrada: " + (turma != null ? turma.getNome() : "null"));
			}
		} catch (NumberFormatException e) {
			System.out.println("ID da turma inválido: " + turmaId);
		} finally {
			if (session != null && session.isOpen()) {
				session.close();
			}
		}

		// 17. CRIAR E SALVAR O ALUNO
		Aluno aluno = new Aluno();
		aluno.setCpf(cpf);
		aluno.setNome(nome);
		aluno.setEmail(email);
		aluno.setTelefone(telefone);
		aluno.setSenha(senha);
		aluno.setEndereco(endereco);
		aluno.setCidade(cidade);
		aluno.setEstado(estado);
		aluno.setCep(cep);
		aluno.setDataNascimento(nascimento);

		// SETAR CAMPOS ESCOLARES
		aluno.setMatricula(matricula);
		aluno.setDataMatricula(dataMatricula);
		aluno.setAnoEscolar(anoEscolar);
		aluno.setTurno(turno);
		aluno.setResponsavel(responsavel);

		// ASSOCIAR A TURMA
		if (turma != null) {
			aluno.setTurma(turma);
			System.out.println("Turma associada: " + turma.getNome());
		}

		System.out.println("=== DADOS DO ALUNO ===");
		System.out.println("CPF: " + aluno.getCpf());
		System.out.println("Nome: " + aluno.getNome());
		System.out.println("Matrícula: " + aluno.getMatricula());
		System.out.println("Turma: " + (turma != null ? turma.getNome() : "Nenhuma"));

		if (aluno.registrar()) {
			System.out.println("CADASTRO REALIZADO COM SUCESSO!");
			System.out.println("Mensagem: " + aluno.getMsg());
			response.getWriter().print("Cliente cadastrado com sucesso!");
		} else {
			System.out.println("ERRO NO CADASTRO: " + aluno.getMsg());
			response.getWriter().print(aluno.getMsg());
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}
}