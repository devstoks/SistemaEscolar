package control;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Aluno;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.Gson;

import org.hibernate.Session;
import org.hibernate.query.Query;

import util.HibernateUtil;

@WebServlet("/SvBuscarAlunos")
public class SvBuscarAlunos extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public SvBuscarAlunos() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String termo = request.getParameter("termo");
        String limiteParam = request.getParameter("limite");
        int limite = 5;

        if (limiteParam != null && !limiteParam.trim().isEmpty()) {
            try {
                limite = Integer.parseInt(limiteParam);
            } catch (NumberFormatException e) {
                limite = 5;
            }
        }

        PrintWriter out = response.getWriter();

        try (Session session = HibernateUtil.getSession()) {

            List<AlunoDTO> alunosDTO = new ArrayList<>();

            if (termo == null || termo.trim().isEmpty()) {
                out.print("[]");
                out.flush();
                return;
            }

            String termoLimpo = termo.trim().toLowerCase();
            
            // BUSCA APENAS NOMES QUE COMEÇAM COM O TERMO
            String termoLike = termoLimpo + "%";

            System.out.println("=== BUSCANDO ALUNOS ===");
            System.out.println("Termo original: " + termo);
            System.out.println("Termo like: " + termoLike);

            // Busca alunos que COMEÇAM com o termo
            String hql = "SELECT DISTINCT a FROM Aluno a LEFT JOIN FETCH a.turma WHERE " +
                         "LOWER(a.nome) LIKE :termo " +
                         "ORDER BY a.nome";

            Query<Aluno> query = session.createQuery(hql, Aluno.class);
            query.setParameter("termo", termoLike);
            query.setMaxResults(limite);

            List<Aluno> alunos = query.list();

            System.out.println("Alunos encontrados: " + alunos.size());

            for (Aluno aluno : alunos) {
                AlunoDTO dto = new AlunoDTO();
                dto.setId(aluno.getId());
                dto.setNome(aluno.getNome());
                dto.setCpf(aluno.getCpf());
                dto.setEmail(aluno.getEmail());
                dto.setTelefone(aluno.getTelefone());

                if (aluno.getTurma() != null) {
                    TurmaDTO turmaDTO = new TurmaDTO();
                    turmaDTO.setId(aluno.getTurma().getId());
                    turmaDTO.setNome(aluno.getTurma().getNome());
                    dto.setTurma(turmaDTO);
                }

                alunosDTO.add(dto);
            }

            Gson gson = new Gson();
            String json = gson.toJson(alunosDTO);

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

    public class AlunoDTO {
        private long id;
        private String nome;
        private String cpf;
        private String email;
        private String telefone;
        private TurmaDTO turma;

        public long getId() { return id; }
        public void setId(long id) { this.id = id; }
        public String getNome() { return nome; }
        public void setNome(String nome) { this.nome = nome; }
        public String getCpf() { return cpf; }
        public void setCpf(String cpf) { this.cpf = cpf; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getTelefone() { return telefone; }
        public void setTelefone(String telefone) { this.telefone = telefone; }
        public TurmaDTO getTurma() { return turma; }
        public void setTurma(TurmaDTO turma) { this.turma = turma; }
    }

    public class TurmaDTO {
        private Long id;
        private String nome;

        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        public String getNome() { return nome; }
        public void setNome(String nome) { this.nome = nome; }
    }
}