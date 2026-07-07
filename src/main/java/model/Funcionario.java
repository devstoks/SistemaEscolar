package model;

import javax.persistence.Entity;
import javax.persistence.Column;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import util.HibernateUtil;

@Entity
public class Funcionario extends Pessoa {

	@Column
	private String cargo;

	public Funcionario() {
	}

	public Funcionario(String cargo) {
		this.cargo = cargo;
	}

	public String getCargo() {
		return cargo;
	}

	public void setCargo(String cargo) {
		this.cargo = cargo;
	}

	/**
	 * Método para listar todos os funcionários com cargo de Professor
	 */
	public List<Funcionario> listarProfessores() {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<Funcionario> query = session.createQuery("FROM Funcionario WHERE cargo = 'Professor' ORDER BY nome",
					Funcionario.class);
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
	 * Método para listar todos os funcionários
	 */
	public List<Funcionario> listarTodos() {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<Funcionario> query = session.createQuery("FROM Funcionario ORDER BY nome", Funcionario.class);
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
}