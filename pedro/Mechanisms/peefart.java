package org.firstinspires.ftc.teamcode.pedro.Mechanisms;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@TeleOp(group = "Manual", name = "PFTEST")
public class peefart extends LinearOpMode {

    //power = (kv * target velocity)+kp(target velocity - current velocity)

    // double error = targetVelocity - currentVelocity;
    // double feedForward = kv * targetVelocity;
    // double proportional = kp * error;
    // power = feedForward + proportional;

    double kv = 0.0001; //kv = feedforward
    double kp = 0.0001;
    double targetVelocity = 0.6;

    private DcMotorEx shooter1 = null;
    private DcMotorEx shooter2 = null;
    private DcMotor transfer = null;

    public void runOpMode() {

        shooter1 = hardwareMap.get(DcMotorEx.class, "shooter1");
        shooter2 = hardwareMap.get(DcMotorEx.class, "shooter2");
        transfer = hardwareMap.get(DcMotorEx.class, "transfer");
        shooter2.setDirection(DcMotorSimple.Direction.REVERSE);
        shooter1.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        shooter2.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        shooter1.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.FLOAT);
        shooter2.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.FLOAT);


        waitForStart();
        while (opModeIsActive()) {
            double shooter1velocity = shooter1.getVelocity();
            // error = targetVelocity-shooter1velocity;

            double error = targetVelocity - shooter1velocity;
            double feedForward = kv * targetVelocity;
            double proportional = kp * error;
            double power = feedForward + proportional;

            shooter1.setPower(power);
            shooter2.setPower(power);

            if (gamepad1.dpad_up) {
                kp += 0.0001;
            }
            if (gamepad1.dpad_right) {
                kp += 0.001;
            }
            if (gamepad1.dpad_down) {
               kp += 0.01;
            }
            if (gamepad1.dpad_left) {
                kp += 0.1;
            }
            if (gamepad1.back) {
                kp -= 0.05;
            }
            if (gamepad1.start) {
                kv -= 0.05;
            }
            if (gamepad1.y) {
                kv += 0.0001;
            }
            if (gamepad1.b) {
                kv += 0.001;
            }
            if (gamepad1.a){
                kv += 0.01;
            }
            if (gamepad1.x){
                kv += 0.1;
            }

            transfer.setPower(gamepad1.left_stick_y);

            telemetry.addData("error",error);
            telemetry.addData("power", power);
            telemetry.addData("proportional", proportional);
            telemetry.addData("feedforward", feedForward);
            telemetry.update();

            if (gamepad1.backWasPressed()) {
                kv -= 0.1;
                kp -= 0.1;
            }
        }
    }
}
