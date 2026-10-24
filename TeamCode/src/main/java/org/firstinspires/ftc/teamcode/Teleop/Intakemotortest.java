package org.firstinspires.ftc.teamcode.Teleop;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp (name = "singlemotortest")
public class Intakemotortest extends LinearOpMode {
    private DcMotor Intake;

    public void runOpMode()

    {

        Intake = hardwareMap.get(DcMotor.class, "intake");
        waitForStart();
        while (opModeIsActive())
            if (gamepad2.right_bumper) {
                Intake.setPower(1);
            }
            else{
                Intake.setPower(0);
            }



    }



}

