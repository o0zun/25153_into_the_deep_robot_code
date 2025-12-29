package org.firstinspires.ftc.teamcode.Commands.Intake;

import androidx.core.math.MathUtils;

import com.arcrobotics.ftclib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Subsystems.ArmSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.IntakeSubsystem;

import java.sql.SQLOutput;

public class IntakeSliderCommand extends CommandBase {

    private IntakeSubsystem intakeSubsystem;
    private int m_setpoint;
    private boolean isFinished = false;

    public IntakeSliderCommand(IntakeSubsystem intakeSubsystem, int setpoint){
        m_setpoint = MathUtils.clamp(setpoint, 0,2000);
        this.intakeSubsystem = intakeSubsystem;

        addRequirements(intakeSubsystem);

    }

    @Override
    public void execute() {

        intakeSubsystem.setSliderPosition(m_setpoint);

        double error = Math.abs(m_setpoint-intakeSubsystem.getSliderPosition());
        isFinished = error < 20;
    }

    @Override
    public void end(boolean interrupted) {
        intakeSubsystem.setSliderPower(0);
    }

    @Override
    public boolean isFinished() {
        return isFinished;
    }
}
