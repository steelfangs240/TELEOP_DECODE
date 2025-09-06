package org.firstinspires.ftc.teamcode;


import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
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

    @Override
    public  void runOpMode ()  {

        /* En esta parte es en donde nosotros estaremos indicandole
        al programa en donde encontrar cada unos de los componentes en
        el Control Hub.
         */
        rightFront = hardwareMap.get(DcMotor.class,"rightFront");
        rightBack  = hardwareMap.get(DcMotor.class,"rightBack");
        leftFront = hardwareMap.get(DcMotor.class, "leftFront");
        leftBack = hardwareMap.get(DcMotor.class,"leftBack");

        /* En esta parte es en donde nosotros indicamos la direccion que el programa
        va a asumir como potencia positivas
         */

        rightFront.setDirection(DcMotor.Direction.FORWARD);
        leftFront.setDirection(DcMotorSimple.Direction.REVERSE);
        rightBack.setDirection(DcMotor.Direction.FORWARD);
        leftBack.setDirection(DcMotor.Direction.REVERSE);

        waitForStart();
        while (opModeIsActive()) {

            /* Acontinuancion, esta parte corresponde a las variables que le estaremos
            assignando a cada unos de los botones que utlizaremos para manejar el
            Drive Train.
             */
            double x = -gamepad1.left_stick_x;
            double y = gamepad1.left_stick_y;
            double rotation = gamepad1.right_stick_x;

            /* Aqui es en donde nosotros declaramos las potencias que correspondiria
            a cada unos de los motores
             */
            double leftFrontPower =(x + y - rotation);
            double leftRearPower = (x - y + rotation);
            double rightFrontPower = (x - y - rotation);
            double rightRearPower = (x + y + rotation);


            /* Aqui es en donde le establecemos las potencias que le correspondiria
            a cada uno de los motores.
            */

            leftFront.setPower(leftFrontPower);
            leftBack.setPower(leftRearPower);
            rightFront.setPower(rightFrontPower);
            rightBack.setPower(rightRearPower);

        }


    }

}

