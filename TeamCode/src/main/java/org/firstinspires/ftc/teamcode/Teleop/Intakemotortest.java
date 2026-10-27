package org.firstinspires.ftc.teamcode.Teleop;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@TeleOp (name = "singlemotortest")
public class Intakemotortest extends LinearOpMode {
    //private DcMotor Intake;
    private DcMotor Funnel1;
    private DcMotor Funnel2;


    public void runOpMode()

    {

        //Intake = hardwareMap.get(DcMotor.class, "intake");
        Funnel1 = hardwareMap.get(DcMotor.class, "funnel1");
        Funnel2 = hardwareMap.get(DcMotor.class, "funnel2");
        Funnel2.setDirection(DcMotor.Direction.REVERSE);
        waitForStart();
        while (opModeIsActive())
            if (gamepad2.right_bumper) {
                Funnel1.setPower(1);
                Funnel2.setPower(1);

            }
            else{
                Funnel1.setPower(0);
                Funnel2.setPower(0);

            }



    }



}

