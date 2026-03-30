package com.servlet;


import engine.GameEngine;
import quest.Game;
import quest.State;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/game")
public class GameServlet extends HttpServlet {

    private GameEngine engine;

    @Override
    public void init() throws ServletException {
        engine = new GameEngine();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();

        String playerNameParam = req.getParameter("playerName");
        if (playerNameParam != null && !playerNameParam.isEmpty()) {
            session.setAttribute("playerName", playerNameParam);


        }


        String playerName = (String) session.getAttribute("playerName");
        req.setAttribute("playerName", playerName);


        Integer gamesPlayed = (Integer) session.getAttribute("gamesPlayed");
        if (gamesPlayed == null) gamesPlayed = 0;
        req.setAttribute("gamesPlayed", gamesPlayed);


        String restart = req.getParameter("restart");
        State state = (State) session.getAttribute("gameState");
        if (state == null || "true".equals(restart)) {
            startNewGame(session);
            state = (State) session.getAttribute("gameState");
        }

        Game currentNode = engine.getNode(state.getCurrentNodeId());
        req.setAttribute("node", currentNode);
        req.getRequestDispatcher("/WEB-INF/jsp/game.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        State state = (State) session.getAttribute("gameState");

        if (state == null || state.isGameOver()) {
            startNewGame(session);
            state = (State) session.getAttribute("gameState");
        }

        String answerId = req.getParameter("answer");
        if (answerId != null && !answerId.isEmpty()) {
            Game next = engine.processAnswer(state, answerId);
            if (next.isVictory() || next.isDefeat()) {
                Integer gamesPlayed = (Integer) session.getAttribute("gamesPlayed");
                if (gamesPlayed == null) gamesPlayed = 0;
                session.setAttribute("gamesPlayed", gamesPlayed + 1);
            }
        }


        resp.sendRedirect(req.getContextPath() + "/game");
    }

    private void startNewGame(HttpSession session) {
        State newState = new State(engine.getStartNode().getId());
        session.setAttribute("gameState", newState);
    }
}
