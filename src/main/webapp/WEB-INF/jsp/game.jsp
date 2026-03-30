<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Военная операция</title>
    <style>
        body {
            background-color: #1b1b1b;
            color: #e0e0e0;
            font-family: Arial, sans-serif;
            text-align: center;
        }

        .container {
            margin-top: 50px;
        }

        .card {
            background: #2b2b2b;
            padding: 20px;
            border-radius: 10px;
            display: inline-block;
            width: 400px;
        }

        input[type=text], button {
            padding: 10px;
            margin: 5px 0;
            width: 100%;
            font-size: 16px;
        }

        button {
            background: #556b2f;
            color: white;
            border: none;
            cursor: pointer;
        }

        button:hover {
            background: #6b8e23;
        }

        .victory {
            color: #4caf50;
            font-weight: bold;
            font-size: 18px;
        }

        .defeat {
            color: #f44336;
            font-weight: bold;
            font-size: 18px;
        }

        .stats {
            margin-top: 15px;
            font-size: 14px;
            color: #c0c0c0;
        }
    </style>
</head>
<body>
<div class="container">
    <div class="card">

        <h2>${node.description}</h2>
        <h3>Игрок: ${playerName}</h3>

        <c:if test="${node.victory}">
            <p class="victory">Победа!</p>
        </c:if>

        <c:if test="${node.defeat}">
            <p class="defeat">Миссия провалена</p>
        </c:if>

        <c:if test="${not node.victory and not node.defeat}">
            <form method="post" action="game">
                <c:forEach var="answer" items="${node.answers}">
                    <button type="submit" name="answer" value="${answer.nextNodeId}">
                        ${answer.text}
                    </button>
                </c:forEach>
            </form>
        </c:if>

        <form method="get" action="game">
            <input type="hidden" name="restart" value="true"/>
            <button type="submit">Начать заново</button>
        </form>

        <div class="stats">
            <p>Сыграно игр: ${gamesPlayed}</p>
        </div>

    </div>
</div>
</body>
</html>