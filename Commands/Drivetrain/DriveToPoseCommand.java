package org.firstinspires.ftc.teamcode.Commands.Drivetrain;

import com.acmerobotics.dashboard.config.Config;
import com.arcrobotics.ftclib.command.CommandBase;
import com.arcrobotics.ftclib.controller.PIDController;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Utils.DrivetrainConstants;
import org.firstinspires.ftc.teamcode.Subsystems.Localizer;
import org.firstinspires.ftc.teamcode.Subsystems.Odometry;
import org.firstinspires.ftc.teamcode.Subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.Subsystems.Vision;
import org.opencv.core.Mat;


@Config
public class DriveToPoseCommand extends CommandBase {
    private final Odometry odometry;
    private final Drivetrain drivetrain;
    private ElapsedTime timer = new ElapsedTime();
    private boolean timerStart = true;
    private boolean timerEnd = false;
    private DrivetrainConstants constants = new DrivetrainConstants();
    private boolean isFinished = false;
    public static double  pX = 2.58, dX = 0;
    public static double  pY = 1.2, dY = 0;
    public static double  pH = 0.03;

    private PIDController xController = new PIDController(pX,0, dX);
    private PIDController yController = new PIDController(pY, 0, dY);

    private double xSupplier;
    private double ySupplier;
    private double rxSupplier;


    public DriveToPoseCommand(
            Drivetrain drivetrain,
            Odometry odometry,
            double xSupplier,
            double ySupplier,
            double rxSupplier
    ){

        this.drivetrain = drivetrain;
        this.odometry = odometry;
        this.xSupplier = xSupplier;
        this.ySupplier = ySupplier;
        this.rxSupplier = rxSupplier;

        xController.setPID(pX, 0, dX);
        yController.setPID(pY, 0, dY);

        addRequirements(drivetrain);
    }

    @Override
    public void execute() {

        driveToPoseRobotCentricOdometry(xSupplier, ySupplier, rxSupplier);
        xController.setPID(pX, 0, dX);
        yController.setPID(pY, 0, dY);

        if (Math.abs(xSupplier - odometry.getPose().x) < 0.05 && Math.abs(ySupplier - odometry.getPose().y) < 0.03){
            isFinished = true;
        }
    }

    public void driveToPoseRobotCentricOdometry(double x, double y, double rx){
        double error_x = xController.calculate(odometry.getPose().x,x);
        double error_y = yController.calculate(odometry.getPose().y, y);
        double error_rx = rx - odometry.getPose().h;


        drivetrain.moveRobotRobotCentric(error_x, error_y, error_rx * pH);

        /*
        if (distance < 0.08 && timerStart){
            timer.reset();
            timerStart = false;
            timerEnd = true;
        }
        if (timerEnd){
            if (timer.seconds() < 5){
                isFinished = true;
            }
        }

         */
    }

    @Override
    public void end(boolean interrupted) {
        drivetrain.setMotorsPower(0,0,0,0);
        timerStart = true;
        timerEnd = false;
        timer.reset();
    }

    @Override
    public boolean isFinished() {
        return isFinished;
    }


}
