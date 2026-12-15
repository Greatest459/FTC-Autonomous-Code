package org.firstinspires.ftc.teamcode.pedro.Mechanisms;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

import java.time.LocalTime;

@TeleOp
public class PF extends OpMode {

    int F = 32767 / 2800;
    double P = F * 0.1;

    // motor power = (kv * target velo) + kp(target velo - current velo)
    private ExtremitiesMotors extremitiesMotors = new ExtremitiesMotors();

    // private double calculateTargetVelocity();


    public void init() {
        extremitiesMotors.init(hardwareMap);
    }

    double elapsedTime = 0;
    double previousTime = System.nanoTime();
    double deltaTime;
    public void loop() {
        double currentVelocity = extremitiesMotors.shooterOne.getVelocity();

        double targetVelocity = gamepad1.right_trigger;
        double TPS = gamepad1.right_trigger * ((6000/60) * extremitiesMotors.shooterOne.getMotorType().getTicksPerRev());


        double shootingPower = (F * 0.1);

        telemetry.addData("tick", 123124);

        deltaTime = System.nanoTime() - previousTime;
        previousTime = System.nanoTime();
        elapsedTime += deltaTime;
    }
}
