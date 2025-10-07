package org.firstinspires.ftc.teamcode.OpModes.Tests;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import org.firstinspires.ftc.teamcode.Contollers.General.MotorController;
@Autonomous(name = "AutoExample")
public class Motor extends LinearOpMode {
    @Override
    public void runOpMode() {
        MotorController frontLeft = new MotorController(hardwareMap.dcMotor.get("FR"));
        waitForStart();
        while (opModeIsActive()) {
            frontLeft.setPower(1);
            frontLeft.update();
        }
    }
}
