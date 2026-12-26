package com.techforge.behavioral.command;

import com.techforge.behavioral.state.OrderState;
import com.techforge.order.Order;

public abstract class StateChangingCommand implements OrderCommand {

    protected final Order order;
    private OrderState previous;

    protected StateChangingCommand(Order order) {
        this.order = order;
    }

    @Override
    public void execute() {
        OrderState before = order.state();
        perform();
        previous = before;
    }

    @Override
    public void undo() {
        if (previous == null) {
            throw new IllegalStateException("Команда ещё не выполнялась: " + name());
        }
        order.changeState(previous);
        previous = null;
    }

    protected abstract void perform();
}
