package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class  Constants {
    public static Follower create(HardwareMap h) {
        // return new Follower(Drivetrain, Localizer, Foresight);
        return new Follower(
                new PinpointLocalizer(h, localizerConfig),
                new Mecanum(h, drivetrainConfig),
                new Foresight(foresightConfig)
        );
    }

    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("0");
        c.frontRightName.set("2");
        c.backLeftName.set("1");
        c.backRightName.set("3");
        c.frontLeftDirection.set(DcMotorSimple.Direction.FORWARD);
        c.frontRightDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
    });

    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("pinpoint");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        c.xPodOffset.set(-6.329443733844007);
        c.yPodOffset.set(-3.6965923858880783);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });

    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.29615154250626863);
                Controller secondaryTranslationalForward = Controller.proportional(0.10942008164110888);
                Controller primaryTranslationalLateral = Controller.proportional(0.39203842658994054);
                Controller secondaryTranslationalLateral = Controller.proportional(0.14484772316529523);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.01247863350691296));
                c.brake.set(Controller.proportionalFeedforward(0.010606838480876016));

                c.headingFeedback.set(Controller.proportional(1.8639888332648198));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.047151752536413113, 0.00605853397170344));

                c.linearBrakeCoefficients.set(Matrix.diag(0.08014620173648607, 0.06490680195377545));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.0013200459689927631, 0.0015268466898133992));

                c.maxAchievableForwardVelocity.set(76.48158628838021);
                c.maxAchievableStrafeVelocity.set(65.33310050800772);
                c.naturalForwardDeceleration.set(31.520820356974728);
                c.naturalStrafeDeceleration.set(59.48051083645636);
            }
    );
}