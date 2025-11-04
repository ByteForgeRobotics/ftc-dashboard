package org.firstinspires.ftc.teamcode.OpModes.Auto;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Contollers.General.MotorController;
import org.firstinspires.ftc.teamcode.Contollers.TeleControllers.DriveControllerTele;

@TeleOp(name = "TestAuto")
public class TestAuto extends LinearOpMode {

    private MotorController frontLeft;
    private MotorController frontRight;
    private MotorController backLeft;
    private MotorController backRight;
    private DriveControllerTele drive;

    @Override
    public void runOpMode() {
        frontLeft = new MotorController(hardwareMap.dcMotor.get("FL"));
        frontRight = new MotorController(hardwareMap.dcMotor.get("FR"));
        backLeft = new MotorController(hardwareMap.dcMotor.get("BL"));
        backRight = new MotorController(hardwareMap.dcMotor.get("BR"));

        drive = new DriveControllerTele(frontLeft, frontRight, backLeft, backRight);

        waitForStart();

        while (opModeIsActive()) {
            drive.update();
            drive.drive(0, 0, -1);
            sleep(100);
            stop();



            // If you only have getPower(), use instead:
            telemetry.addData("Front Left Power", frontLeft.getPower());
            telemetry.addData("Front Right Power", frontRight.getPower());
            telemetry.addData("Back Left Power", backLeft.getPower());
            telemetry.addData("Back Right Power", backRight.getPower());

            telemetry.update();

            if (gamepad1.a) {
                stop();
            }
        }
    }
}
