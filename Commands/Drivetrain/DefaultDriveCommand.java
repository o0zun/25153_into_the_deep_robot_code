package org.firstinspires.ftc.teamcode.Commands.Drivetrain;

import com.arcrobotics.ftclib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Subsystems.Drivetrain;

import java.util.function.DoubleSupplier;

public class DefaultDriveCommand extends CommandBase {
    private final Drivetrain drivetrain;

    private final DoubleSupplier xSupplier;
    private final DoubleSupplier ySupplier;
    private final DoubleSupplier angularSupplier;

    public DefaultDriveCommand(
            Drivetrain drivetrain,
            DoubleSupplier xSupplier,
            DoubleSupplier ySupplier,
            DoubleSupplier angularSupplier
    ){
        this.drivetrain = drivetrain;

        this.xSupplier = xSupplier;
        this.ySupplier = ySupplier;
        this.angularSupplier = angularSupplier;

        addRequirements(drivetrain);
    }


    @Override
    public void execute() {
        drivetrain.moveRobot(
                xSupplier.getAsDouble(),
                ySupplier.getAsDouble(),
                angularSupplier.getAsDouble(),
                drivetrain.getBotHeading()
        );
    }


}
