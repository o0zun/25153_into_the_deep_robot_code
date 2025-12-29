package org.firstinspires.ftc.teamcode.Commands.Arm;

import com.arcrobotics.ftclib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Subsystems.ArmSubsystem;

import java.sql.SQLOutput;

public class ArmCommand extends CommandBase {

    private ArmSubsystem arm;
    private int m_setpoint;
    private boolean isFinished = false;

    public ArmCommand(ArmSubsystem arm, int setpoint){
        m_setpoint = setpoint;
        this.arm = arm;

        addRequirements(arm);

    }

    @Override
    public void execute() {
        arm.setArmPosition(m_setpoint);

        double error = Math.abs(m_setpoint-arm.getArmPosition());
        isFinished = error < 30;
    }


    @Override
    public boolean isFinished() {
        return isFinished;
    }
}
