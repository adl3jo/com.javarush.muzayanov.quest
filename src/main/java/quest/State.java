package quest;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class State implements Serializable {
    private static final long serialVersionUID = 1L;

    private String currentNodeId;
    private boolean gameOver;

    public State(String startNodeId) {
        this.currentNodeId = startNodeId;
        this.gameOver = false;
    }
}
