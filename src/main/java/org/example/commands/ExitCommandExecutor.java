package org.example.commands;

import org.example.model.Command;
import org.example.service.ParkingLotService;

public class ExitCommandExecutor extends CommandExecuter {
    public static String COMMAND_NAME = "exit";

    public ExitCommandExecutor(ParkingLotService parkingLotService) {
        super(parkingLotService);
    }


    @Override
    public boolean validate(Command command) {
        return command.getParams().isEmpty();
    }

    @Override
    public void execute(Command command) {
        System.out.println("Seva Samapt");
    }
}