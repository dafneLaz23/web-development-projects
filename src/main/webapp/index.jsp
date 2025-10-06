<html>
 <style>

        header {
            background-color: #0073e6;
            color: white;
            padding: 15px;
            text-align: center;
            font-size: 20px;
            font-weight: bold;
        }
        main {
            flex: 1; /* take available space */
            display: flex;
            justify-content: center; /* center horizontally */
            align-items: center;     /* center vertically */
        }
      
        
        body {
            font-family: Arial, sans-serif;
            background-color: #BFC370;
            margin: 0;
            padding: 0;
        }
        
        nav {
            background: #333;
            padding: 10px;
            text-align: center;
        }
       
        main {
            padding: 20px;
        }
        
         footer {
            background-color: #333;
            color: white;
            padding: 12px;
            text-align: center;
            font-size: 14px;
        }
        p {
            padding: 10px;
            margin-top: 20px;
            margin-bottom: 20px;
        }
   
        body {
            display: flex;
            justify-content: center;   /* centers horizontally */
            align-items: center;       /* centers vertically */
            height: 100vh;             /* full viewport height */
            margin: 0;
            padding: 0;
            background-color: #BFC370;;
            font-family: Arial, sans-serif;
        }
          
        .container {
            text-align: center;
        }
        h1 {
            margin-bottom: 30px;
            color: #333;
        }
        .nav-btn {
            display: block;
            width: 200px;
            padding: 12px;
            margin: 12px auto;
            font-size: 16px;
            font-weight: bold;
            color: white;
            background-color: #333;
            border: none;
            border-radius: 8px;
            cursor: pointer;
            transition: 0.3s;
            text-decoration: none; /* makes it look like a button */
        }
        
        
        .nav-btn:hover {
            background-color: #005bb5;
        }
    </style>    
    <body>    
   
  	
    <main>
	
		
			<div class="container">
	        <h1>Gym Solutions</h1>
	        <a href="<%= request.getContextPath() %>/index.jsp" class="nav-btn">Home</a>
	        <a href="<%= request.getContextPath() %>/add_participant_servlet" class="nav-btn">Register Participant</a>
	        <a href="<%= request.getContextPath() %>/add_batch_servlet" class="nav-btn">Create New Class</a>
	        <a href="<%= request.getContextPath() %>/view_participant_servlet" class="nav-btn">Manage Participant Info</a>
	        <a href="<%= request.getContextPath() %>/view_batch_servlet" class="nav-btn">Manage Class</a>
	    	</div>
    
    </main>
	</body>
	
	
</html>
