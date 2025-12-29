package org.firstinspires.ftc.teamcode.Commands.TeleopCommands;

import com.arcrobotics.ftclib.command.SequentialCommandGroup;

import org.firstinspires.ftc.teamcode.Commands.Arm.ArmCommand;
import org.firstinspires.ftc.teamcode.Commands.Grabber.GrabberPositionCommand;
import org.firstinspires.ftc.teamcode.Subsystems.ArmSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.GrabberSubsystem;

public class GrabberAutoPlaceCommand extends SequentialCommandGroup {
    public GrabberAutoPlaceCommand(GrabberSubsystem grabber, ArmSubsystem arm){
        addCommands(
                new ArmCommand(arm, 0),
                new GrabberPositionCommand(grabber, GrabberPositionCommand.Positions.HIGH_BAR)

        );

        addRequirements(arm, grabber);
    }
}
