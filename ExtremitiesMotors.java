package org.firstinspires.ftc.teamcode.pedro.Mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class ExtremitiesMotors {

    //flywheel
    public DcMotorEx shooterOne;
    public DcMotorEx shooterTwo;
    public DcMotor transfer;
    public DcMotor intake;

    public void init(HardwareMap hwMap) { //you can set up different motors
        shooterOne = hwMap.get(DcMotorEx.class, "shooter1");
        shooterOne.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        shooterTwo = hwMap.get(DcMotorEx.class, "shooter2");
        shooterTwo.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        shooterTwo.setDirection(DcMotorSimple.Direction.REVERSE);

        shooterOne.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.FLOAT);
        shooterTwo.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.FLOAT);

        transfer = hwMap.get(DcMotor.class, "transfer");
        transfer.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        intake = hwMap.get(DcMotor.class, "intake");
        intake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
    }

    public void setIntakeSpeed(double speed) {
        intake.setPower(speed);
    }

    public void setShooterSpeed(double speed) {
        shooterOne.setPower(speed);
        shooterTwo.setPower(speed);
    }

    public void setTransferSpeed(double speed) {
        transfer.setPower(speed);
    }
}
