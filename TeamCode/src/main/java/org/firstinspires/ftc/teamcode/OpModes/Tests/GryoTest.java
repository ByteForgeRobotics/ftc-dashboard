package org.firstinspires.ftc.teamcode.OpModes.Tests;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import org.firstinspires.ftc.teamcode.Contollers.General.NavXContoller;
import com.qualcomm.hardware.kauailabs.NavxMicroNavigationSensor;
import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.qualcomm.robotcore.hardware.DcMotor;
import org.firstinspires.ftc.teamcode.Contollers.General.MotorController;

@Autonomous(name = "GyroTestMotor")
public class GryoTest extends LinearOpMode {
    @Override
    public void runOpMode() {
        NavxMicroNavigationSensor navx = hardwareMap.get(NavxMicroNavigationSensor.class, "navx");
        NavXContoller navXController = new NavXContoller(navx);

        DcMotor testMotor = hardwareMap.get(DcMotor.class, "moter");
        MotorController testMotorController = new MotorController(testMotor);

        FtcDashboard dashboard = FtcDashboard.getInstance();

        waitForStart();

        testMotorController.resetEncoder();

        if (opModeIsActive() && !testMotorController.isRunning()) {
            testMotorController.runToPosition(1000, 10000000);
        }

        while (opModeIsActive()) {
            testMotorController.update();

            float yaw = navXController.getYaw();
            float pitch = navXController.getPitch();
            float roll = navXController.getRoll();

            int currentPosition = testMotorController.getCurrentPosition();
            boolean running = testMotorController.isRunning();

            telemetry.addData("Yaw", yaw);
            telemetry.addData("Pitch", pitch);
            telemetry.addData("Roll", roll);
            telemetry.addData("Motor Pos", currentPosition);
            telemetry.addData("Motor Running", running);
            telemetry.update();

            TelemetryPacket packet = new TelemetryPacket();
            packet.put("Yaw", yaw);
            packet.put("Pitch", pitch);
            packet.put("Roll", roll);
            packet.put("Motor Pos", currentPosition);
            packet.put("Motor Running", running);
            dashboard.sendTelemetryPacket(packet);
        }

        navXController.stopThread();
    }
}
