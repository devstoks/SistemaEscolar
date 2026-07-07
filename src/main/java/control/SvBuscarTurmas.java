package control;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Turma;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.google.gson.Gson;

import util.TurmaUtil;

/**
 * Servlet implementation class SvBuscarTurmas
 */
@WebServlet("/SvBuscarTurmas")
public class SvBuscarTurmas extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public SvBuscarTurmas() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("application/json");
		response.setCharacterEncoding("UTF-8");

		// Usando o TurmaUtil
		List<Turma> turmas = TurmaUtil.listarTodos();

		Gson gson = new Gson();
		String json = gson.toJson(turmas);

		PrintWriter out = response.getWriter();
		out.print(json);
		out.flush();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}
}