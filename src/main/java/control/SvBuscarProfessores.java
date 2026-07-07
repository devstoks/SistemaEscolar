package control;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Funcionario;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.google.gson.Gson;

@WebServlet("/SvBuscarProfessores")
public class SvBuscarProfessores extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public SvBuscarProfessores() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response) 
			throws ServletException, IOException {
		
		response.setContentType("application/json");
		response.setCharacterEncoding("UTF-8");
		
		Funcionario f = new Funcionario();
		List<Funcionario> professores = f.listarProfessores();
		
		// LOG para ver o que está sendo retornado
		System.out.println("=== BUSCANDO PROFESSORES ===");
		System.out.println("Quantidade: " + (professores != null ? professores.size() : 0));
		
		if (professores != null) {
			for (Funcionario prof : professores) {
				System.out.println("ID: " + prof.getId() + " - Nome: " + prof.getNome());
			}
		}
		
		Gson gson = new Gson();
		String json = gson.toJson(professores);
		
		// Log do JSON
		System.out.println("JSON: " + json);
		
		PrintWriter out = response.getWriter();
		out.print(json);
		out.flush();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) 
			throws ServletException, IOException {
		doGet(request, response);
	}
}