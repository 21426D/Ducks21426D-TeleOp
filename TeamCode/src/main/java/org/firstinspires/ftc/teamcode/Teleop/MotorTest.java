package org.firstinspires.ftc.teamcode.Teleop;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@TeleOp(name = "MotorTest")
public class MotorTest extends LinearOpMode {

    private DcMotor fLeft, bLeft, fRight, bRight;

    @Override
    public void runOpMode() {

        fLeft  = hardwareMap.get(DcMotor.class, "fLeft");
        bLeft  = hardwareMap.get(DcMotor.class, "bLeft");
        fRight = hardwareMap.get(DcMotor.class, "fRight");
        bRight = hardwareMap.get(DcMotor.class, "bRight");

        fLeft.setDirection(DcMotor.Direction.FORWARD);
        bLeft.setDirection(DcMotor.Direction.FORWARD);
        fRight.setDirection(DcMotor.Direction.FORWARD);
        bRight.setDirection(DcMotor.Direction.FORWARD);

        waitForStart();

        while (opModeIsActive()){
            //Test fLeft using A button
            if (gamepad1.a) {
                fLeft.setPower(1);
            }
            else {
                fLeft.setPower(0);
            }

            //Test fRight using B button
            if (gamepad1.b) {
                fRight.setPower(1);
            }
            else {
                fRight.setPower(0);
            }

            //Test bLeft using X button
            if (gamepad1.x) {
                bLeft.setPower(1);
            }
            else {
                bLeft.setPower(0);
            }

            //Test bRight using Y button
            if (gamepad1.y) {
                bRight.setPower(1);
            }
            else {
                bRight.setPower(0);
            }
        }



    }


}