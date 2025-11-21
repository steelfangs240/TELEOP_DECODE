package org.firstinspires.ftc.teamcode;


import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@TeleOp(name = "TelecopDocode",group = "FTC")
public class TeleopDecode extends LinearOpMode {

    /* En esta parte, es en donde nosotros declaramos
    todos los componentes del robot. De esta forma
    el programa va a saber que los nombres de las partes
    corresponden a un tipo de la misma. - Estas partes
    corresponden a las cuatros ruedas del chasis.
     */
    private DcMotor leftFront = null;
    private DcMotor rightFront = null;
    private DcMotor leftBack = null;
    private DcMotor rightBack = null;

    // En esta parte nosotros declaramos los motors de los subsistemas.

    private DcMotor shooter = null;

    // En esta parte, nosotros declaramos los servos de los subsistemas.

    private CRServo leftTransfer = null;
    private CRServo rightTransfer = null;

    @Override
    public  void runOpMode ()  {

        /* En esta parte es en donde nosotros estaremos indicandole
        al programa en donde encontrar cada unos de los componentes en
        el Control Hub.
         */
        rightFront = hardwareMap.get(DcMotor.class,"FrontRight");
        rightBack  = hardwareMap.get(DcMotor.class,"RearRight");
        leftFront = hardwareMap.get(DcMotor.class, "FrontLeft");
        leftBack = hardwareMap.get(DcMotor.class,"RearLeft");

        // Aqui le indicamos al algorismo en donde loalizar los subsistemas:

        shooter = hardwareMap.get(DcMotor.class,"Shooter");

        // En esta partes hacemos lo mismo, pero para los servos

        leftTransfer = hardwareMap.get(CRServo.class,"LeftTransfer");
        rightTransfer = hardwareMap.get(CRServo.class,"RightTransfer");

        /* En esta parte es en donde nosotros indicamos la direccion que el programa
        va a asumir como potencia positivas
         */

        rightFront.setDirection(DcMotor.Direction.FORWARD);
        leftFront.setDirection(DcMotorSimple.Direction.REVERSE);
        rightBack.setDirection(DcMotor.Direction.FORWARD);
        leftBack.setDirection(DcMotor.Direction.REVERSE);

        // En esta parte revertimos la orientacion de potencia de los subsistemas - para los servos.

        rightTransfer.setDirection(CRServo.Direction.REVERSE);

        waitForStart();
        while (opModeIsActive()) {

            /* Acontinuancion, esta parte corresponde a las variables que le estaremos
            assignando a cada unos de los botones que utlizaremos para manejar el
            Drive Train.
             */
            double y = -gamepad1.left_stick_y; // The logic of y is reversed
            double x = gamepad1.left_stick_x;
            double rotation = gamepad1.right_stick_x;

            /* Aqui es en donde nosotros declaramos las potencias que correspondiria
            a cada unos de los motores
             */
            double leftFrontPower =(y + x + rotation);
            double leftRearPower = (y - x + rotation);
            double rightFrontPower = (y - x - rotation);
            double rightRearPower = (y + x - rotation);


            /* Aqui es en donde le establecemos las potencias que le correspondiria
            a cada uno de los motores.
            */

            leftFront.setPower(leftFrontPower);
            leftBack.setPower(leftRearPower);
            rightFront.setPower(rightFrontPower);
            rightBack.setPower(rightRearPower);

            if (gamepad1.left_trigger > 0.2) {
                shooter.setPower(0.7);
            }
            if(gamepad1.right_trigger > 0.2) {
                leftTransfer.setPower(1);
                rightTransfer.setPower(1);
            }

            else {
                shooter.setPower(0);
                leftTransfer.setPower(0);
                rightTransfer.setPower(0);
            }

        }


    }

}

