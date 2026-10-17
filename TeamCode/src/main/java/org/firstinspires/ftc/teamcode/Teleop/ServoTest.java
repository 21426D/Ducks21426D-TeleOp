package org.firstinspires.ftc.teamcode.Teleop;


import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name="ServoTest")
public class ServoTest extends LinearOpMode{
    private Servo Lever;

    public void runOpMode() {
        Lever = hardwareMap.get(Servo.class, "Lever");
        waitForStart();
        while (opModeIsActive()){
            if(gamepad2.a){
                Lever.setPosition(0.25);
            } else {
                Lever.setPosition(0);
            }

            telemetry.addData("Peice of shit: ",Lever.getPosition());
            telemetry.update();
        }
    }
}
