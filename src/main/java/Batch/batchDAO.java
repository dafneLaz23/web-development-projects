package Batch;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import Scheduled_classes.Scheduled_class;


public class batchDAO {
	final String url = "jdbc:mysql://localhost:3306/milestone2_project?useSSL=false&serverTimezone=UTC";
    final String dbUsername = "root";
    final String dbPassword = "asdf1234";
    
    public batchDAO() {
    	
    }

    public void insertBatch(batch b) {
	    
        String sql = "INSERT INTO batch(name, time) VALUES (?, ?)";      
        try {
	        Class.forName("com.mysql.cj.jdbc.Driver"); // ensure driver is loaded
	        try (Connection con = DriverManager.getConnection(url, dbUsername, dbPassword);
	             PreparedStatement stmt = con.prepareStatement(sql)) {
	             
	            System.out.println("Database Connection Successful");
	            stmt.setString(1, b.getName());
	            stmt.setString(2, b.getTime());
	            stmt.executeUpdate();
	            
	            System.out.println("Batch inserted successfully");
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
    }

    public List<batch> getAllBatches() {
    	 
        List<batch> list = new ArrayList<>();
        String sql = "SELECT * FROM batch";
      
        try {
		    Class.forName("com.mysql.cj.jdbc.Driver");
	        try (Connection conn = DriverManager.getConnection(url, dbUsername, dbPassword);
	             Statement stmt = conn.createStatement();
	             ResultSet rs = stmt.executeQuery(sql)) 
	        {
	        	System.out.println("Batches Table -- Database connection successful");
	        	 while (rs.next()) {
	                 list.add(new batch(
	                         rs.getInt("bid"),
	                         rs.getString("name"),
	                         rs.getString("time")));
	             }
	        } }
        	catch (Exception e) { e.printStackTrace(); }
        return list;
    }
    
    public List<Scheduled_class> getMorningClass(){
    	List<Scheduled_class> list = new ArrayList<>();
        String sql = "SELECT * FROM scheduled_class WHERE time = \"9:30\"";
            
        try {
		    Class.forName("com.mysql.cj.jdbc.Driver");
	        try (Connection conn = DriverManager.getConnection(url, dbUsername, dbPassword);
	             Statement stmt = conn.createStatement();
	             ResultSet rs = stmt.executeQuery(sql)) 
	        {
	        	System.out.println("Class Table -- Database connection successful");
	        	 while (rs.next()) {
	                 list.add(new Scheduled_class(
	                         rs.getInt("participantId"),
	                         rs.getString("participantName")));
	                
	             }
	        } }
        	catch (Exception e) { e.printStackTrace(); }
        return list;
    }
    
    public List<Scheduled_class> getMiddayClass(){
    	List<Scheduled_class> list = new ArrayList<>();
        String sql2 = "SELECT * FROM scheduled_class WHERE time = \"12:00\"";
        
        try {
		    Class.forName("com.mysql.cj.jdbc.Driver");
	        try (Connection conn = DriverManager.getConnection(url, dbUsername, dbPassword);
	             Statement stmt = conn.createStatement();
	             ResultSet rs = stmt.executeQuery(sql2)) 
	        {
	        	System.out.println("Class Table -- Database connection successful");
	        	 while (rs.next()) {
	                 list.add(new Scheduled_class(
	                		 rs.getInt("participantId"),
	                         rs.getString("participantName")));
	                
	             }
	        } }
        	catch (Exception e) { e.printStackTrace(); }
        return list;
    }
    
    public List<Scheduled_class> getAfternoonClass(){
    	List<Scheduled_class> list = new ArrayList<>();
        String sql3 = "SELECT * FROM scheduled_class WHERE time = \"4:00\"";
        
        try {
		    Class.forName("com.mysql.cj.jdbc.Driver");
	        try (Connection conn = DriverManager.getConnection(url, dbUsername, dbPassword);
	             Statement stmt = conn.createStatement();
	             ResultSet rs = stmt.executeQuery(sql3)) 
	        {
	        	System.out.println("Class Table -- Database connection successful");
	        	 while (rs.next()) {
	                 list.add(new Scheduled_class(
	                		 rs.getInt("participantId"),
	                         rs.getString("participantName")));
	                
	             }
	        } }
        	catch (Exception e) { e.printStackTrace(); }
        return list;
    }
    
    public List<Scheduled_class> getEveningClass(){
    	List<Scheduled_class> list = new ArrayList<>();
        String sql4 = "SELECT * FROM scheduled_class WHERE time = \"6:30\"";
        
        try {
		    Class.forName("com.mysql.cj.jdbc.Driver");
	        try (Connection conn = DriverManager.getConnection(url, dbUsername, dbPassword);
	             Statement stmt = conn.createStatement();
	             ResultSet rs = stmt.executeQuery(sql4)) 
	        {
	        	System.out.println("Class Table -- Database connection successful");
	        	 while (rs.next()) {
	                 list.add(new Scheduled_class(
	                		 rs.getInt("participantId"),
	                         rs.getString("participantName")));
	                
	             }
	        } }
        	catch (Exception e) { e.printStackTrace(); }
        return list;
    }
    
    
    public void updateBatch(batch b) {
    	String sql = "UPDATE batch SET name = ?, time = ? WHERE bid = ?";

	    try {
	        Class.forName("com.mysql.cj.jdbc.Driver"); 
	        try (Connection con = DriverManager.getConnection(url, dbUsername, dbPassword);
	             PreparedStatement stmt = con.prepareStatement(sql)) {

	            stmt.setString(1, b.getName());
	            stmt.setString(2, b.getTime());
	            stmt.setInt(3, b.getBid());

	            int rows = stmt.executeUpdate();
	            if (rows > 0) {
	                System.out.println("Batch updated successfully.");
	            } else {
	                System.out.println("No batch found with ID: " + b.getBid());
	            }
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
    }
    
    
    
    public void deleteBatch(int bid) {
    	  String sql = "DELETE FROM batch WHERE bid = ?";

  	    try {
  	        Class.forName("com.mysql.cj.jdbc.Driver"); // ensure driver is loaded
  	        try (Connection con = DriverManager.getConnection(url, dbUsername, dbPassword);
  	             PreparedStatement stmt = con.prepareStatement(sql)) {

  	            stmt.setInt(1, bid);

  	            int rows = stmt.executeUpdate();
  	            if (rows > 0) {
  	                System.out.println("Batch with ID " + bid + " deleted successfully.");
  	            } else {
  	                System.out.println("No batch found with ID: " + bid);
  	            }
  	        }
  	    } catch (Exception e) {
  	        e.printStackTrace();
  	    }
    }
    

    
  
        
}
