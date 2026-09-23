package org.firstinspires.ftc.teamcode.Teleop;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp (name = "shooter")
public class ShooterTest extends LinearOpMode {
    private DcMotor Shooter;

    public void runOpMode() {

        Shooter = hardwareMap.get(DcMotor.class, "shooter");
        waitForStart();
        while (opModeIsActive()) {
            Shooter.setPower(gamepad1.right_stick_y);


        }


    }
}

