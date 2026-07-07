package control;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import util.PessoaUtil;

import java.io.IOException;

@WebServlet("/SvBuscarEmail")
public class SvBuscarEmail extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public SvBuscarEmail() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String email = request.getParameter("email");
		
		// Busca em toda a hierarquia de Pessoa (Aluno, Professor, Funcionario)
		boolean existe = PessoaUtil.existe("email", email);
		
		response.getWriter().write(String.valueOf(existe));
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}
}