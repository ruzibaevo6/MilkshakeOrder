import java.util.Stack;

public class CommandHistory {
    private final Stack<Command> done = new Stack<>();

    // if execute() fails, for example a topping rule, then the command is not saved
    public void run(Command command) {
        command.execute();
        done.push(command);
    }

    // returns false when there is nothing to undo
    public boolean undoLast() {
        if (done.isEmpty()) {
            return false;
        }
        done.pop().undo();
        return true;
    }

    public void clear() {
        done.clear();
    }
}
