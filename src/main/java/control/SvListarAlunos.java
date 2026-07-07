package control;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Aluno;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.google.gson.Gson;

import org.hibernate.Session;
import org.hibernate.query.Query;

import util.HibernateUtil;

/**
 * Servlet implementation class SvListarAlunos
 * Retorna a lista de todos os alunos em formato JSON
 */
@WebServlet("/SvListarAlunos")
public class SvListarAlunos extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public SvListarAlunos() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("application/json");
		response.setCharacterEncoding("UTF-8");

		PrintWriter out = response.getWriter();

		try (Session session = HibernateUtil.getSession()) {

			// Busca todos os alunos com a turma carregada (evita LazyInitialization)
			String hql = "SELECT a FROM Aluno a LEFT JOIN FETCH a.turma ORDER BY a.nome";
			Query<Aluno> query = session.createQuery(hql, Aluno.class);
			List<Aluno> alunos = query.list();

			// Converte para JSON usando Gson
			Gson gson = new Gson();
			String json = gson.toJson(alunos);

			out.print(json);
			out.flush();

		} catch (Exception e) {
			e.printStackTrace();
			response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
			out.print("{\"error\": \"Erro ao buscar alunos: " + e.getMessage() + "\"}");
			out.flush();
		} finally {
			out.close();
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}
}