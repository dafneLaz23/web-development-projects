<!DOCTYPE html>
<html>
<head>
    <title>Delete Participant</title>
</head>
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
  
  <main>

   <form class = "signup-form" action="delete_participant_servlet" method="post">
       <h2>Delete Participant</h2>
       <label for="pid">Participant ID:</label>
       <input type="text" name="pid" required><br><br>
       <button type="submit"> Delete Participant</button>
   </form>
   <a href="<%= request.getContextPath() %>/view_participant_servlet" class="nav-btn">Back to View Participants</a>
   </main>
</body>

<footer>
        <p>&copy; 2025 Gym Solutions LLC | All rights reserved</p>
</footer>
</html>
