package project_servlets;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Batch.batch;
import Batch.batchDAO;

/**
 * Servlet implementation class add_batch_servlet
 */
@WebServlet("/add_batch_servlet")
public class add_batch_servlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public add_batch_servlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		request.getRequestDispatcher("add-batch.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 // Get form parameters
      
        String name = request.getParameter("name");
        String time = request.getParameter("time");
        
        // Set attributes so we can access them in JSP
        request.setAttribute("name", name);
        request.setAttribute("time", time);

        
        batch batchTemp = new batch(0, name, time);
        //  saving this data to a database here
        batchDAO data = new batchDAO();
       
        data.insertBatch(batchTemp);
        request.getRequestDispatcher("success2.jsp").forward(request, response);
	}

}
