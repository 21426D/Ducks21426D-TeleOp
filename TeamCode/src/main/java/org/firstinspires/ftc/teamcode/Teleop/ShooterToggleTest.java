package org.firstinspires.ftc.teamcode.Teleop;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@TeleOp (name = "ShooterToggle4Test")
public class ShooterToggleTest extends LinearOpMode {
    private DcMotorEx Shooter;

    public void runOpMode() {

        Shooter = hardwareMap.get(DcMotorEx.class, "shooter");
        Shooter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        Shooter.setDirection(DcMotorSimple.Direction.REVERSE);
        Shooter.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        int shooterPower = 1000;

        boolean wasUpPressed = false;
        boolean wasDownPressed = false;

        boolean wasRightBumperPressed = false;

        boolean runShooter = false;

        waitForStart();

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


        }
    }

