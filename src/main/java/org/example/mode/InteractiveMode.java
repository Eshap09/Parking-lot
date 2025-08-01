package org.example.mode;

import org.example.commands.CommandExecuterFactory;
import org.example.commands.ExitCommandExecutor;
import org.example.model.Command;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class InteractiveMode extends Mode{
    public InteractiveMode(CommandExecuterFactory commandExecutorFactory) {
        super(commandExecutorFactory);
    }

    @Override
    public void process() throws IOException {
        final BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        while(true){
            final String input  = reader.readLine();
            final Command command = new Command(input);
            processCommand(command);
            if(command.getCommandName().equals(ExitCommandExecutor.COMMAND_NAME)){
                break;
            }
        }
    }
}
