package org.firstinspires.ftc.teamcode.Teleop;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;


@TeleOp (name="BasicTeleOp")
public class BasicTeleOp extends LinearOpMode {
    private DcMotor fRight;
    private DcMotor fLeft;
    private DcMotor bRight;
    private DcMotor bLeft;

    private DcMotor Intake;

    @Override
    public void runOpMode(){
        fRight= hardwareMap.get(DcMotor.class,"fRight");
        fLeft= hardwareMap.get(DcMotor.class,"fLeft");
        bRight= hardwareMap.get(DcMotor.class,"bRight");
        bLeft= hardwareMap.get(DcMotor.class,"bLeft");
        Intake = hardwareMap.get(DcMotor.class, "intake");

        fRight.setDirection(DcMotor.Direction.FORWARD);
        fLeft.setDirection(DcMotor.Direction.REVERSE);
        bRight.setDirection(DcMotor.Direction.FORWARD);
        bLeft.setDirection(DcMotor.Direction.REVERSE);
        waitForStart();

        while (opModeIsActive()) {
            double drive;
            double strafe;
            double rotation;
            drive = gamepad1.right_stick_y;
            strafe = gamepad1.right_stick_x;
            rotation = gamepad1.left_stick_x;

            fRight.setPower(drive-rotation-strafe);
            fLeft.setPower(drive+rotation+strafe);
            bRight.setPower(drive-rotation+strafe);
            bLeft.setPower(drive+rotation-strafe);



        }
    }


}
