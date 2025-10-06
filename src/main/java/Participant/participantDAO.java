package Participant;


import java.sql.*;
import java.util.*;

public class participantDAO {
	final String url = "jdbc:mysql://localhost:3306/milestone2_project?useSSL=false&serverTimezone=UTC";
    final String dbUsername = "root";
    final String dbPassword = "asdf1234";
    
	public participantDAO() {
		
	}
	public void insertParticipant(participant p) {
	    String sql = "INSERT INTO participant(name, phone, email, batchId) VALUES (?, ?, ?, ?)";
	    
	    try {
	        Class.forName("com.mysql.cj.jdbc.Driver"); // ensure driver is loaded
	        try (Connection con = DriverManager.getConnection(url, dbUsername, dbPassword);
	             PreparedStatement stmt = con.prepareStatement(sql)) {
	             
	            System.out.println("Database Connection Successful");
	            stmt.setString(1, p.getName());
	            stmt.setString(2, p.getPhone());
	            stmt.setString(3, p.getEmail());
	            stmt.setInt(4, p.getBid()); // renamed getter for clarity
	            stmt.executeUpdate();
	            
	            System.out.println("Participant inserted successfully");
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	public List<participant> getAllParticipants() {
		
        List<participant> list = new ArrayList<>();
        String sql = "SELECT * FROM participant";
      
        try {
		    Class.forName("com.mysql.cj.jdbc.Driver");
	        try (Connection conn = DriverManager.getConnection(url, dbUsername, dbPassword);
	             Statement stmt = conn.createStatement();
	             ResultSet rs = stmt.executeQuery(sql)) 
	        {
	        	System.out.println("Database connection successful");
	            while (rs.next()) {
	                list.add(new participant(
	                        rs.getInt("pid"),
	                        rs.getString("name"),
	                        rs.getString("phone"),
	                        rs.getString("email"),
	                        rs.getInt("batchId")));
	            }
	        } }
        	catch (Exception e) { e.printStackTrace(); }
        	        
        return list;
    }
	
	public void updateParticipant(participant p) {
	    String sql = "UPDATE participant SET name = ?, phone = ?, email = ?, batchId = ? WHERE pid = ?";

	    try {
	        Class.forName("com.mysql.cj.jdbc.Driver"); 
	        try (Connection con = DriverManager.getConnection(url, dbUsername, dbPassword);
	             PreparedStatement stmt = con.prepareStatement(sql)) {

	            stmt.setString(1, p.getName());
	            stmt.setString(2, p.getPhone());
	            stmt.setString(3, p.getEmail());
	            stmt.setInt(4, p.getBid());
	            stmt.setInt(5, p.getPid());

	            int rows = stmt.executeUpdate();
	            if (rows > 0) {
	                System.out.println("Participant updated successfully.");
	            } else {
	                System.out.println("No participant found with ID: " + p.getPid());
	            }
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	public void deleteParticipant(int pid) {

	    String sql = "DELETE FROM participant WHERE pid = ?";

	    try {
	        Class.forName("com.mysql.cj.jdbc.Driver"); // ensure driver is loaded
	        try (Connection con = DriverManager.getConnection(url, dbUsername, dbPassword);
	             PreparedStatement stmt = con.prepareStatement(sql)) {

	            stmt.setInt(1, pid);

	            int rows = stmt.executeUpdate();
	            if (rows > 0) {
	                System.out.println("Participant with ID " + pid + " deleted successfully.");
	            } else {
	                System.out.println("No participant found with ID: " + pid);
	            }
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
}
