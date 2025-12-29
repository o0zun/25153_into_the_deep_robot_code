package org.firstinspires.ftc.teamcode.Op_Modes.Test;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Commands.Arm.ArmCommand;
import org.firstinspires.ftc.teamcode.Commands.Intake.IntakeSliderCommand;
import org.firstinspires.ftc.teamcode.Subsystems.ArmSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.IntakeSubsystem;

@TeleOp
public class SliderArmTest extends CommandOpMode {

    private GamepadEx gamepadEx;
    private IntakeSubsystem intakeSubsystem;
    private ArmSubsystem armSubsystem;
    @Override
    public void initialize() {
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
        gamepadEx = new GamepadEx(gamepad1);
        armSubsystem = new ArmSubsystem(hardwareMap, telemetry);
        intakeSubsystem = new IntakeSubsystem(hardwareMap, telemetry);

        // Arm
        gamepadEx.getGamepadButton(GamepadKeys.Button.A)
                .whenPressed(new ArmCommand(armSubsystem, 0));
        gamepadEx.getGamepadButton(GamepadKeys.Button.B)
                .whenPressed(new ArmCommand(armSubsystem, 500));
        gamepadEx.getGamepadButton(GamepadKeys.Button.Y)
                .whenPressed(new ArmCommand(armSubsystem, 1000));
        gamepadEx.getGamepadButton(GamepadKeys.Button.X)
                .whenPressed(new ArmCommand(armSubsystem, 1500));

        // Slider
        gamepadEx.getGamepadButton(GamepadKeys.Button.DPAD_DOWN)
                .whenPressed(new IntakeSliderCommand(intakeSubsystem, 0));
        gamepadEx.getGamepadButton(GamepadKeys.Button.DPAD_RIGHT)
                .whenPressed(new IntakeSliderCommand(intakeSubsystem, 500));
        gamepadEx.getGamepadButton(GamepadKeys.Button.DPAD_UP)
                .whenPressed(new IntakeSliderCommand(intakeSubsystem, 1000));
        gamepadEx.getGamepadButton(GamepadKeys.Button.DPAD_LEFT)
                .whenPressed(new IntakeSliderCommand(intakeSubsystem, 1500));

        register(armSubsystem, intakeSubsystem);
    }
}
