
import java.util.Stack;

/**
 * Caretaker — manages the history of saved Mementos.
 * Does not know anything about the internal state stored in each Memento.
 * Only pushes and pops snapshots; never reads their content.
 */
public class History {

    private final Stack<TextMemento> history;

    public History() {
        this.history = new Stack<>();
    }

    public void push(TextMemento memento) {
        history.push(memento);
    }

    public TextMemento pop() {
        if (history.isEmpty()) {
            return null;
        }
        return history.pop();
    }

    public boolean hasHistory() {
        return !history.isEmpty();
    }

    public int size() {
        return history.size();
    }
}
