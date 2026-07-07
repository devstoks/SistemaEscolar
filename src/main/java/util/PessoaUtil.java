package util;

import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe utilitária para operações genéricas com a classe Pessoa
 */
public class PessoaUtil {

    // Lista de todas as subclasses de Pessoa que são entidades mapeadas
    private static final List<String> CLASSES_PESSOA = new ArrayList<>();
    
    static {
        CLASSES_PESSOA.add("Aluno");
        CLASSES_PESSOA.add("Professor");
        CLASSES_PESSOA.add("Funcionario");
    }

    /**
     * Método genérico para verificar se existe uma Pessoa com determinado campo e valor
     * Busca em todas as subclasses (Aluno, Professor, Funcionario)
     * 
     * @param campo Nome do campo (ex: "cpf", "email", "telefone")
     * @param valor Valor a ser verificado
     * @return true se existir, false caso contrário
     */
    public static boolean existe(String campo, String valor) {
        Session session = null;

        try {
            System.out.println("=== VERIFICANDO EXISTÊNCIA EM TODAS AS SUBCLASSES ===");
            System.out.println("Campo: " + campo);
            System.out.println("Valor: " + valor);

            session = HibernateUtil.getSession();
            if (session == null) {
                System.out.println("ERRO: Sessão nula");
                return false;
            }

            session.beginTransaction();

            // Busca em cada subclasse
            for (String classe : CLASSES_PESSOA) {
                String hql = "SELECT COUNT(*) FROM " + classe + " WHERE status = 1 AND " + campo + " = :valor";
                System.out.println("HQL (" + classe + "): " + hql);
                
                Query<Long> query = session.createQuery(hql, Long.class);
                query.setParameter("valor", valor);
                
                Long quantidade = query.uniqueResult();
                
                if (quantidade != null && quantidade > 0) {
                    session.getTransaction().commit();
                    System.out.println("Encontrado em: " + classe);
                    System.out.println("Resultado: EXISTE");
                    return true;
                }
            }

            session.getTransaction().commit();
            System.out.println("Resultado: NÃO EXISTE");
            return false;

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
     * Método para verificar se existe em uma classe específica
     * 
     * @param campo Nome do campo (ex: "cpf", "email", "telefone")
     * @param valor Valor a ser verificado
     * @param tipoClasse Nome da classe (ex: "Aluno", "Professor", "Funcionario")
     * @return true se existir, false caso contrário
     */
    public static boolean existe(String campo, String valor, String tipoClasse) {
        Session session = null;

        try {
            System.out.println("=== VERIFICANDO EXISTÊNCIA NA CLASSE " + tipoClasse + " ===");
            System.out.println("Campo: " + campo);
            System.out.println("Valor: " + valor);

            session = HibernateUtil.getSession();
            if (session == null) {
                System.out.println("ERRO: Sessão nula");
                return false;
            }

            session.beginTransaction();

            String hql = "SELECT COUNT(*) FROM " + tipoClasse + " WHERE status = 1 AND " + campo + " = :valor";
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
     * Método para verificar se existe em uma classe específica, ignorando o status
     */
    public static boolean existeIgnorandoStatus(String campo, String valor, String tipoClasse) {
        Session session = null;

        try {
            System.out.println("=== VERIFICANDO EXISTÊNCIA NA CLASSE " + tipoClasse + " (IGNORANDO STATUS) ===");
            System.out.println("Campo: " + campo);
            System.out.println("Valor: " + valor);

            session = HibernateUtil.getSession();
            if (session == null) {
                System.out.println("ERRO: Sessão nula");
                return false;
            }

            session.beginTransaction();

            String hql = "SELECT COUNT(*) FROM " + tipoClasse + " WHERE " + campo + " = :valor";
            System.out.println("HQL: " + hql);

            Query<Long> query = session.createQuery(hql, Long.class);
            query.setParameter("valor", valor);
            
            Long quantidade = query.uniqueResult();

            session.getTransaction().commit();

            System.out.println("Quantidade encontrada: " + quantidade);
            System.out.println("Resultado: " + (quantidade != null && quantidade > 0 ? "EXISTE" : "NÃO EXISTE"));

            return quantidade != null && quantidade > 0;

        } catch (Exception e) {
            System.out.println("ERRO no método existeIgnorandoStatus():");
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
}