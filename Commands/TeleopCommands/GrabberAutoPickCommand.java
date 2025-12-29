package org.firstinspires.ftc.teamcode.Commands.TeleopCommands;

import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.command.SequentialCommandGroup;
import com.arcrobotics.ftclib.command.WaitCommand;

import org.firstinspires.ftc.teamcode.Commands.Arm.ArmCommand;
import org.firstinspires.ftc.teamcode.Subsystems.ArmSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.GrabberSubsystem;

public class GrabberAutoPickCommand extends SequentialCommandGroup {
    public GrabberAutoPickCommand(GrabberSubsystem grabber, ArmSubsystem arm){
        addCommands(
                new InstantCommand(grabber::closeClaw),
                new WaitCommand(500),
                new ArmCommand(arm, 350)
        );

        addRequirements(grabber, arm);
    }
}
