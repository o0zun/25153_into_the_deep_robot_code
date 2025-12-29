package org.firstinspires.ftc.teamcode.Utils;

import com.qualcomm.robotcore.hardware.DcMotor;

public class Utilities {
    /**
     * @param encoder true: RUN_USING_ENCODER, false: RUN_WITHOUT_ENCODER
     */
    public static void resetMotorEncoders(DcMotor motor, boolean encoder){
        motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        if (encoder){
            motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        } else {
            motor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        }
    }

}