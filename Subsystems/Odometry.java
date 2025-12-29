package org.firstinspires.ftc.teamcode.Subsystems;


import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.arcrobotics.ftclib.command.SubsystemBase;
import com.qualcomm.hardware.sparkfun.SparkFunOTOS;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

@Config
public class Odometry extends SubsystemBase {

    public SparkFunOTOS odometry;
    Telemetry telemetry;
    private ElapsedTime time;

    public static double angularScalar = 1.0, linearScalar = 1.026;
    public static double xPosOffset = 0.064, yPosOffset = -0.160, headingOffset = 0;
    private long lastTime = 0, currentTime = 0, loopDuration = 0;
    public static double artibir = 1, eksibir = -1;

    public Odometry(HardwareMap hardwareMap, Telemetry telemetry){
        time = new ElapsedTime();
        time.reset();
        odometry = hardwareMap.get(SparkFunOTOS.class, "otos");
        this.telemetry = telemetry;
        configureOdometry();
    }
    public void configureOdometry(){
        odometry.setLinearUnit(DistanceUnit.METER);
        odometry.setAngularUnit(AngleUnit.DEGREES);

        SparkFunOTOS.Pose2D offset = new SparkFunOTOS.Pose2D(xPosOffset,yPosOffset,headingOffset);
        odometry.setOffset(offset);

        odometry.setLinearScalar(linearScalar);
        odometry.setAngularScalar(angularScalar);

        odometry.calibrateImu();
        odometry.resetTracking();

        telemetry.addLine("OTOS configured! Press start to get position data!");
        telemetry.update();
    }


    @Override
    public void periodic() {

        telemetry.addData("X pos",odometry.getPosition().x);
        telemetry.addData("Y Pos", odometry.getPosition().y);
        telemetry.addData("Odometry Heading", odometry.getPosition().h);
        telemetry.addData("-1",eksibir);
        telemetry.addData("+1", artibir);
        telemetry.update();
        currentTime = time.nanoseconds();
        loopDuration = (currentTime - lastTime) / 1000000;
        lastTime = currentTime;
        telemetry.addData("loop time", loopDuration);
        telemetry.update();
    }



    public void telemetry(){
        telemetry.addData("X Coordinate (Meters)", getPose().x);
        telemetry.addData("Y Coordinate (Meters)", getPose().y);
        telemetry.addData("Heading (Angle)", getPose().h);
        telemetry.addData("Linear Scalar", odometry.getLinearScalar());
        telemetry.addData("Angular Scalar" , odometry.getAngularScalar());
        telemetry.addData("Linear Unit", odometry.getLinearUnit());
        telemetry.addData("X Offsest", odometry.getOffset().x);
        telemetry.update();

    }
    public SparkFunOTOS.Pose2D getPose(){
        return odometry.getPosition();
    }
    public void setPose(SparkFunOTOS.Pose2D pose2D){
        odometry.setPosition(pose2D);
    }
    public void setPoseXYH(double x, double y, double h){
        SparkFunOTOS.Pose2D pose2D = new SparkFunOTOS.Pose2D(x,y,h);
        odometry.setPosition(pose2D);
    }
    public void reset(){
        setPoseXYH(0,0,0);
    }

}
