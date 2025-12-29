package org.firstinspires.ftc.teamcode.Commands.Grabber;

import com.arcrobotics.ftclib.command.CommandBase;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.SwitchableLight;

import org.firstinspires.ftc.teamcode.Subsystems.GrabberSubsystem;

public class GrabberPositionCommand extends CommandBase {

    public enum Positions{
        PICK,
        HIGH_BAR,
        BASKET,
        PREBASKET,
        TRANSFER

    }
    private double grabberRotatorPos = 0.72, hookRotatorPos = 0.36, clawRotatorPos = 0.8;
    private GrabberSubsystem grabberSubsystem;
    private Positions positions;

    public GrabberPositionCommand(GrabberSubsystem grabberSubsystem, Positions positions) {
        this.grabberSubsystem = grabberSubsystem;
        this.positions = positions;
        addRequirements(grabberSubsystem);
    }
    @Override
    public void initialize() {

        switch (positions){
            case PICK:
                grabberRotatorPos = 0.83;;
                hookRotatorPos = 0.35;//0.27;
                clawRotatorPos = 0.7;//0.55;
                break;
            case HIGH_BAR:
                grabberRotatorPos = 0.38;
                hookRotatorPos = 0.49;
                clawRotatorPos = 1;
                break;
            case BASKET:
                grabberRotatorPos = 0.38;
                hookRotatorPos = 0.6;
                clawRotatorPos = 1;
                break;
            case TRANSFER:
                grabberRotatorPos = 0.13;
                hookRotatorPos = 0.68;
                clawRotatorPos = 0.7;
                break;
            case PREBASKET:
                grabberRotatorPos = 0.95;
                hookRotatorPos = 0.27;
                clawRotatorPos = 0.55;
                break;


        }
        grabberSubsystem.setGrabberPosition(grabberRotatorPos, hookRotatorPos, clawRotatorPos);

    }

    @Override
    public boolean isFinished() {
        return true;
    }
}
