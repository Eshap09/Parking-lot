package org.example.mode;

import org.example.commands.CommandExecuterFactory;
import org.example.model.Command;

import java.io.*;
import java.nio.Buffer;

public class FileMode extends Mode{
    private String fileName;
    public FileMode(final CommandExecuterFactory commandExecuterFactory, final String fileName) {
        super(commandExecuterFactory);
        this.fileName = fileName;
    }

    @Override
    public void process() throws IOException {
        final File file = new File(fileName);
        final BufferedReader reader;
        try{
            reader = new BufferedReader(new FileReader(file));
        } catch (FileNotFoundException e){
            return;
        }
        String input = reader.readLine();
        while(input!=null){
            final Command command =  new Command(input);
            processCommand(command);
            input = reader.readLine();
        }
    }
}
