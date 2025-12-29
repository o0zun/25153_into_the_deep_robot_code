package org.firstinspires.ftc.teamcode.Subsystems;

import androidx.core.math.MathUtils;

import com.acmerobotics.dashboard.config.Config;
import com.arcrobotics.ftclib.command.SubsystemBase;
import com.arcrobotics.ftclib.controller.PIDController;
import com.arcrobotics.ftclib.controller.wpilibcontroller.ElevatorFeedforward;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Utils.Utilities;

@Config
public class ArmSubsystem extends SubsystemBase {

    private DcMotor armMotor;
    private DcMotor armMotor2;
    private DigitalChannel digitalChannel;
    private int target=0;
    private Telemetry telemetry;


    public static double kP=0.005, kI=0, kD=0; //0.0003;
    public static double maxSpeed = 1;
    public static double kg=1.2, kv=0.7;
    private PIDController armPid;
    public static double sifir = 0, besyuz = 500, bin = 1000, binbesyuz = 1500;

    public ArmSubsystem(HardwareMap hardwareMap, Telemetry telemetry){
        armMotor = hardwareMap.get(DcMotor.class, "armMotor");
        armMotor2 = hardwareMap.get(DcMotor.class, "armMotor2");

        digitalChannel = hardwareMap.get(DigitalChannel.class, "armSwitch");
        digitalChannel.setMode(DigitalChannel.Mode.INPUT);


        Utilities.resetMotorEncoders(armMotor, false);
        armMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        armMotor2.setDirection(DcMotorSimple.Direction.REVERSE);

        armPid = new PIDController(kP, kI, kD);
        armPid.setPID(kP,kI,kD);

        this.telemetry = telemetry;

    }

    @Override
    public void periodic() {
        armPid.setPID(kP,kI,kD);

        if (digitalChannel.getState() && armMotor.getCurrentPosition() != 0){
            Utilities.resetMotorEncoders(armMotor,false);
            armMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        }



        double valPID = MathUtils.clamp(armPid.calculate(getArmPosition(), target),-maxSpeed,maxSpeed);
        setArmPower(valPID);
        telemetry.addData("Arm Pid Value", valPID);
        telemetry.addData("Arm Position", getArmPosition());
        telemetry.addData("0", sifir);
        telemetry.addData("500", besyuz);
        telemetry.addData("1000", bin);
        telemetry.addData("1500", binbesyuz);
        telemetry.update();

    }

    public void setArmPower(double power){
        armMotor.setPower(power);
        armMotor2.setPower(power);
    }
    public void setArmPosition(int distance){
        target = distance;
    }

    public double getArmPosition(){
        double armPosition = armMotor.getCurrentPosition();
        telemetry.addData("Limit Switch", digitalChannel.getState());
        telemetry.update();
        return armPosition;
    }


    public void stop(){
        armMotor.setPower(0);
    }


}
