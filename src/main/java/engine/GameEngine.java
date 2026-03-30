package engine;

import quest.Answer;
import quest.Game;
import quest.State;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GameEngine {
    private Map<String, Game> nodes = new HashMap<>();

    public GameEngine() {
        initNodes();
    }

    private void initNodes() {
        nodes.put("start", new Game("start",
                "Ты разведчик. Ночь. Впереди лагерь противника. Что делать?",
                List.of(
                        new Answer("Пробраться в лагерь", "camp"),
                        new Answer("Обойти через лес", "forest")),
                false, false));


        nodes.put("camp", new Game("camp",
                "Ты пробрался в лагерь. В палатке карта и офицер.",
                List.of(
                        new Answer("Украсть карту", "map"),
                        new Answer("Атаковать офицера", "fight")
                ),
                false, false));

        nodes.put("forest", new Game("forest",
                "Ты обходишь лагерь, но натыкаешься на минное поле...",
                List.of(),
                false, true));


        nodes.put("fight", new Game("fight",
                "Ты поднял тревогу. Солдаты окружили тебя.",
                List.of(),
                false, true));

        nodes.put("map", new Game("map",
                "Ты украл карту и незаметно ушёл. Миссия выполнена!",
                List.of(),
                true, false));
    }

    public Game getNode(String id) {
        return nodes.get(id);
    }

    public Game getStartNode() {
        return nodes.get("start");
    }

    public Game processAnswer(State state, String answerId) {
        Game current = nodes.get(state.getCurrentNodeId());
        if (current == null || current.isVictory() || current.isDefeat()) {
            return current;
        }

        Answer selected = current.getAnswers().stream()
                .filter(a -> a.getNextNodeId().equals(answerId))
                .findFirst()
                .orElse(null);
        if (selected == null) {
            return null;            //если неверный остаёмся
        }

        Game next = nodes.get(selected.getNextNodeId());
        if (next == null) {
            return null;
        }
        state.setCurrentNodeId(next.getId());
        if (next.isVictory() || next.isDefeat()) {
            state.setGameOver(true);
        }
        return next;
    }

    public Map<String, Game> getNodes() {
        return nodes;
    }
}
