package org.firstinspires.ftc.teamcode.pedro;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.pedro.Mechanisms.ExtremitiesMotors;

@TeleOp
public class shootTest extends OpMode {

    private ExtremitiesMotors extremitiesMotors = new ExtremitiesMotors();

    public void init() {
        extremitiesMotors.init(hardwareMap);
    }

    boolean mode = false;

    boolean aToggle = false;
    boolean bToggle = false;
    boolean xToggle = false;
    boolean triggerToggle = false;


    double power = 0;
    @Override
    public void loop() {
        telemetry.addData("tuning mode: ", mode);
        if (!mode) {
            extremitiesMotors.spinShooter(gamepad1.right_trigger);
        }
        else {
            telemetry.addData("Power: ", power);
            if (gamepad1.a && !aToggle) {
                extremitiesMotors.spinShooter(0.25);
                aToggle = !aToggle;
            }
            else if (gamepad1.a && aToggle) {
                extremitiesMotors.spinShooter(0);
                aToggle = !aToggle;
            }
            else if (gamepad1.b && !bToggle) {
                extremitiesMotors.spinShooter(0.5);
                bToggle = !bToggle;
            }
            else if (gamepad1.b && bToggle) {
                extremitiesMotors.spinShooter(0);
                bToggle = !bToggle;
            }
            else if (gamepad1.x && !xToggle) {
                extremitiesMotors.spinShooter(0.75);
                xToggle = !xToggle;
            }
            else if (gamepad1.x && xToggle) {
                extremitiesMotors.spinShooter(0);
                xToggle = !xToggle;
            }
            else if (gamepad1.dpad_up) {
                power += 0.05;
            }
            else if (gamepad1.dpad_down) {
                power -= 0.05;
            }
            else if (gamepad1.right_trigger_pressed && !triggerToggle) {
                extremitiesMotors.spinShooter(power);
                triggerToggle = !triggerToggle;
            }
            else if (gamepad1.right_trigger_pressed && triggerToggle) {
                extremitiesMotors.spinShooter(0);
                triggerToggle = !triggerToggle;
            }
        }
        if (gamepad1.dpad_left) {
            mode = !mode;
        }

        if (gamepad1.left_trigger_pressed) {
            extremitiesMotors.setTransferSpeed(1);
        }
    }
}
