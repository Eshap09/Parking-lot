package org.example.mode;

import org.example.commands.CommandExecuter;
import org.example.commands.CommandExecuterFactory;
import org.example.model.Command;

import java.io.IOException;

public abstract class Mode {
    private CommandExecuterFactory commandExecuterFactory;
    public Mode(final CommandExecuterFactory commandExecutorFactory){
        this.commandExecuterFactory = commandExecutorFactory;
    }

    protected void processCommand(final Command command){
        final CommandExecuter commandExecutor = commandExecuterFactory.getCommandExecuter(command);
        if(commandExecutor.validate(command)){
            commandExecutor.execute(command);
        }
        else {
//            throw new InvalidCommandException();
        }
    }

    public abstract void process() throws IOException;
}
