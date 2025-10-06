<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Batch Update Successful</title>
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
        <h2>Update Successful 🎉</h2>
        <p><strong>BatchID:</strong> ${bid}</p>
        <p><strong>Name:</strong> ${name}</p>
        <p><strong>Time:</strong> ${batch}</p>


        <p><a href="update-batch-info.jsp">Go Back </a></p>
    </div>
</body>
</html>
