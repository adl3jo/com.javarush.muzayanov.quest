<%@ page contentType="text/html;charset=UTF-8" %>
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
                padding: 30px;
                border-radius: 12px;
                display: inline-block;
                width: 400px;
                box-shadow: 0 0 15px #000000;
            }

            input[type=text], button {
                padding: 10px;
                margin: 10px 0;
                width: 100%;
                font-size: 16px;
                border-radius: 5px;
                border: none;
            }

            input[type=text] {
                background-color: #1b1b1b;
                color: #e0e0e0;
                border: 1px solid #556b2f;
            }

            input[type=text]:focus {
                outline: none;
                border: 1px solid #6b8e23;
            }

            button {
                background: #556b2f;
                color: white;
                cursor: pointer;
                transition: background 0.3s;
            }

            button:hover {
                background: #6b8e23;
            }
        </style>
</head>

<body>

<h1>Военная операция</h1>
<p>
    Ты — разведчик в тёмном лесу ночью. Перед вами лагерь противника.<br/>
    Твои решения определят исход миссии - осторожно выбирайте путь.<br/>
    Каждое действие может привести к победе или поражению. Удачи!
</p>

<form action="${pageContext.request.contextPath}/game" method="get">
    <label>Введите ваше имя:
        <input type="text" name="playerName" placeholder="Ваше имя" required>
    </label>

    <br/><br/>
    <button type="submit">Начать игру</button>
</form>

</body>
</html>