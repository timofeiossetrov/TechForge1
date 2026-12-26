package com.techforge.behavioral.command;

public interface OrderCommand {

    String name();

    void execute();

    void undo();
}
