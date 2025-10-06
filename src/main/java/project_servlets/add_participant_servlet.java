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
 * Servlet implementation class add_participant_servlet
 */
@WebServlet("/add_participant_servlet")
public class add_participant_servlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public add_participant_servlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		request.getRequestDispatcher("add-participant.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 // Get form parameters
        String firstName = request.getParameter("firstName");
        String email = request.getParameter("email");
        String phoneNumber = request.getParameter("phoneNumber");
        String batch = request.getParameter("batch");
        int batchID = 0;
        
        // Set attributes so we can access them in JSP
        request.setAttribute("firstName", firstName);
        request.setAttribute("email", email);
        request.setAttribute("phoneNumber", phoneNumber);
        request.setAttribute("batch", batch);
        
        //hard-coded batchID for testing purposes
        
        if(batch.equals("9:30")) {
        	batchID = 1;
        }else if (batch.equals("12:00")) {
        	batchID = 2;
        }else if (batch.equals("4:00")) {
        	batchID = 3;
        }else 
        	batchID = 4;
        
       
        participant participantTemp = new participant(0 ,firstName, phoneNumber, email, batchID);
        //  saving this data to a database here
        participantDAO data = new participantDAO();
       
        data.insertParticipant(participantTemp);

     // Forward to confirmation page
        request.getRequestDispatcher("success.jsp").forward(request, response);
	}
	
	

}
