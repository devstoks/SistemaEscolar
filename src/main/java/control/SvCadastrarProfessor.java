package control;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Professor;

import java.io.IOException;

@WebServlet("/SvCadastrarProfessor")
public class SvCadastrarProfessor extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public SvCadastrarProfessor() {
		super();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");
		response.setCharacterEncoding("UTF-8");

		try {
			// Pega os parâmetros do formulário
			String nome = request.getParameter("nome");
			String cpf = request.getParameter("cpf");
			String email = request.getParameter("email");
			String telefone = request.getParameter("telefone");
			String dataNascimento = request.getParameter("dataNascimento");
			String cep = request.getParameter("cep");
			String endereco = request.getParameter("endereco");
			String cidade = request.getParameter("cidade");
			String estado = request.getParameter("estado");
			String senha = request.getParameter("senha");
			String especialidade = request.getParameter("especialidade");
			String formacao = request.getParameter("formacao");

			// Log para debug
			System.out.println("=== RECEBENDO CADASTRO DE PROFESSOR ===");
			System.out.println("Nome: " + nome);
			System.out.println("CPF: " + cpf);
			System.out.println("Email: " + email);
			System.out.println("Especialidade: " + especialidade);

			// Cria o objeto Professor
			Professor professor = new Professor();
			professor.setNome(nome);
			professor.setCpf(cpf);
			professor.setEmail(email);
			professor.setTelefone(telefone);
			professor.setDataNascimento(dataNascimento);
			professor.setCep(cep);
			professor.setEndereco(endereco);
			professor.setCidade(cidade);
			professor.setEstado(estado);
			professor.setSenha(senha);
			professor.setEspecialidade(especialidade);
			professor.setFormacao(formacao);
			professor.setCargo("Professor");
			professor.setStatus(1);

			// Tenta salvar
			if (professor.salvar()) {
				response.getWriter().write("✅ Professor cadastrado com sucesso!");
			} else {
				response.getWriter().write("❌ " + professor.getMsg());
			}

		} catch (Exception e) {
			e.printStackTrace();
			response.getWriter().write("❌ Erro ao cadastrar professor: " + e.getMessage());
		}
	}
}