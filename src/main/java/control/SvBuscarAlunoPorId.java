package control;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Aluno;

import java.io.IOException;
import java.io.PrintWriter;

import com.google.gson.Gson;

import org.hibernate.Session;

import util.HibernateUtil;

@WebServlet("/SvBuscarAlunoPorId")
public class SvBuscarAlunoPorId extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public SvBuscarAlunoPorId() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String idParam = request.getParameter("id");
        PrintWriter out = response.getWriter();

        if (idParam == null || idParam.trim().isEmpty()) {
            out.print("{\"error\": \"ID não informado\"}");
            out.flush();
            return;
        }

        try {
            Long id = Long.parseLong(idParam);

            try (Session session = HibernateUtil.getSession()) {
                // Busca o aluno com a turma carregada
                String hql = "SELECT a FROM Aluno a LEFT JOIN FETCH a.turma WHERE a.id = :id";
                Aluno aluno = session.createQuery(hql, Aluno.class)
                        .setParameter("id", id)
                        .uniqueResult();

                if (aluno == null) {
                    out.print("{\"error\": \"Aluno não encontrado\"}");
                    out.flush();
                    return;
                }

                // Cria um DTO para evitar LazyInitialization
                AlunoDTO dto = new AlunoDTO();
                dto.setId(aluno.getId());
                dto.setNome(aluno.getNome());
                dto.setCpf(aluno.getCpf());
                dto.setEmail(aluno.getEmail());
                dto.setTelefone(aluno.getTelefone());
                dto.setDataNascimento(aluno.getDataNascimento());
                dto.setCep(aluno.getCep());
                dto.setEndereco(aluno.getEndereco());
                dto.setCidade(aluno.getCidade());
                dto.setEstado(aluno.getEstado());
                dto.setStatus(aluno.getStatus());
                dto.setMatricula(aluno.getMatricula());
                dto.setDataMatricula(aluno.getDataMatricula());
                dto.setAnoEscolar(aluno.getAnoEscolar());
                dto.setTurno(aluno.getTurno());
                dto.setResponsavel(aluno.getResponsavel());

                if (aluno.getTurma() != null) {
                    TurmaDTO turmaDTO = new TurmaDTO();
                    turmaDTO.setId(aluno.getTurma().getId());
                    turmaDTO.setNome(aluno.getTurma().getNome());
                    dto.setTurma(turmaDTO);
                }

                Gson gson = new Gson();
                String json = gson.toJson(dto);

                out.print(json);
                out.flush();
            }

        } catch (NumberFormatException e) {
            out.print("{\"error\": \"ID inválido\"}");
            out.flush();
        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.print("{\"error\": \"Erro ao buscar aluno: " + e.getMessage() + "\"}");
            out.flush();
        } finally {
            out.close();
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }

    // ================= DTOs ================= //

    public class AlunoDTO {
        private long id;
        private String nome;
        private String cpf;
        private String email;
        private String telefone;
        private String dataNascimento;
        private String cep;
        private String endereco;
        private String cidade;
        private String estado;
        private int status;
        private String matricula;
        private String dataMatricula;
        private String anoEscolar;
        private String turno;
        private String responsavel;
        private TurmaDTO turma;

        // Getters e Setters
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
        public String getDataNascimento() { return dataNascimento; }
        public void setDataNascimento(String dataNascimento) { this.dataNascimento = dataNascimento; }
        public String getCep() { return cep; }
        public void setCep(String cep) { this.cep = cep; }
        public String getEndereco() { return endereco; }
        public void setEndereco(String endereco) { this.endereco = endereco; }
        public String getCidade() { return cidade; }
        public void setCidade(String cidade) { this.cidade = cidade; }
        public String getEstado() { return estado; }
        public void setEstado(String estado) { this.estado = estado; }
        public int getStatus() { return status; }
        public void setStatus(int status) { this.status = status; }
        public String getMatricula() { return matricula; }
        public void setMatricula(String matricula) { this.matricula = matricula; }
        public String getDataMatricula() { return dataMatricula; }
        public void setDataMatricula(String dataMatricula) { this.dataMatricula = dataMatricula; }
        public String getAnoEscolar() { return anoEscolar; }
        public void setAnoEscolar(String anoEscolar) { this.anoEscolar = anoEscolar; }
        public String getTurno() { return turno; }
        public void setTurno(String turno) { this.turno = turno; }
        public String getResponsavel() { return responsavel; }
        public void setResponsavel(String responsavel) { this.responsavel = responsavel; }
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