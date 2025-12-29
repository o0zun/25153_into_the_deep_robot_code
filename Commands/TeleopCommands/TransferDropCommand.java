package org.firstinspires.ftc.teamcode.Commands.TeleopCommands;

import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.command.SequentialCommandGroup;
import com.arcrobotics.ftclib.command.WaitCommand;

import org.firstinspires.ftc.teamcode.Commands.Arm.ArmCommand;
import org.firstinspires.ftc.teamcode.Commands.Grabber.GrabberPositionCommand;
import org.firstinspires.ftc.teamcode.Subsystems.ArmSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.GrabberSubsystem;
import org.firstinspires.ftc.teamcode.Utils.DrivetrainConstants;

public class TransferDropCommand extends SequentialCommandGroup {

    public TransferDropCommand(GrabberSubsystem grabberSubsystem, ArmSubsystem armSubsystem){
        addCommands(
                new InstantCommand(grabberSubsystem::openClaw),
                new WaitCommand(250),
                new GrabberPositionCommand(grabberSubsystem, GrabberPositionCommand.Positions.PICK),
                new InstantCommand(()->{
                    DrivetrainConstants.Max_Auto_Speed_X = 0.6;
                    DrivetrainConstants.Max_Auto_Speed_Y = 0.5;
                    DrivetrainConstants.Max_Auto_Speed_Yaw = 0.3;
                }),
                new ArmCommand(armSubsystem, 0)
        );
        addRequirements( grabberSubsystem, armSubsystem);
    }
}
