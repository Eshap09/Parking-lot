package org.example.commands;

import org.example.model.Command;
import org.example.service.ParkingLotService;

public abstract class CommandExecuter {
    protected ParkingLotService parkingLotService;

    public CommandExecuter(final ParkingLotService parkingLotService){
        this.parkingLotService = parkingLotService;
    }

    public abstract boolean validate(Command command);

    public abstract void execute(Command command);
}
