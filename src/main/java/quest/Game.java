package quest;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Game implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;
    private String description;
    private List<Answer> answers;
    private boolean victory;
    private boolean defeat;

}