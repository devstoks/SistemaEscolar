package model;

import javax.persistence.Entity;
import javax.persistence.Column;
import javax.persistence.ManyToOne;
import javax.persistence.Transient;

import org.hibernate.Session;

import util.HibernateUtil;
import util.PessoaUtil;

@Entity
public class Aluno extends Pessoa {

	@ManyToOne
	private Turma turma;

	@Column
	private String matricula;

	@Column
	private String dataMatricula;

	@Column
	private String anoEscolar;

	@Column
	private String turno;

	@Column
	private String responsavel;

	// =================== CONSTRUTORES ================== //

	public Aluno() {
		super();
		this.status = 1; // Ativo por padrão
	}

	public Aluno(String nome, String cpf, String email, String telefone) {
		super(nome, cpf, email, telefone);
		this.status = 1;
	}

	// =================== GETTERS E SETTERS ================== //

	public Turma getTurma() {
		return turma;
	}

	public void setTurma(Turma turma) {
		this.turma = turma;
	}

	public String getMatricula() {
		return matricula;
	}

	public void setMatricula(String matricula) {
		this.matricula = matricula;
	}

	public String getDataMatricula() {
		return dataMatricula;
	}

	public void setDataMatricula(String dataMatricula) {
		this.dataMatricula = dataMatricula;
	}

	public String getAnoEscolar() {
		return anoEscolar;
	}

	public void setAnoEscolar(String anoEscolar) {
		this.anoEscolar = anoEscolar;
	}

	public String getTurno() {
		return turno;
	}

	public void setTurno(String turno) {
		this.turno = turno;
	}

	public String getResponsavel() {
		return responsavel;
	}

	public void setResponsavel(String responsavel) {
		this.responsavel = responsavel;
	}

	// =================== METODO EXISTE ================== //

	/**
	 * Método para verificar se existe um Aluno com determinado campo e valor
	 */
	public boolean existe(String campo, String valor) {
		return PessoaUtil.existe(campo, valor, "Aluno");
	}

	// =================== METODO REGISTRAR ================== //

	/**
	 * Metodo responsavel por registrar os alunos no banco
	 */
	public boolean registrar() {
		Session session = null;

		try {
			System.out.println("=== INICIANDO REGISTRO NO BANCO ===");

			// VALIDAÇÕES
			if (nome == null || nome.length() < 2) {
				msg = "Nome inválido";
				System.out.println("ERRO: " + msg);
				return false;
			}

			// VALIDA CPF
			if (cpf == null || cpf.trim().isEmpty()) {
				msg = "CPF é obrigatório";
				System.out.println("ERRO: " + msg);
				return false;
			}

			// Remove caracteres não numéricos para verificação
			String cpfLimpo = cpf.replaceAll("\\D", "");
			if (cpfLimpo.length() != 11) {
				msg = "CPF inválido - deve conter 11 dígitos";
				System.out.println("ERRO: " + msg);
				return false;
			}

			// Verifica formato com máscara
			if (cpf.length() != 14 || cpf.charAt(3) != '.' || cpf.charAt(7) != '.' || cpf.charAt(11) != '-') {
				msg = "CPF inválido - formato: 000.000.000-00";
				System.out.println("ERRO: " + msg);
				return false;
			}

			if (email == null || !email.contains("@") || !email.contains(".") || email.length() < 5) {
				msg = "Email inválido";
				System.out.println("ERRO: " + msg);
				return false;
			}

			// Valida telefone usando a classe utilitária
			if (!util.ValidacaoUtil.validarTelefone(telefone)) {
				msg = "Telefone inválido";
				System.out.println("ERRO: " + msg + " - Telefone recebido: " + telefone);
				return false;
			}

			if (senha == null || senha.length() < 8) {
				msg = "Senha inválida - mínimo 8 caracteres";
				System.out.println("ERRO: " + msg);
				return false;
			}

			// endereco
			if (endereco == null || endereco.trim().length() < 3) {
				msg = "Endereço inválido - mínimo 3 caracteres";
				System.out.println("ERRO: " + msg);
				return false;
			}

			// Verifica se tem pelo menos uma letra
			boolean temLetra = false;
			for (char c : endereco.toCharArray()) {
				if (Character.isLetter(c)) {
					temLetra = true;
					break;
				}
			}
			if (!temLetra) {
				msg = "Endereço inválido - deve conter pelo menos uma letra";
				System.out.println("ERRO: " + msg);
				return false;
			}

			if (cidade == null || cidade.length() < 3) {
				msg = "Cidade inválida";
				System.out.println("ERRO: " + msg);
				return false;
			}

			if (estado == null || estado.length() != 2) {
				msg = "Estado inválido - deve ter 2 caracteres (UF)";
				System.out.println("ERRO: " + msg + " - Estado recebido: " + estado);
				return false;
			}

			if (cep == null || cep.length() != 9 || !cep.contains("-")) {
				msg = "CEP inválido";
				System.out.println("ERRO: " + msg);
				return false;
			}

			if (dataNascimento == null || dataNascimento.length() != 10) {
				msg = "Data de Nascimento inválida";
				System.out.println("ERRO: " + msg);
				return false;
			}

			// define status como ativo = 1
			status = 1;

			// SALVAR NO BANCO
			session = HibernateUtil.getSession();
			if (session == null) {
				msg = "Erro ao conectar com o banco de dados";
				System.out.println("ERRO: " + msg);
				return false;
			}

			session.beginTransaction();
			session.persist(this);
			session.getTransaction().commit();

			msg = "Salvo com sucesso!";
			System.out.println("SUCESSO: " + msg);
			return true;

		} catch (Exception e) {
			e.printStackTrace();
			if (session != null && session.getTransaction() != null && session.getTransaction().isActive()) {
				session.getTransaction().rollback();
			}
			msg = "Erro ao salvar: " + e.getMessage();
			System.out.println("ERRO: " + msg);
			return false;
		} finally {
			if (session != null && session.isOpen()) {
				session.close();
			}
		}
	}

	// =================== MÉTODOS DE CONTAGEM ================== //

	public Long contarTodos() {
		Session session = HibernateUtil.getSession();
		try {
			String hql = "SELECT COUNT(*) FROM Aluno";
			return session.createQuery(hql, Long.class).uniqueResult();
		} finally {
			session.close();
		}
	}

	public Long contarAtivos() {
		Session session = HibernateUtil.getSession();
		try {
			String hql = "SELECT COUNT(*) FROM Aluno WHERE status = 1";
			return session.createQuery(hql, Long.class).uniqueResult();
		} finally {
			session.close();
		}
	}

	public Long contarInativos() {
		Session session = HibernateUtil.getSession();
		try {
			String hql = "SELECT COUNT(*) FROM Aluno WHERE status = 0";
			return session.createQuery(hql, Long.class).uniqueResult();
		} finally {
			session.close();
		}
	}

	// =================== METODO TO STRING ================== //

	@Override
	public String toString() {
		return "Aluno{" + "id=" + id + ", nome='" + nome + '\'' + ", cpf='" + cpf + '\'' + ", email='" + email + '\''
				+ ", matricula='" + matricula + '\'' + ", turma=" + (turma != null ? turma.getNome() : "null")
				+ ", status=" + (status == 1 ? "Ativo" : "Inativo") + '}';
	}
}