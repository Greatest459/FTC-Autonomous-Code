package org.firstinspires.ftc.teamcode.pedro;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.pedro.Mechanisms.DriveMotors;
import org.firstinspires.ftc.teamcode.pedro.Mechanisms.ExtremitiesMotors;

@TeleOp
public class MainManual extends LinearOpMode {
    public DriveMotors driveMotors = new DriveMotors();
    public ExtremitiesMotors extremitiesMotors = new ExtremitiesMotors();

    double kf = 0.484; //kv = feedforward
    double kp = 0.0007; //nayefb@nycstudents.net
    double targetVelocity = 1140;

    boolean islockedout = false;
    boolean shooteron = false;
    boolean leftTriggerToggle = false;
    boolean transferToggle = false;

    @Override
    public void runOpMode() throws InterruptedException {

        driveMotors.init(hardwareMap);
        extremitiesMotors.init(hardwareMap);

        // Retrieve the IMU from the hardware map
        IMU imu = hardwareMap.get(IMU.class, "imu");
        IMU.Parameters parameters = new IMU.Parameters(new RevHubOrientationOnRobot( // IMPORTANT: EDIT THESE CONFIGS
                RevHubOrientationOnRobot.LogoFacingDirection.RIGHT,
                RevHubOrientationOnRobot.UsbFacingDirection.BACKWARD));
        imu.initialize(parameters);

        waitForStart();

        if (isStopRequested()) return;

        while (opModeIsActive()) {

            boolean currentbuttonstate = gamepad1.a;
            double shooter2velocity = extremitiesMotors.shooterTwo.getVelocity();
            // error = targetVelocity-shooter1velocity;

            double error = targetVelocity - shooter2velocity;
            // double feedForward = kv * targetVelocity;
            double power = (error*kp)+kf;

            if (gamepad1.a && !transferToggle) { // transfer control
                extremitiesMotors.setTransferSpeed(0.8);
                transferToggle = true;
            }
            else if (gamepad1.a && transferToggle) {
                extremitiesMotors.setTransferSpeed(0);
                transferToggle = false;
            }

            if (gamepad1.left_trigger_pressed && !leftTriggerToggle) { // intake control
                extremitiesMotors.setIntakeSpeed(0.8);
                leftTriggerToggle = true;
            }
            else if (gamepad1.left_trigger_pressed && leftTriggerToggle) {
                extremitiesMotors.setIntakeSpeed(0);
                leftTriggerToggle = false;
            }

            if (gamepad1.right_trigger_pressed && !shooteron) { // shooter control
                extremitiesMotors.setShooterSpeed(power);
                shooteron = true;
            }
            else if (gamepad1.right_trigger_pressed && shooteron){
                extremitiesMotors.setShooterSpeed(0);
                shooteron = false;
            }

            double y = -gamepad1.left_stick_y; // Remember, Y stick value is reversed
            double x = gamepad1.left_stick_x;
            double rx = gamepad1.right_stick_x;

            // The equivalent button is start on Xbox-style controllers.
            if (gamepad1.options) {
                imu.resetYaw();
            }

            double botHeading = imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS);

            telemetry.addData("Botheading: ", botHeading);

            // Rotate the movement direction counter to the bot's rotation
                double rotX = x * Math.cos(-botHeading) - y * Math.sin(-botHeading);
                double rotY = x * Math.sin(-botHeading) + y * Math.cos(-botHeading);

                rotX = rotX * 1.1;  // Counteract imperfect strafing

                // Denominator is the largest motor power (absolute value) or 1
                // This ensures all the powers maintain the same ratio,
                // but only if at least one is out of the range [-1, 1]


                double denominator = Math.max(Math.abs(rotY) + Math.abs(rotX) + Math.abs(rx), 1);
                double frontLeftPower = (rotY + rotX + rx) / denominator;
                double backLeftPower = (rotY - rotX + rx) / denominator;
                double frontRightPower = (rotY - rotX - rx) / denominator;
                double backRightPower = (rotY + rotX - rx) / denominator;



            driveMotors.tl.setPower(frontLeftPower);
                driveMotors.bl.setPower(backLeftPower);
                driveMotors.tr.setPower(frontRightPower);
                driveMotors.br.setPower(backRightPower);

                telemetry.addData("error",error);
                telemetry.addData("power", power);
                //telemetry.addData("proportional", proportional);
                //telemetry.addData("feedforward", feedForward);
                telemetry.addData("velocity",shooter2velocity);
                telemetry.addData("kp is", kp);
                telemetry.addData("kf is ", kf);
                telemetry.update();


        }
    }
}