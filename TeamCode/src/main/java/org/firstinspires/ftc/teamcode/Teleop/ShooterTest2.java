package org.firstinspires.ftc.teamcode.Teleop;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

@TeleOp(name = "ShooterTest2")
public class ShooterTest2 extends LinearOpMode {
    private DcMotor shooter;



    @Override
    public void runOpMode(){
        shooter = hardwareMap.get(DcMotor.class, "shooter");
        shooter.setDirection(DcMotor.Direction.FORWARD);
        waitForStart();


        while (opModeIsActive()) {
            shooter.setPower(gamepad1.right_stick_y);

        }

    }
}
