package project_servlets;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Batch.batch;
import Batch.batchDAO;
import Scheduled_classes.Scheduled_class;


/**
 * Servlet implementation class update_batch_servlet
 */
@WebServlet("/view_batch_servlet")
public class view_batch_servlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public view_batch_servlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		List<batch> batches;
		batchDAO p = new batchDAO();
		batches = p.getAllBatches();
		
		List<Scheduled_class> scheduled_class = p.getMorningClass();
		List<Scheduled_class> scheduled_class2 = p.getMiddayClass();
		List<Scheduled_class> scheduled_class3 = p.getAfternoonClass();
		List<Scheduled_class> scheduled_class4 = p.getEveningClass();
		
		request.setAttribute("batches", batches);
		request.setAttribute("scheduled_class", scheduled_class);
		request.setAttribute("scheduled_class2", scheduled_class2);
		request.setAttribute("scheduled_class3", scheduled_class3);
		request.setAttribute("scheduled_class4", scheduled_class4);
		request.getRequestDispatcher("view-batches.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
		}
	


}
