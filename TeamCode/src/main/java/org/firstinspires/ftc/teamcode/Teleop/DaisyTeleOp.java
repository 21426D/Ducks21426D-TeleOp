package org.firstinspires.ftc.teamcode.Teleop;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@TeleOp (name = "DaisyTeleOp")
public class DaisyTeleOp extends LinearOpMode {
    private DcMotorEx Shooter;
    private DcMotor intake;
    private DcMotor funnel;
    private DcMotor fRight, fLeft, bRight, bLeft;
    private boolean wasUpPressed = false;
    private boolean wasDownPressed = false;
    int shooterPower = 1000;

    boolean wasRightBumperPressed = false;

    boolean runShooter = false;
    private int power = 1150;

    public void runOpMode(){
        Shooter = hardwareMap.get(DcMotorEx.class, "shooter");
        Shooter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        Shooter.setDirection(DcMotorSimple.Direction.REVERSE);
        Shooter.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        intake = hardwareMap.get(DcMotor.class, "intake");
        intake.setDirection(DcMotor.Direction.REVERSE);
        funnel = hardwareMap.get(DcMotor.class, "funnel");
        funnel.setDirection(DcMotorSimple.Direction.REVERSE);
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

            }
            else{
                intake.setPower(0);

            }
//----------------SHOOTER---------------------
            //---DPAD UP PRESSED BUTTON LOGIC---
            Shooter.setVelocity(0);

            while (opModeIsActive()) {

                if (gamepad2.dpad_up && !wasUpPressed) {
                    shooterPower += 50; // Increase power by 100
                }
                // Update the tracking variable to remember this frame's state
                wasUpPressed = gamepad2.dpad_up;

                // --- DPAD DOWN PRESSED BUTTON LOGIC ---
                if (gamepad2.dpad_down && !wasDownPressed) {
                    shooterPower -= 50; // Decrease power by 100
                }
                wasDownPressed = gamepad2.dpad_down;

                if (gamepad2.right_bumper && !wasRightBumperPressed) {
                    if (runShooter) {
                        runShooter = false;
                    } else {
                        runShooter = true;
                    }
                }
                wasRightBumperPressed = gamepad2.right_bumper;

                if (runShooter){
                    Shooter.setVelocity(shooterPower);
                } else {
                    Shooter.setVelocity(0);
                }

                telemetry.addData("Power: ", Shooter.getVelocity());
                telemetry.addData("Target Power: ", shooterPower);
                telemetry.update();
            }

//----------------FUNNEL WHEELS-------------------
            if (gamepad2.a) {
                funnel.setPower(1);
            }
            else {
                funnel.setPower(0);
            }
//----------------DRIVE-------------------
            double drive = gamepad1.right_stick_y;
            double strafe = gamepad1.right_stick_x;
            double rotation = gamepad1.left_stick_x;

            fRight.setPower(drive + rotation + strafe);
            fLeft.setPower(drive - rotation - strafe);
            bRight.setPower(drive + rotation - strafe);
            bLeft.setPower(drive - rotation + strafe);

            telemetry.addData("Shooter Power: ", Shooter.getVelocity());
            telemetry.update();
        }
    }
}