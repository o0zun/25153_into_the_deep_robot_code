package org.firstinspires.ftc.teamcode.Commands.TeleopCommands;

import androidx.core.math.MathUtils;

import com.arcrobotics.ftclib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Subsystems.IntakeSubsystem;

import java.util.function.DoubleSupplier;

public class SliderJoystickCommand extends CommandBase {

    private final IntakeSubsystem intake;
    private final DoubleSupplier distanceSupp;
    public SliderJoystickCommand(IntakeSubsystem intake, DoubleSupplier distanceSupp){
        this.intake = intake;
        this.distanceSupp = distanceSupp;

        addRequirements(intake);
    }

    @Override
    public void execute() {
        double power = MathUtils.clamp(distanceSupp.getAsDouble(), -1,1);
        intake.setSliderPower(power);
    }

}
