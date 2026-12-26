package com.techforge.behavioral.command;

import java.util.ArrayDeque;
import java.util.Deque;

public class OrderProcessor {

    private final Deque<OrderCommand> history = new ArrayDeque<>();

    public void execute(OrderCommand command) {
        command.execute();
        history.push(command);
    }

    public boolean undoLast() {
        if (history.isEmpty()) {
            return false;
        }
        history.pop().undo();
        return true;
    }

    public int historySize() {
        return history.size();
    }
}
