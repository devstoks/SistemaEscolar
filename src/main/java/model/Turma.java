package model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.Transient;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import util.HibernateUtil;

@Entity
public class Turma {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(length = 50)
    private String horario;

    @Column(length = 20)
    private String sala;

    @Column(length = 20)
    private String turno;

    @Column(length = 20)
    private String ano;

    @ManyToOne
    private Funcionario professor;

    @ManyToMany
    private transient List<Aluno> alunos;

    @Transient
    private String msg;

    // Construtores
    public Turma() {
        super();
    }

    public Turma(Long id, String nome, String horario, String sala, String turno, String ano) {
        super();
        this.id = id;
        this.nome = nome;
        this.horario = horario;
        this.sala = sala;
        this.turno = turno;
        this.ano = ano;
    }

    public Turma(String nome, String horario, String sala, String turno, String ano) {
        super();
        this.nome = nome;
        this.horario = horario;
        this.sala = sala;
        this.turno = turno;
        this.ano = ano;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public String getSala() {
        return sala;
    }

    public void setSala(String sala) {
        this.sala = sala;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    public String getAno() {
        return ano;
    }

    public void setAno(String ano) {
        this.ano = ano;
    }

    public Funcionario getProfessor() {
        return professor;
    }

    public void setProfessor(Funcionario professor) {
        this.professor = professor;
    }

    public List<Aluno> getAlunos() {
        return alunos;
    }

    public void setAlunos(List<Aluno> alunos) {
        this.alunos = alunos;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    // Métodos auxiliares
    public void addAluno(Aluno aluno) {
        this.alunos.add(aluno);
    }

    public void removeAluno(Aluno aluno) {
        this.alunos.remove(aluno);
    }

    // =================== Métodos ================== //

    /**
     * Método para listar todas as turmas
     */
    public List<Turma> listarTodos() {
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
     * Método para salvar uma turma no banco
     */
    public boolean salvar() {
        Session session = null;

        try {
            System.out.println("=== SALVANDO TURMA ===");

            // Validações
            if (nome == null || nome.trim().length() < 3) {
                msg = "Nome da turma inválido - mínimo 3 caracteres";
                System.out.println("ERRO: " + msg);
                return false;
            }

            if (horario == null || horario.trim().isEmpty()) {
                msg = "Horário é obrigatório";
                System.out.println("ERRO: " + msg);
                return false;
            }

            if (sala == null || sala.trim().isEmpty()) {
                msg = "Sala é obrigatória";
                System.out.println("ERRO: " + msg);
                return false;
            }

            if (turno == null || turno.trim().isEmpty()) {
                msg = "Turno é obrigatório";
                System.out.println("ERRO: " + msg);
                return false;
            }

            if (ano == null || ano.trim().isEmpty()) {
                msg = "Ano é obrigatório";
                System.out.println("ERRO: " + msg);
                return false;
            }

            // Verifica se já existe uma turma com o mesmo nome
            if (existe("nome", nome)) {
                msg = "Já existe uma turma com este nome";
                System.out.println("ERRO: " + msg);
                return false;
            }

            // Salvar no banco
            session = HibernateUtil.getSession();
            if (session == null) {
                msg = "Erro ao conectar com o banco de dados";
                System.out.println("ERRO: " + msg);
                return false;
            }

            session.beginTransaction();
            session.persist(this);
            session.getTransaction().commit();

            msg = "Turma salva com sucesso!";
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

    /**
     * Método para verificar se já existe um registro com determinado campo e valor
     */
    public boolean existe(String campo, String valor) {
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

            Long quantidade = session.createQuery(hql, Long.class)
                    .setParameter("valor", valor)
                    .uniqueResult();

            session.getTransaction().commit();

            System.out.println("Quantidade encontrada: " + quantidade);
            System.out.println("Resultado: " + (quantidade > 0 ? "EXISTE" : "NÃO EXISTE"));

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
     * Método para contar todas as turmas
     */
    public Long contarTodos() {
        Session session = HibernateUtil.getSession();
        try {
            String hql = "SELECT COUNT(*) FROM Turma";
            return session.createQuery(hql, Long.class).uniqueResult();
        } finally {
            session.close();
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
        } finally {
            if (session != null && session.isOpen()) {
                session.close();
            }
        }
    }

    @Override
    public String toString() {
        return "Turma{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", horario='" + horario + '\'' +
                ", sala='" + sala + '\'' +
                ", turno='" + turno + '\'' +
                ", ano='" + ano + '\'' +
                '}';
    }
}