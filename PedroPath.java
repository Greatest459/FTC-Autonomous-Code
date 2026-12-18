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
import static com.pedropathing.ivy.groups.Groups.race;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.nathannayef.ExtremitiesMotors;
import org.firstinspires.ftc.teamcode.pedro.PedroPath;

import java.util.concurrent.CompletableFuture;

@Autonomous(name = "AutoPath", group = "Autonomous")
public class PedroPath extends LinearOpMode {

    private Follower follower;
    private final ExtremitiesMotors extremitiesMotors = new ExtremitiesMotors();

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(57.7998, 9.8537, 90);
    private final Pose path1 = poseFactory.of(57.6944, 17.3739, -90);
    private final Pose point2 = poseFactory.of(14.5842, 102.3994, -90);
    private final Pose point2Control1 = poseFactory.of(0, 65.6495, 0);


    double kf = 0.484; //kv = feedforward
    double kp = 0.0007; //nayefb@nycstudents.net
    double targetVelocity = 1140;

    //PF tuning for the flywheel
    private double calculateMotorPower() {
        double shooter2velocity = extremitiesMotors.shooterTwo.getVelocity();
        double error = targetVelocity - shooter2velocity;
        return (error*kp)+kf;
    }



    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                parallel(
                        // 1. Follow path 1
                        follow(follower, path1()),

                        // 2. Run the shooter sequence at the same time
                        sequential(
                                // Spin up the shooter continuously for 200ms
                                race(
                                        infinite(() -> extremitiesMotors.setShooterSpeed(calculateMotorPower())),
                                        waitMs(800)
                                ),

                                // Keep spinning shooter AND run transfer for 2000ms
                                race(
                                        infinite(() -> extremitiesMotors.setShooterSpeed(calculateMotorPower())),
                                        sequential(
                                                instant(() -> extremitiesMotors.setTransferSpeed(1)),
                                                waitMs(700),
                                                instant(() -> extremitiesMotors.setTransferSpeed(-1)),
                                                waitMs(300),
                                                instant(() -> extremitiesMotors.setTransferSpeed(1)),
                                                waitMs(700),
                                                instant(() -> extremitiesMotors.setTransferSpeed(-1)),
                                                waitMs(300),
                                                instant(() -> extremitiesMotors.setTransferSpeed(1)),
                                                waitMs(1000),
                                                instant(() -> extremitiesMotors.setTransferSpeed(0))


                                        )
                                ),

                                // Stop the shooter once finished
                                instant(() -> extremitiesMotors.setShooterSpeed(0))
                        )
                ),
                follow(follower, path2()),
                waitMs(500)
        );
    }

    @Override
    public void runOpMode() {

        extremitiesMotors.init(hardwareMap);
        Scheduler.reset();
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
        return Paths.line(start, path1).constant(path1);
    }

    public Path path2() {
        return Paths.curve(path1, point2Control1, point2).constant(point2);
    }
}