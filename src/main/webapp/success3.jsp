<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Registration Successful</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f0f5f0;
            text-align: center;
            padding: 50px;
        }
        .card {
            display: inline-block;
            background: white;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
        }
        h2 { color: #4CAF50; }
    </style>
</head>
<body>
    <div class="card">
        <h2>Participant Info. Updated Successfully 🎉</h2>
        <p><strong>Name:</strong> ${firstName}</p>
        <p><strong>Email:</strong> ${email}</p>
        <p><strong>Phone Number:</strong> ${phoneNumber}</p>
        <p><strong>Class Time:</strong> ${batch}</p>
      
        <p><a href="update-participant.jsp">Go Back</a></p>
    </div>
</body>
</html>
