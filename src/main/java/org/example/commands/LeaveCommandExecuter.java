package org.example.commands;

import org.example.model.Command;
import org.example.service.ParkingLotService;
import org.example.validator.IntegerValidator;

import java.util.List;

public class LeaveCommandExecuter extends CommandExecuter{
    public static String COMMAND_NAME = "leave";
    public LeaveCommandExecuter(ParkingLotService parkingLotService) {
        super(parkingLotService);
    }

    @Override
    public boolean validate(Command command) {
        final List<String> params = command.getParams();
        if (params.size() != 1) {
            return false;
        }
        return IntegerValidator.isInteger(params.get(0));
    }

    @Override
    public void execute(Command command) {
        final int slotNum = Integer.parseInt(command.getParams().get(0));
        parkingLotService.makeSlotFree(slotNum);
        System.out.println("Slot number " + slotNum + " is free");
    }
}
