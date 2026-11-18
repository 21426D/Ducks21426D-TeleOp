package org.firstinspires.ftc.teamcode.Teleop;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@TeleOp (name = "DellaTeleOp")
public class DellaTeleOp extends LinearOpMode {
    private DcMotorEx shooter;
    private DcMotor intake;
    private DcMotor funnel1, funnel2;
    private DcMotor fRight, fLeft, bRight, bLeft;
    private boolean wasUpPressed = false;
    private boolean wasDownPressed = false;
    private int power = 1150;

    public void runOpMode(){
        intake = hardwareMap.get(DcMotor.class, "intake");
        intake.setDirection(DcMotor.Direction.REVERSE);
        funnel1 = hardwareMap.get(DcMotor.class, "funnel1");
        funnel2 = hardwareMap.get(DcMotor.class, "funnel2");
        funnel2.setDirection(DcMotorSimple.Direction.REVERSE);
        shooter = hardwareMap.get(DcMotorEx.class, "shooter");
        shooter.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        shooter.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        fRight= hardwareMap.get(DcMotor.class,"fRight");
        fLeft= hardwareMap.get(DcMotor.class,"fLeft");
        bRight= hardwareMap.get(DcMotor.class,"bRight");
        bLeft= hardwareMap.get(DcMotor.class,"bLeft");

        fRight.setDirection(DcMotor.Direction.REVERSE);
        fLeft.setDirection(DcMotor.Direction.FORWARD);
        bRight.setDirection(DcMotor.Direction.REVERSE);
        bLeft.setDirection(DcMotor.Direction.FORWARD);

        waitForStart();
        while (opModeIsActive()){
//----------------INTAKE--------------------
            if (gamepad2.left_bumper) {
                intake.setPower(1);
                funnel1.setPower(1);
            }
            else{
                intake.setPower(0);
                funnel1.setPower(0);
            }
//----------------SHOOTER---------------------
            //---DPAD UP PRESSED BUTTON LOGIC---
            if (gamepad2.dpad_up && !wasUpPressed) {
                power += 100; // Increase power by 100
            }
            // Update the tracking variable to remember this frame's state
            wasUpPressed = gamepad2.dpad_up;

            // --- DPAD DOWN PRESSED BUTTON LOGIC ---
            if (gamepad2.dpad_down && !wasDownPressed) {
                power -= 100; // Decrease power by 100
            }
            wasDownPressed = gamepad2.dpad_down;

            //---SHOOTER BUTTONS---
            if (gamepad2.right_bumper) {
                shooter.setVelocity(power);
            } else {
                shooter.setVelocity(0);
            }
//----------------FUNNEL WHEELS-------------------
            if (gamepad2.a) {
                funnel1.setPower(1);
                funnel2.setPower(1);
            }
            else {
                funnel1.setPower(0);
                funnel2.setPower(0);
            }
//----------------DRIVE-------------------
            double drive = gamepad1.right_stick_y;
            double strafe = gamepad1.right_stick_x;
            double rotation = gamepad1.left_stick_x;

            fRight.setPower(drive + rotation + strafe);
            fLeft.setPower(drive - rotation - strafe);
            bRight.setPower(drive + rotation - strafe);
            bLeft.setPower(drive - rotation + strafe);

            telemetry.addData("Shooter Power: ", shooter.getVelocity());
            telemetry.update();
        }
    }
}