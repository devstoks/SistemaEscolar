package model;

import javax.persistence.Entity;
import javax.persistence.DiscriminatorValue;

import org.hibernate.Session;

import util.HibernateUtil;

@Entity
@DiscriminatorValue("PROFESSOR")
public class Professor extends Funcionario {

    private String especialidade;
    private String formacao;

    public Professor() {
        super();
        setCargo("Professor");
    }

    public Professor(String nome, String cpf, String email, String telefone, String especialidade, String formacao) {
        super.setNome(nome);
        super.setCpf(cpf);
        super.setEmail(email);
        super.setTelefone(telefone);
        super.setCargo("Professor");
        this.especialidade = especialidade;
        this.formacao = formacao;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public String getFormacao() {
        return formacao;
    }

    public void setFormacao(String formacao) {
        this.formacao = formacao;
    }

    // =================== MÉTODO SALVAR ================== //

    public boolean salvar() {
        Session session = null;

        try {
            System.out.println("=== SALVANDO PROFESSOR ===");
            System.out.println("Nome: " + getNome());
            System.out.println("CPF: " + getCpf());
            System.out.println("Email: " + getEmail());
            System.out.println("Especialidade: " + especialidade);

            // Validações
            if (getNome() == null || getNome().trim().length() < 2) {
                setMsg("Nome inválido - mínimo 2 caracteres");
                System.out.println("ERRO: " + getMsg());
                return false;
            }

            if (getCpf() == null || getCpf().length() != 14) {
                setMsg("CPF inválido - formato: 000.000.000-00");
                System.out.println("ERRO: " + getMsg());
                return false;
            }

            if (existe("cpf", getCpf())) {
                setMsg("CPF já cadastrado!");
                System.out.println("ERRO: " + getMsg());
                return false;
            }

            if (getEmail() == null || !getEmail().contains("@") || !getEmail().contains(".")) {
                setMsg("E-mail inválido");
                System.out.println("ERRO: " + getMsg());
                return false;
            }

            if (existe("email", getEmail())) {
                setMsg("E-mail já cadastrado!");
                System.out.println("ERRO: " + getMsg());
                return false;
            }

            if (getTelefone() == null || getTelefone().length() < 14) {
                setMsg("Telefone inválido - formato: (XX) XXXXX-XXXX");
                System.out.println("ERRO: " + getMsg());
                return false;
            }

            if (getSenha() == null || getSenha().length() < 8) {
                setMsg("Senha inválida - mínimo 8 caracteres");
                System.out.println("ERRO: " + getMsg());
                return false;
            }

            if (especialidade == null || especialidade.trim().isEmpty()) {
                setMsg("Especialidade é obrigatória");
                System.out.println("ERRO: " + getMsg());
                return false;
            }

            session = HibernateUtil.getSession();
            if (session == null) {
                setMsg("Erro ao conectar com o banco de dados");
                System.out.println("ERRO: " + getMsg());
                return false;
            }

            setStatus(1);

            session.beginTransaction();
            session.persist(this);
            session.getTransaction().commit();

            setMsg("Professor cadastrado com sucesso!");
            System.out.println("SUCESSO: " + getMsg());
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            if (session != null && session.getTransaction() != null && session.getTransaction().isActive()) {
                session.getTransaction().rollback();
            }
            setMsg("Erro ao salvar: " + e.getMessage());
            System.out.println("ERRO: " + getMsg());
            return false;
        } finally {
            if (session != null && session.isOpen()) {
                session.close();
            }
        }
    }

    public boolean existe(String campo, String valor) {
        Session session = null;

        try {
            System.out.println("=== VERIFICANDO EXISTÊNCIA ===");
            System.out.println("Campo: " + campo);
            System.out.println("Valor: " + valor);

            session = HibernateUtil.getSession();
            if (session == null) {
                System.out.println("ERRO: Sessão nula");
                return false;
            }

            session.beginTransaction();

            String hql = "SELECT COUNT(*) FROM Professor WHERE " + campo + " = :valor";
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

    // =================== MÉTODO LISTAR (NÃO ESTÁTICO) ================== //


    // =================== MÉTODOS ESTÁTICOS ================== //

    /**
     * Método estático para buscar um professor pelo ID
     */
    public static Professor buscarPorId(Long id) {
        Session session = null;
        try {
            session = HibernateUtil.getSession();
            return session.get(Professor.class, id);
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
     * Método estático para contar todos os professores
     */
    public static Long contarTodos() {
        Session session = null;
        try {
            session = HibernateUtil.getSession();
            String hql = "SELECT COUNT(*) FROM Professor";
            return session.createQuery(hql, Long.class).uniqueResult();
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        } finally {
            if (session != null && session.isOpen()) {
                session.close();
            }
        }
    }

    @Override
    public String toString() {
        return "Professor{" + 
                "id=" + super.getId() + 
                ", nome='" + super.getNome() + '\'' + 
                ", cargo='" + super.getCargo() + '\'' + 
                ", especialidade='" + especialidade + '\'' + 
                ", formacao='" + formacao + '\'' + 
                '}';
    }
}