package org.firstinspires.ftc.teamcode.Subsystems;

import android.util.Range;

import androidx.core.math.MathUtils;

import com.acmerobotics.dashboard.config.Config;
import com.arcrobotics.ftclib.command.SubsystemBase;
import com.arcrobotics.ftclib.controller.PIDController;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Utils.Utilities;

@Config
public class IntakeSubsystem extends SubsystemBase {
    private Servo extensionRotator;
    private Servo hookRotator;
    private Servo clawRotator;
    private Servo claw;
    private DcMotor intakeSlider;

    public int sliderPosition = 0;
    private DigitalChannel digitalChannel;
    public static double p = 0.0038, i = 0, d = 0.0001;
    private PIDController pidController;
    private Telemetry telemetry;
    public int target = 0;


    public IntakeSubsystem(HardwareMap hardwareMap, Telemetry telemetry){
        extensionRotator = hardwareMap.get(Servo.class, "extensionRotator");
        hookRotator = hardwareMap.get(Servo.class, "hookRotatora");
        clawRotator = hardwareMap.get(Servo.class, "clawRotatora");
        claw = hardwareMap.get(Servo.class, "claw");
        intakeSlider = hardwareMap.get(DcMotor.class, "intakeSlider");

        digitalChannel = hardwareMap.get(DigitalChannel.class, "intakeLimitSwitch");
        digitalChannel.setMode(DigitalChannel.Mode.INPUT);

        Utilities.resetMotorEncoders(intakeSlider, false);
        intakeSlider.setDirection(DcMotorSimple.Direction.REVERSE);
        intakeSlider.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        pidController = new PIDController(p, i, d);

        this.telemetry = telemetry;
    }

    @Override
    public void periodic() {
        if (digitalChannel.getState() && sliderPosition != 0){
            Utilities.resetMotorEncoders(intakeSlider, false);
            intakeSlider.setDirection(DcMotorSimple.Direction.REVERSE);
        }


        sliderPosition = getSliderPosition();
        telemetry.addData("Slider Position", getSliderPosition());
        telemetry.addData("Slider Limit Switch", digitalChannel.getState());
        pidController.setPID(p,i,d);
        //double valPID = MathUtils.clamp(pidController.calculate(getSliderPosition(), target),-1.0,1.0);
        //setSliderPower(valPID);

    }
    //----------Arm Methods----------\\
    public int getSliderPosition(){
        return intakeSlider.getCurrentPosition();
    }
    public void setSliderPower(double power){
        if (getSliderPosition() >= 2000){
            power = MathUtils.clamp(power, -1,0);
        } else if (getSliderPosition() <= 10) {
            power = MathUtils.clamp(power, 0,1);
        }

        intakeSlider.setPower(power);
    }
    public void resetSliderEncoder(){
        Utilities.resetMotorEncoders(intakeSlider, false);
        intakeSlider.setDirection(DcMotorSimple.Direction.REVERSE);
        intakeSlider.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }
    public void setSliderPosition(int distance){
        double valPID = MathUtils.clamp(pidController.calculate(getSliderPosition(), distance),-1.0,1.0);
        setSliderPower(valPID);
    }


    //----------Grabber Methods----------\\
    public void setGrabberPosition(double extensionRotator, double hookRotator, double clawRotator, double claw){
        setExtensionRotator(extensionRotator);
        setHookRotator(hookRotator);
        setClawRotator(clawRotator);
        setClaw(claw);
    }
    public void openClaw(){
        claw.setPosition(0);
    }
    public void closeClaw(){
        claw.setPosition(1);
    }
    public void setExtensionRotator(double position){
        extensionRotator.setPosition(position);
    }
    public void setHookRotator(double position){
        hookRotator.setPosition(position);
    }
    public void setClawRotator(double position){
        clawRotator.setPosition(position);
    }
    public void setClaw(double position){
        claw.setPosition(position);
    }
}
