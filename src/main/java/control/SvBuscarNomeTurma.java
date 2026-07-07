package control;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import util.TurmaUtil;

import java.io.IOException;

/**
 * Servlet implementation class SvBuscarNomeTurma
 * Verifica se já existe uma turma com o nome informado
 */
@WebServlet("/SvBuscarNomeTurma")
public class SvBuscarNomeTurma extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public SvBuscarNomeTurma() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String nome = request.getParameter("nome");
		
		System.out.println("=== BUSCANDO NOME DA TURMA ===");
		System.out.println("Nome: " + nome);

		// Usando o TurmaUtil para verificar se o nome já existe
		boolean existe = TurmaUtil.existe("nome", nome);
		
		System.out.println("Resultado: " + existe);
		
		response.getWriter().write(String.valueOf(existe));
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}
}