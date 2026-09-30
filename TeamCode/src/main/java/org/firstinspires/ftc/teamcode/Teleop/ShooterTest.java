package org.firstinspires.ftc.teamcode.Teleop;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@TeleOp (name = "shooter")
public class ShooterTest extends LinearOpMode {
    private DcMotorEx Shooter;

    public void runOpMode() {

        Shooter = hardwareMap.get(DcMotorEx.class, "shooter");
        Shooter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        Shooter.setDirection(DcMotorSimple.Direction.REVERSE);
        Shooter.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        waitForStart();
        while (opModeIsActive()) {
            int shooterPower = 1250;
            boolean UpPressed = gamepad2.dpad_up;
            boolean DownPressed = gamepad2.dpad_down;

            if (gamepad2.dpad_up && !UpPressed) {
                shooterPower += 100;
                UpPressed=true;
            }
            if (gamepad2.dpad_down && !DownPressed) {
                shooterPower -= 100;
                DownPressed = true;
            }
/*
            if (gamepad2.dpad_up){
                shooterPower += 100;
            }
            if (gamepad2.dpad_down){
                shooterPower -= 100;
            }*/

            if (gamepad2.right_bumper) {
                Shooter.setVelocity(shooterPower);
            } else {
                Shooter.setVelocity(0);
                }
            telemetry.addData("Power: ", shooterPower);
            telemetry.update();
            }


        }
    }

