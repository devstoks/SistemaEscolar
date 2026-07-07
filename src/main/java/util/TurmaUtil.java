package util;

import org.hibernate.Session;
import org.hibernate.query.Query;

import model.Turma;

import java.util.List;

/**
 * Classe utilitária para operações com a entidade Turma
 */
public class TurmaUtil {

	/**
	 * Método para listar todas as turmas
	 */
	public static List<Turma> listarTodos() {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<Turma> query = session.createQuery("FROM Turma ORDER BY nome", Turma.class);
			return query.list();
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		} finally {
			if (session != null && session.isOpen()) {
				session.close();
			}
		}
	}

	/**
	 * Método para verificar se existe uma turma com determinado campo e valor
	 */
	public static boolean existe(String campo, String valor) {
		Session session = null;

		try {
			System.out.println("=== VERIFICANDO EXISTÊNCIA DE TURMA ===");
			System.out.println("Campo: " + campo);
			System.out.println("Valor: " + valor);

			session = HibernateUtil.getSession();
			if (session == null) {
				System.out.println("ERRO: Sessão nula");
				return false;
			}

			session.beginTransaction();

			String hql = "SELECT COUNT(*) FROM Turma WHERE " + campo + " = :valor";
			System.out.println("HQL: " + hql);

			Query<Long> query = session.createQuery(hql, Long.class);
			query.setParameter("valor", valor);

			Long quantidade = query.uniqueResult();

			session.getTransaction().commit();

			System.out.println("Quantidade encontrada: " + quantidade);
			System.out.println("Resultado: " + (quantidade != null && quantidade > 0 ? "EXISTE" : "NÃO EXISTE"));

			return quantidade != null && quantidade > 0;

		} catch (Exception e) {
			System.out.println("ERRO no método existe():");
			e.printStackTrace();
			if (session != null && session.getTransaction() != null && session.getTransaction().isActive()) {
				session.getTransaction().rollback();
			}
			return false;
		} finally {
			if (session != null && session.isOpen()) {
				session.close();
			}
		}
	}

	/**
	 * Método para buscar uma turma pelo ID
	 */
	public static Turma buscarPorId(Long id) {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			return session.get(Turma.class, id);
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		} finally {
			if (session != null && session.isOpen()) {
				session.close();
			}
		}
	}
}