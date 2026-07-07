package control;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Aluno;
import model.EstatisticasDTO;

import java.io.Console;
import java.io.IOException;
import com.google.gson.Gson;
/**
 * Servlet implementation class SvStatistic
 */
@WebServlet("/SvStatistic")
public class SvStatistic extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

    public SvStatistic() {
        super();
    }



    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Aluno dao = new Aluno();

        EstatisticasDTO estatisticas = new EstatisticasDTO();    
   
        estatisticas.setTotal(dao.contarTodos());
        estatisticas.setAtivos(dao.contarAtivos());
        estatisticas.setInativos(dao.contarInativos());

        System.out.println("total" + estatisticas.getTotal());
        
        // Aviso que vou devolver um Json
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        // Converto objeto para JSON
        Gson gson = new Gson();
        String json = gson.toJson(estatisticas);

        // nviar para o AJAX
        response.getWriter().write(json);
      
    }


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
