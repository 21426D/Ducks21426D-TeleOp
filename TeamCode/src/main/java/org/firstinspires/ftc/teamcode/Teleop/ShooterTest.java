package org.firstinspires.ftc.teamcode.Teleop;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@TeleOp (name = "shooterTest")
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

            if (gamepad2.dpad_up){
                shooterPower += 100;
            }
            if (gamepad2.dpad_down){
                shooterPower -= 100;
            }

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

