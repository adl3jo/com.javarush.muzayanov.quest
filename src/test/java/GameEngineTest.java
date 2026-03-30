
import engine.GameEngine;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import quest.Game;
import quest.State;

import static org.junit.jupiter.api.Assertions.*;

class GameEngineTest {
    private GameEngine engine;

    @BeforeEach
    void setUp() {
        engine = new GameEngine();
    }

    @Test
    void testStartNode() {
        Game start = engine.getStartNode();
        assertNotNull(start);
        assertEquals("start", start.getId());
        assertFalse(start.isVictory());
        assertFalse(start.isDefeat());
        assertEquals(2, start.getAnswers().size());
    }

    @Test
    void testProcessAnswerToFire() {
        State state = new State("start");
        Game next = engine.processAnswer(state, "camp");
        assertNotNull(next);
        assertEquals("camp", next.getId());
        assertEquals("camp", state.getCurrentNodeId());
        assertFalse(state.isGameOver());
    }

    @Test
    void testProcessAnswerToPoisonLeadsToDefeat() {
        State state = new State("camp");
        Game next = engine.processAnswer(state, "fight");
        assertNotNull(next);
        assertTrue(next.isDefeat());
        assertTrue(state.isGameOver());
    }

    @Test
    void testProcessAnswerToPathLeadsToVictory() {
        State state = new State("camp");
        Game next = engine.processAnswer(state, "map");
        assertNotNull(next);
        assertTrue(next.isVictory());
        assertTrue(state.isGameOver());
    }

    @Test
    void testProcessAnswerToWaitLeadsToDefeat() {
        State state = new State("start");
        Game next = engine.processAnswer(state, "forest");
        assertNotNull(next);
        assertTrue(next.isDefeat());
        assertTrue(state.isGameOver());
    }

    @Test
    void testInvalidAnswerDoesNotChangeState() {
        State state = new State("start");
        Game next = engine.processAnswer(state, "invalid");
        assertNull(next);
        assertEquals("start", state.getCurrentNodeId());
        assertFalse(state.isGameOver());
    }
}
