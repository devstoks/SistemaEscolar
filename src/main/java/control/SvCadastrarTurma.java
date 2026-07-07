package control;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Turma;
import model.Funcionario;

import java.io.IOException;

import org.hibernate.Session;

import util.HibernateUtil;

@WebServlet("/SvCadastrarTurma")
public class SvCadastrarTurma extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public SvCadastrarTurma() {
		super();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) 
			throws ServletException, IOException {
		
		request.setCharacterEncoding("UTF-8");
		response.setCharacterEncoding("UTF-8");
		
		// Pega os parâmetros
		String nome = request.getParameter("nome");
		String ano = request.getParameter("ano");
		String turno = request.getParameter("turno");
		String horario = request.getParameter("horario");
		String sala = request.getParameter("sala");
		String professorId = request.getParameter("professorId");  // <--- PEGA O ID DO PROFESSOR
		
		System.out.println("=== RECEBENDO CADASTRO DE TURMA ===");
		System.out.println("Nome: " + nome);
		System.out.println("Ano: " + ano);
		System.out.println("Turno: " + turno);
		System.out.println("Horario: " + horario);
		System.out.println("Sala: " + sala);
		System.out.println("Professor ID: " + professorId);
		
		// Valida campos obrigatórios
		if (nome == null || nome.trim().isEmpty()) {
			response.getWriter().write("Nome da turma é obrigatório");
			return;
		}
		
		if (ano == null || ano.trim().isEmpty()) {
			response.getWriter().write("Ano é obrigatório");
			return;
		}
		
		if (turno == null || turno.trim().isEmpty()) {
			response.getWriter().write("Turno é obrigatório");
			return;
		}
		
		if (horario == null || horario.trim().isEmpty()) {
			response.getWriter().write("Horário é obrigatório");
			return;
		}
		
		if (sala == null || sala.trim().isEmpty()) {
			response.getWriter().write("Sala é obrigatória");
			return;
		}
		
		Session session = null;
		
		try {
			session = HibernateUtil.getSession();
			session.beginTransaction();
			
			// Cria a turma
			Turma turma = new Turma(nome, horario, sala, turno, ano);
			
			// Se tem professorId, busca o professor e associa
			if (professorId != null && !professorId.trim().isEmpty()) {
				try {
					Long id = Long.parseLong(professorId);
					Funcionario professor = session.get(Funcionario.class, id);
					
					if (professor != null) {
						turma.setProfessor(professor);
						System.out.println("Professor associado: ID=" + professor.getId() + 
						                   ", Nome=" + professor.getNome());
					} else {
						System.out.println("Professor com ID " + id + " não encontrado");
					}
				} catch (NumberFormatException e) {
					System.out.println("ID do professor inválido: " + professorId);
				}
			}
			
			// Salva a turma
			session.persist(turma);
			session.getTransaction().commit();
			
			System.out.println("Turma salva com sucesso! ID: " + turma.getId());
			
			response.getWriter().write("Turma cadastrada com sucesso!");
			
		} catch (Exception e) {
			e.printStackTrace();
			if (session != null && session.getTransaction() != null && session.getTransaction().isActive()) {
				session.getTransaction().rollback();
			}
			response.getWriter().write("Erro ao cadastrar turma: " + e.getMessage());
		} finally {
			if (session != null && session.isOpen()) {
				session.close();
			}
		}
	}
}