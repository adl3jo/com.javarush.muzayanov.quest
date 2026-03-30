# 🪖 Text Quest (Военная операция)

Веб-приложение на Java (Servlet + JSP), представляющее собой текстовый квест.

##  Описание

Ты — разведчик, выполняющий миссию в тылу врага.  
Каждое решение влияет на исход операции: победа или поражение.

## Технологии

- Java 11
- Apache Tomcat 9
- Servlets
- JSP + JSTL
- Maven

##  Как запустить?

1. Клонировать репозиторий:
2. https://github.com/adl3jo/com.javarush.muzayanov.quest
3. Открыть в IntelliJ IDEA
4. Собрать проект в Maven
5.
4. Запустить Tomcat 9 и открыть:
5. http://localhost:8080/text-quest


##  Структура проекта
src/main/java
├─ engine // логика игры
├─ quest // модели (Game, Answer, State)
└─ servlet // сервлет

src/main/webapp
├─ index.jsp
├─ WEB-INF/jsp/game.jsp
└─ web.xml


## Возможности

- Выбор действий
- Победа / поражение
- Перезапуск игры
- Статистика (кол-во игр)
- Имя игрока (через сессию)

## Автор

adibjon15@gmail.com