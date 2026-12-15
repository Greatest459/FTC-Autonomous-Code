package org.firstinspires.ftc.teamcode.pedro;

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

import org.firstinspires.ftc.teamcode.pedro.Mechanisms.ExtremitiesMotors;

@Autonomous(name = "PathEmirRed", group = "Autonomous")
public class Paths extends LinearOpMode {

    private Follower follower;

    public ExtremitiesMotors extremitiesMotors = new ExtremitiesMotors();

    private final PoseFactory poseFactory = PoseFactory.degrees();

    public final Pose start = poseFactory.of(58.945, 9.0583, 90);
    private final Pose path1 = poseFactory.of(58.7845, 27.0983, 90);
    private final Pose point2Start = poseFactory.of(58.7845, 27.0983, 0);
    private final Pose point2 = poseFactory.of(8.7291, 14.3153, -90);
    private final Pose point2Control1 = poseFactory.of(24.6651, 39.3159, 0);
    private final Pose point3 = poseFactory.of(8.7883, 8.2153, -89.4446);
    private final Pose point4 = poseFactory.of(17.5637, 23.9986, -90);
    private final Pose point5Start = poseFactory.of(17.5637, 23.9986, 0);
    private final Pose point5 = poseFactory.of(36.7835, 113.9827, -45);
    private final Pose point5Control1 = poseFactory.of(22.8106, 63.6101, 0);
    private final Pose point6 = poseFactory.of(46.6966, 129.735, 90);
    private final Pose point7 = poseFactory.of(48.936, 121.2634, 104.8073);
    private final Pose point8Start = poseFactory.of(48.936, 121.2634, 0);
    private final Pose point8 = poseFactory.of(57.6663, 113.1628, -90);
    private final Pose point8Control1 = poseFactory.of(52.6684, 112.9404, 0);
    private final Pose point9 = poseFactory.of(9.0012, 113.4584, 179.6519);

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                parallel(
                        follow(follower, path1()),
                        instant(() -> extremitiesMotors.spinShooter(1))

                ),
                waitMs(1500), // add delays for shooting/picking up balls
                instant(() -> extremitiesMotors.spinShooter(0)),

                follow(follower, path2()),
                waitMs( 500),

                follow(follower, path3()),
                waitMs( 500),

                follow(follower, path4()),
                parallel(
                        follow(follower, path5()),
                        instant(() -> extremitiesMotors.spinShooter(1))

                ),
                waitMs(1500),
                instant(() -> extremitiesMotors.spinShooter(0)),
                parallel(
                        follow(follower, path6()),
                        instant(() -> extremitiesMotors.spinIntake(1))

                ),
                follow(follower, path7()),
                waitMs(1500),
                parallel(
                        follow(follower, path8()),
                        instant(() -> extremitiesMotors.spinShooter(1))

                ),
                waitMs(1500),
                instant(() -> extremitiesMotors.spinShooter(0)),
                follow(follower, path9())
        );
    }

    @Override
    public void runOpMode() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        extremitiesMotors.init(hardwareMap);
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
        return com.pedropathing.api.Paths.line(start, path1).constant(path1);
    }

    public Path path2() {
        return com.pedropathing.api.Paths.curve(point2Start, point2Control1, point2).linear(point2Start, point2);
    }

    public Path path3() {
        return com.pedropathing.api.Paths.line(point2, point3).tangent();
    }

    public Path path4() {
        return com.pedropathing.api.Paths.line(point3, point4).constant(point4);
    }

    public Path path5() {
        return com.pedropathing.api.Paths.curve(point5Start, point5Control1, point5).linear(point5Start, point5);
    }

    public Path path6() {
        return com.pedropathing.api.Paths.line(point5, point6).constant(point6);
    }

    public Path path7() {
        return com.pedropathing.api.Paths.line(point6, point7).reverseTangent();
    }

    public Path path8() {
        return com.pedropathing.api.Paths.curve(point8Start, point8Control1, point8).linear(point8Start, point8);
    }

    public Path path9() {
        return com.pedropathing.api.Paths.line(point8, point9).tangent();
    }
}