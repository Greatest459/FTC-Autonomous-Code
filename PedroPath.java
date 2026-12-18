package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.parallel;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.pedro.ExtremitiesMotors;

@Autonomous(name = "AutoPath", group = "Autonomous")
public class PedroPath extends LinearOpMode {

    private Follower follower;
    private final ExtremitiesMotors extremitiesMotors = new ExtremitiesMotors();

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(57.7834, 9.6338, 270);
    private final Pose path1 = poseFactory.of(57.6944, 17.3739, 270);
    private final Pose point2Start = poseFactory.of(57.6944, 17.3739, 0);
    private final Pose point2 = poseFactory.of(131.9501, 33.4827, 0);

    double kf = 0.484; //kv = feedforward
    double kp = 0.0007; //nayefb@nycstudents.net
    double targetVelocity = 1140;

    //PF tuning for the flywheel
    private double calculateMotorPower() {
        double shooter2velocity = extremitiesMotors.shooterTwo.getVelocity();
        double error = targetVelocity - shooter2velocity;
        double power = (error*kp)+kf;
        return power;
    }

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                parallel(
                        follow(follower, path1()),
                        instant(() -> extremitiesMotors.setShooterSpeed(calculateMotorPower()))

                ),
                waitMs(500),
                instant(() -> extremitiesMotors.setTransferSpeed(1)),
                waitMs(1500),
                instant(() -> extremitiesMotors.setTransferSpeed(0)),
                instant(() -> extremitiesMotors.setShooterSpeed(0)),

                follow(follower, path2()),
                waitMs(500)
        );
    }

    @Override
    public void runOpMode() {
        Scheduler.reset();
        extremitiesMotors.init(hardwareMap);

        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();


        waitForStart();
        schedule(autoRoutine());

        while (opModeIsActive()) {
            follower.update();
            Scheduler.execute();

            telemetry.addData("x", follower.pose().x());
            telemetry.addData("y", follower.pose().y());
            telemetry.addData("heading", follower.pose().heading());

            if (follower.currentPath() != null) {
                telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                telemetry.addData("Path number", follower.pathIndex());
            }

            telemetry.update();
        }
    }

    public Path path1() {
        return Paths.line(start, path1).linear(start, path1);
    }

    public Path path2() {
        return Paths.line(point2Start, point2).linear(point2Start, point2);
    }
}