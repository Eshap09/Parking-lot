package org.example;

import org.example.commands.CommandExecuterFactory;
import org.example.mode.FileMode;
import org.example.mode.InteractiveMode;
import org.example.service.ParkingLotService;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        System.out.println("Hello world!");
        final ParkingLotService parkingLotService = new ParkingLotService();
        final CommandExecuterFactory commandExecuterFactory = new CommandExecuterFactory(parkingLotService);

        if(isInteractiveMode(args)){
            new InteractiveMode(commandExecuterFactory).process();
        } else if(isFileInputMode(args)){
            new FileMode(commandExecuterFactory, args[0]).process();
        }
    }

    private static boolean isFileInputMode(final String[] args) {
        return args.length == 1;
    }

    /**
     * Checks whether the program is running using interactive shell mode.
     *
     * @param args Command line arguments.
     * @return Boolean indicating whether in interactive shell mode.
     */
    private static boolean isInteractiveMode(final String[] args) {
        return args.length == 0;
    }
}