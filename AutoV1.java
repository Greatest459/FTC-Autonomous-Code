package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.vision.apriltag.AprilTagClusterDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;

@Autonomous
public class AutoV1 extends OpMode {
    final double TURN_STRENGTH = 0.02;
    final double MAX_TURN = 0.4;
    final double MIN_TURN = 0.1;
    final double LINED_UP_DEGREES = 2.0;
    final double SEARCH_TURN = 0.2;
    final double MAX_SEARCH_SECONDS = 5.0;

    private AprilTagScanner aprilTagScanner = new AprilTagScanner();
    public DriveTrainMotors driveMotors = new DriveTrainMotors();
    boolean blueAlliance = true;
    ElapsedTime searchTimer = new ElapsedTime();

    @Override
    public void init() {
        driveMotors.init(hardwareMap);
        aprilTagScanner.initAprilTag(hardwareMap);
    }

    @Override
    public void init_loop() {
        if (gamepad1.x) {
            blueAlliance = true;
        }
        if (gamepad1.b) {
            blueAlliance = false;
        }

        if (blueAlliance) {
            telemetry.addLine("Alliance: BLUE  (press B to switch to red)");
        } else {
            telemetry.addLine("Alliance: RED  (press X to switch to blue)");
        }
    }

    @Override
    public void start() {
        driveMotors.driveFowardForFixedTime(1000);
        searchTimer.reset();
    }

    @Override
    public void loop() {
        aprilTagScanner.AprilTagTelemetry(telemetry);

        AprilTagDetection tag583 = aprilTagScanner.getAprilTagPositionByID(583);
        if (tag583 != null) {
            telemetry.addLine("Tag 583 is in view");
        }

        AprilTagClusterDetection goal = aprilTagScanner.getMyGoal(blueAlliance);

        if (goal == null) {
            if (searchTimer.seconds() < MAX_SEARCH_SECONDS) {
                driveMotors.br.setPower(SEARCH_TURN);
                driveMotors.tr.setPower(SEARCH_TURN);
                driveMotors.bl.setPower(-SEARCH_TURN);
                driveMotors.tl.setPower(-SEARCH_TURN);
                telemetry.addLine("Looking for your goal...");
            } else {
                driveMotors.setMotorSpeed(0);
                telemetry.addLine("Can't find your goal");
            }
        } else {
            double bearing = goal.ftcPose.bearing;

            if (Math.abs(bearing) <= LINED_UP_DEGREES) {
                driveMotors.setMotorSpeed(0);
                telemetry.addLine(">>> READY TO SHOOT <<<");
            } else {
                double aimTurn = bearing * TURN_STRENGTH;
                aimTurn = Range.clip(aimTurn, -MAX_TURN, MAX_TURN);
                if (aimTurn > 0 && aimTurn < MIN_TURN) {
                    aimTurn = MIN_TURN;
                }
                if (aimTurn < 0 && aimTurn > -MIN_TURN) {
                    aimTurn = -MIN_TURN;
                }

                driveMotors.br.setPower(aimTurn);
                driveMotors.tr.setPower(aimTurn);
                driveMotors.bl.setPower(-aimTurn);
                driveMotors.tl.setPower(-aimTurn);
                telemetry.addLine("Turning to goal...");
            }

            telemetry.addData("Goal", goal.metadata.name);
            telemetry.addData("Degrees off", "%.1f", bearing);
        }
    }
}