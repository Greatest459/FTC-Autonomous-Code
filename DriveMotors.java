package org.firstinspires.ftc.teamcode.pedro.Mechanisms;

import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.DcMotor;
public class DriveMotors {

    public DcMotor tl;
    public DcMotor tr;
    public DcMotor bl;
    public DcMotor br;

    public void init(HardwareMap hwMap) {

        //My motor tings
        tl = hwMap.get(DcMotor.class, "0");
        tr = hwMap.get(DcMotor.class, "2");
        bl = hwMap.get(DcMotor.class, "1");
        br = hwMap.get(DcMotor.class, "3");


        tl.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        tr.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        bl.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        br.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);


        tr.setDirection(DcMotorSimple.Direction.REVERSE);
        bl.setDirection(DcMotorSimple.Direction.REVERSE);
    }

    public void setMotorSpeed(double speed) {

        tl.setPower(speed);
        tr.setPower(speed);
        bl.setPower(speed);
        br.setPower(speed);

    }

    public void driveFowardForFixedTime(long time) {
        setMotorSpeed(1.0);
        try {
            Thread.sleep(time);
        }
        catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        setMotorSpeed(0);
    }

    public void driveFowardForFixedTime(long time, double motorSpeed) {
        setMotorSpeed(1.0);
        try {
            Thread.sleep(time);
        }
        catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        setMotorSpeed(0);
    }

}


/*
3---1
2---0
 */