package org.firstinspires.ftc.teamcode.pedro.Mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class ExtremitiesMotors {

    private DcMotor intakeMotor;
    private DcMotor shooterMotor;

    public void init(HardwareMap hwMap) {
        intakeMotor = hwMap.get(DcMotor.class, "intake");
        shooterMotor = hwMap.get(DcMotor.class, "shooter");

        intakeMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        shooterMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    public void spinIntake(float rightTrigger) {
        intakeMotor.setPower(rightTrigger);
    }

    public void spinShooter(float leftTrigger) {
        shooterMotor.setPower(leftTrigger);
    }
}

//leftT >= 0.7