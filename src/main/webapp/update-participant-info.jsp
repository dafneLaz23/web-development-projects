<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Register Participant</title>
    <!-- Internal CSS -->
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #BFC370;
            margin: 0;
            padding: 0;
        }
        header {
            background: white;
            color: white;
            padding: 15px; 
            text-align: center;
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
        main {
            padding: 20px;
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
        .Highlight {
            color: #222;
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
    </style>
</head>
<body>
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
   
  
    	<form class= "signup-form" action= "update_participant_servlet" method="post">
		    <h2>Update Participant Information</h2>
			<label for="pid">Enter Participant's ID</label>
		    <input type="text" id="pid" name="pid" required>
		    
		    <label for="name">First Name</label>
		    <input type="text" id="firstName" name="name" required>
		
		    <label for="email">Email Address</label>
		    <input type="email" id="email" name="email" required>
		
		    <label for="phone">Phone Number</label>
		    <input type="text" id="phone" name="phone" required>
		
			<label for="batch">Choose a Class Time:</label>
			<select id="batch" name="batch">
			  <option value="9:30"> 9:30 am</option>
			  <option value="12:00">12:00 pm</option>
			  <option value="4:00"> 4:00 pm</option>
			  <option value="6:30"> 6:30 pm</option>
			</select>
		
		    <button type="submit">Update</button>
		 </form>
  		 <a href="<%= request.getContextPath() %>/view_participant_servlet" class="nav-btn">Back to View Participants</a>

    <footer>
        <p>&copy; 2025 Gym Solutions LLC | All rights reserved</p>
    </footer>
</body>
</html>
