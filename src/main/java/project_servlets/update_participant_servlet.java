package project_servlets;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Participant.participant;
import Participant.participantDAO;

/**
 * Servlet implementation class update_participant_servlet
 */
@WebServlet("/update_participant_servlet")
public class update_participant_servlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	final String url = "jdbc:mysql://localhost:3306/milestone2_project?useSSL=false&serverTimezone=UTC";
    final String dbUsername = "root";
    final String dbPassword = "asdf1234";
    /**
     * @see HttpServlet#HttpServlet()
     */
    public update_participant_servlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		request.getRequestDispatcher("update-participant-info.jsp").forward(request, response);
	}
	
	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int pid = Integer.parseInt(request.getParameter("pid"));
        String name = request.getParameter("name");
        String phone = request.getParameter("phone");
        String email = request.getParameter("email");
        String batch = request.getParameter("batch");
        int batchID = 0;
        
        if(batch.equals("9:30")) {
        	batchID = 1;
        }else if (batch.equals("12:00")) {
        	batchID = 2;
        }else if (batch.equals("4:00")) {
        	batchID = 3;
        }else 
        	batchID = 4;
        
        request.setAttribute("name", name);
        request.setAttribute("email", email);
        request.setAttribute("phone", phone);
		request.setAttribute("batch", batchID);
        
		participant participantTemp = new participant(pid ,name, phone, email, batchID);
        //  saving this data to a database here
        participantDAO data = new participantDAO();
       
        data.updateParticipant(participantTemp);
        
        request.getRequestDispatcher("success4.jsp").forward(request, response);
        
        }
	
	
	}
	
		


  
        

