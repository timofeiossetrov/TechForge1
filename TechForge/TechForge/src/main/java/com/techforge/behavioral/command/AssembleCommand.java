package com.techforge.behavioral.command;

import com.techforge.behavioral.template.AssemblyProcess;
import com.techforge.order.Order;
import java.util.List;

public class AssembleCommand extends StateChangingCommand {

    private final AssemblyProcess process;
    private List<String> report = List.of();

    public AssembleCommand(Order order, AssemblyProcess process) {
        super(order);
        this.process = process;
    }

    @Override
    public String name() {
        return "Сборка заказа №" + order.number();
    }

    @Override
    protected void perform() {
        order.assemble();
        report = process.run(order.computer());
    }

    @Override
    public void undo() {
        super.undo();
        report = List.of();
    }

    public List<String> report() {
        return report;
    }
}
