package project_servlets;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Batch.batch;
import Batch.batchDAO;
import Participant.participant;
import Participant.participantDAO;

/**
 * Servlet implementation class update_batch_servlet
 */
@WebServlet("/update_batch_servlet")
public class update_batch_servlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	final String url = "jdbc:mysql://localhost:3306/milestone2_project?useSSL=false&serverTimezone=UTC";
    final String dbUsername = "root";
    final String dbPassword = "asdf1234";
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public update_batch_servlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.getRequestDispatcher("update-batch-info.jsp").forward(request, response);}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int bid = Integer.parseInt(request.getParameter("bid"));
        String name = request.getParameter("name");
        String batch = request.getParameter("batch");
        
        request.setAttribute("bid", bid);
        request.setAttribute("name", name);
        request.setAttribute("batch", batch);
        
       
		batch batchTemp = new batch(bid, name, batch);
        batchDAO data = new batchDAO();
       
        data.updateBatch(batchTemp);
        
        request.getRequestDispatcher("success7.jsp").forward(request, response);
        
        }
		
	}


