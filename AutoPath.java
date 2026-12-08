package org.firstinspires.ftc.teamcode;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

@Autonomous(name = "AutoPath", group = "Autonomous")
public class AutoPath extends LinearOpMode {

    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(57.7821, 10.8303, 90);
    private final Pose shoot = poseFactory.of(58.1537, 25.076, 90);
    private final Pose grabtheballsStart = poseFactory.of(58.1537, 25.076, 0);
    private final Pose grabtheballs = poseFactory.of(94.224, 11.3443, 270);
    private final Pose grabtheballsControl1 = poseFactory.of(80.2319, 33.5775, 0);
    private final Pose point3 = poseFactory.of(82.7292, 45.2688, -71.2819);
    private final Pose point4Start = poseFactory.of(82.7292, 45.2688, 0);
    private final Pose point4 = poseFactory.of(70.6278, 96.6911, 0);
    private final Pose point5Start = poseFactory.of(70.6278, 96.6911, 0);
    private final Pose point5 = poseFactory.of(67.0114, 116.1751, 270);
    private final Pose shoot_2Start = poseFactory.of(67.0114, 116.1751, 0);
    private final Pose shoot_2 = poseFactory.of(57.4388, 114.3524, -90);
    private final Pose point7 = poseFactory.of(62.66, 39.4188, -86.0142);
    private final Pose point8 = poseFactory.of(86.5221, 111.1311, 71.5953);
    private final Pose shoot3Start = poseFactory.of(86.5221, 111.1311, 0);
    private final Pose shoot3 = poseFactory.of(57.9509, 114.5682, -90);
    private final Pose point10 = poseFactory.of(10.7701, 8.3251, -89.0713);
    private final Pose point10Control1 = poseFactory.of(9.5323, 84.682, 0);
    private final Pose point11Start = poseFactory.of(10.7701, 8.3251, 0);
    private final Pose point11 = poseFactory.of(8.5276, 107.3614, 0);
    private final Pose point11Control1 = poseFactory.of(26.1032, 55.5835, 0);

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                follow(follower, shoot()),
                follow(follower, grabtheballs()),
                follow(follower, path3()),
                follow(follower, path4()),
                follow(follower, path5()),
                follow(follower, shoot_2()),
                follow(follower, path7()),
                follow(follower, path8()),
                follow(follower, shoot3()),
                follow(follower, path10()),
                follow(follower, path11())
        );
    }

    @Override
    public void runOpMode() {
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

    public Path shoot() {
        return Paths.line(start, shoot).linear(start, shoot);
    }

    public Path grabtheballs() {
        return Paths.curve(grabtheballsStart, grabtheballsControl1, grabtheballs).linear(grabtheballsStart, grabtheballs);
    }

    public Path path3() {
        return Paths.line(grabtheballs, point3).reverseTangent();
    }

    public Path path4() {
        return Paths.line(point4Start, point4).linear(point4Start, point4);
    }

    public Path path5() {
        return Paths.line(point5Start, point5).linear(point5Start, point5);
    }

    public Path shoot_2() {
        return Paths.line(shoot_2Start, shoot_2).linear(shoot_2Start, shoot_2);
    }

    public Path path7() {
        return Paths.line(shoot_2, point7).tangent();
    }

    public Path path8() {
        return Paths.line(point7, point8).tangent();
    }

    public Path shoot3() {
        return Paths.line(shoot3Start, shoot3).linear(shoot3Start, shoot3);
    }

    public Path path10() {
        return Paths.curve(shoot3, point10Control1, point10).tangent();
    }

    public Path path11() {
        return Paths.curve(point11Start, point11Control1, point11).linear(point11Start, point11);
    }
}
