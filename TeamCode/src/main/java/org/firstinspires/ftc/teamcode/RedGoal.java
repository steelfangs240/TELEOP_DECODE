package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;


@Autonomous(name = "RedGoal", group = "FTC")
public class RedGoal extends LinearOpMode {

    // Drivetrain motors
    private DcMotor leftFrontDrive;
    private DcMotor leftRearDrive;
    private DcMotor rightFrontDrive;
    private DcMotor rightRearDrive;

    @Override
    public void runOpMode() {

        // Hardware map
        leftFrontDrive = hardwareMap.get(DcMotor.class, "FrontLeft");
        leftRearDrive = hardwareMap.get(DcMotor.class, "RearLeft");
        rightFrontDrive = hardwareMap.get(DcMotor.class, "FrontRight");
        rightRearDrive = hardwareMap.get(DcMotor.class, "RearRight");

        // Motor directions (same as your old code)
        leftFrontDrive.setDirection(DcMotor.Direction.REVERSE);
        leftRearDrive.setDirection(DcMotor.Direction.REVERSE);
        rightFrontDrive.setDirection(DcMotor.Direction.FORWARD);
        rightRearDrive.setDirection(DcMotor.Direction.FORWARD);

        // Brake mode

        telemetry.addLine("Decode Auto Ready");
        telemetry.update();

        waitForStart();


        // Here's the command we give the robot to move backwards

        backwards(0.3, 309);

        // Here, we command all of the motors to stop

        stopMotors();

    }
    private void backwards(double power, long timeMs) {
        leftFrontDrive.setPower(-power);
        leftRearDrive.setPower(-power);
        rightFrontDrive.setPower(-power);
        rightRearDrive.setPower(-power);

        sleep(timeMs);

        stopMotors();
    }

    private void stopMotors() {
        leftFrontDrive.setPower(0);
        leftRearDrive.setPower(0);
        rightFrontDrive.setPower(0);
        rightRearDrive.setPower(0);
    }


}


