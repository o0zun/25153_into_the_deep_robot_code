package org.firstinspires.ftc.teamcode.Commands.Intake;

import com.arcrobotics.ftclib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Subsystems.IntakeSubsystem;

public class IntakeGrabberCommand extends CommandBase {

    public enum Positions{

        PICK,
        DROP,
        TRANSFER,
        START,
        PREPICK
    }
    private Positions position;
    private IntakeSubsystem intakeSubsystem;
    private double extensionRotatorPos = 0, hookRotatorPos = 0, clawRotatorPos = 0, clawPos = 0;
    public IntakeGrabberCommand(IntakeSubsystem intakeSubsystem, Positions position){
        this.intakeSubsystem = intakeSubsystem;
        this.position = position;
        addRequirements(intakeSubsystem);
    }
    @Override
    public void initialize() {
        switch (position){
            case PICK:
                extensionRotatorPos = 0.25;
                hookRotatorPos = 0.05;
                clawRotatorPos = 0.1;
                clawPos = 1;
                break;
            case DROP:
                extensionRotatorPos = 0.7;
                hookRotatorPos = 0.38;
                clawRotatorPos = 0.1;
                clawPos = 0;
                break;
            case TRANSFER:
                extensionRotatorPos = 0.35;
                hookRotatorPos = 0.8;
                clawRotatorPos = 0.8;
                clawPos = 0.5;
                break;
            case START:
                extensionRotatorPos = 0.25;
                hookRotatorPos = 0.8;
                clawRotatorPos = 0.1;
                clawPos = 0.5;
                break;
            case PREPICK:
                extensionRotatorPos=0.25;
                hookRotatorPos=0.3;
                clawRotatorPos=0.1;
                clawPos = 0.5;
            default:

        }
        intakeSubsystem.setGrabberPosition(extensionRotatorPos, hookRotatorPos, clawRotatorPos, clawPos);
    }

    @Override
    public boolean isFinished() {
        return true;
    }
}
