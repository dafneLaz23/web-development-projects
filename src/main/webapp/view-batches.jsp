
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="Participant.participant" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head><title>View/Update Batches</title></head>
	<style>
		body {
            font-family: Arial, sans-serif;
            background-color: #BFC370;
            align-items: center;
            justify-content: center;
            padding: 0;
        }
        header {
            background: white;
            color: white;
            padding: 15px; 
            text-align: center;
            margin: 0px;
        }
        nav {
            background: #333;
            padding: 10px;
            text-align: center;
        }
        nav a {
            color: white;
            margin: 0 15px;
            text-decoration: none;
        }
        nav a:hover {
            text-decoration: underline;
        }
        
        footer {
            background: #222;
            color: #ddd;
            text-align: center;
            padding: 10px;
            margin-top: 20px;
        }
        p {
            padding: 10px;
            margin-top: 20px;
            margin-bottom: 20px;
        }

        .signup-form {
            background: white;
            padding: 40px;
            border-radius: 12px;
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
            width: 350px;
            justify-content: center;
            margin: 0 auto;
        }
        .signup-form h2 {
            text-align: center;
            margin-bottom: 20px;
            color: #333;
        }
        .signup-form label {
            display: block;
            margin-bottom: 5px;
            font-weight: bold;
            color: #555;
        }
        .signup-form input {
            width: 100%;
            padding: 10px;
            margin-bottom: 15px;
            border: 1px solid #ccc;
            border-radius: 6px;
        }
        .signup-form button {
            width: 100%;
            padding: 12px;
            margin-top: 30px;
            background-color: #BFC370; /* Zumba green */
            border: none;
            color: white;
            font-size: 16px;
            border-radius: 6px;
            cursor: pointer;
            transition: background 0.3s ease;
        }
        .signup-form p {
            text-align: center;
            margin-top: 10px;
            margin-bottom: 20px;
            font-size: 14px;
        }
        
        table {
            width: 70%;
            margin: 20px auto;
            border-collapse: collapse;
            font-family: Arial, sans-serif;
            font-size: 14px;
            text-align: center;
            
        }

        th, td {
            border: 1px solid #ddd;
            padding: 10px;
        }

        th {
            background-color: #333;
            color: white;
        }

       

        tr{
            background-color: #f1f1f1;
        }

        h2 {
            text-align: center;
            font-family: Arial, sans-serif;
            margin-top: 20px;
        }
        
    </style> 
    <header> 
        <div style="text-align: center;">
            <!-- Use JSP context path for images -->
            <img src="<%= request.getContextPath() %>/pictures/Zumba-logo.jpg" 
                 alt="Zumba Logo" width="300" height="100"> 
        </div>
    </header>

    <nav>
        <a href="<%= request.getContextPath() %>/index.jsp" class="nav-btn">Home</a>
        <a href="<%= request.getContextPath() %>/add_participant_servlet" class="nav-btn">Register Participant</a>
        <a href="<%= request.getContextPath() %>/add_batch_servlet" class="nav-btn">Create New Class</a>
        <a href="<%= request.getContextPath() %>/view_participant_servlet" class="nav-btn">Manage Participant Info</a>
        <a href="<%= request.getContextPath() %>/view_batch_servlet" class="nav-btn">Manage Class</a>
   </nav>
   
	<body>
	<h2>List of Classes</h2>
	<table border="1">
	    <tr>
	        <th>Batch_ID</th>
	        <th>Name</th>
	        <th>Time</th>

	    </tr>
	    <c:forEach var="p" items="${batches}">
	        <tr>
	            <td>${p.bid}</td>
	            <td>${p.name}</td>
	            <td>${p.time}</td>
	           
	        </tr>
	    </c:forEach>
	</table>
	
	<div>
	<h2>List for Morning Class</h2>
	<table border="1">
	    <tr>
	        <th>Participant ID</th>
	        <th>Name</th>

	    </tr>
	    <c:forEach var="a" items="${scheduled_class}">
	        <tr>
	            <td>${a.participantID}</td>
	            <td>${a.participantName}</td>
	        </tr>
	    </c:forEach>
	</table>
	</div>
	
	<div>
	<h2>List for Midday Class</h2>
	<table border="1">
	    <tr>
	        <th>Participant ID</th>
	        <th>Name</th>

	    </tr>
	    <c:forEach var="a" items="${scheduled_class2}">
	        <tr>
	            <td>${a.participantID}</td>
	            <td>${a.participantName}</td>
	        </tr>
	    </c:forEach>
	</table>
	</div>
	
	
	<div>
	<h2>List for Afternoon Class</h2>
	<table border="1">
	    <tr>
	        <th>Participant ID</th>
	        <th>Name</th>

	    </tr>
	    <c:forEach var="a" items="${scheduled_class3}">
	        <tr>
	            <td>${a.participantID}</td>
	            <td>${a.participantName}</td>
	        </tr>
	    </c:forEach>
	</table>
	</div>
	
	
	<div>
	<h2>List for Evening Class</h2>
	<table border="1">
	    <tr>
	        <th>Participant ID</th>
	        <th>Name</th>

	    </tr>
	    <c:forEach var="a" items="${scheduled_class4}">
	        <tr>
	            <td>${a.participantID}</td>
	            <td>${a.participantName}</td>
	        </tr>
	    </c:forEach>
	</table>
	</div>

	<div>
	
		 <a href="<%= request.getContextPath() %>/update_batch_servlet" class="nav-btn">Update</a>
		 <a href="<%= request.getContextPath() %>/delete_batch_servlet" class="nav-btn">Delete</a>
	</div>
	</body>
	
	<footer>
        <p>&copy; 2025 Gym Solutions LLC | All rights reserved</p>
    </footer>
</html>
