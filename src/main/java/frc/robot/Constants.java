package frc.robot;

import com.ctre.phoenix6.signals.SensorDirectionValue;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;

import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.kinematics.SwerveDriveKinematics;
import edu.wpi.first.math.util.Units;
import edu.wpi.first.wpilibj.Joystick;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.button.JoystickButton;
import edu.wpi.first.wpilibj2.command.button.POVButton;

public final class Constants {

    public static class TurretConstants {
        public static final double pivoterKP = 0;
        public static final double pivoterKI = 0;
        public static final double pivoterKD = 0;
        public static final double pivoterKV = 0;

        public static final double pivoterGearRatio = 1;
        public static final double turretGearRatio = 1;
        
    }

    public static final class ShooterConstants {
        public static final double flywheelKP = 0;
        public static final double flywheelKI = 0;
        public static final double flywheelKD = 0;
        public static final double flywheelKS = 0;
        public static final double flywheelKV = 0;

        public static final double maxSpeed = 5500;
        public static final double baseSpeed = .4;
    }

    public static class OperatorConstants {
        public static final int kDriverControllerPort = 0;
        public static final int kAuxStickPort = 1;

        public static final XboxController xbox = new XboxController(kDriverControllerPort);
        public static final Joystick auxStick = new Joystick(kAuxStickPort);
        
        public static final JoystickButton button1 = new JoystickButton(auxStick, 1);
        public static final JoystickButton button2 = new JoystickButton(auxStick, 2);
        public static final JoystickButton button3 = new JoystickButton(auxStick, 3);
        public static final JoystickButton button4 = new JoystickButton(auxStick,4);
        public static final JoystickButton button5 = new JoystickButton(auxStick, 5);
        public static final JoystickButton button6 = new JoystickButton(auxStick, 6);
        public static final JoystickButton button7 = new JoystickButton(auxStick, 7);
        public static final JoystickButton button8 = new JoystickButton(auxStick, 8);
        public static final JoystickButton button9 = new JoystickButton(auxStick, 9);
        public static final JoystickButton button10 = new JoystickButton(auxStick, 10);
        public static final JoystickButton button11 = new JoystickButton(auxStick, 11);
        public static final JoystickButton button12 = new JoystickButton(auxStick, 12);

        public static final POVButton pancakeUp = new POVButton(auxStick, 0);
        public static final POVButton pancakeDown = new POVButton(auxStick, 180);
        public static final POVButton pancakeRight = new POVButton(auxStick, 90);
        public static final POVButton pancakeLeft = new POVButton(auxStick, 270);

        public static final POVButton dPadUp = new POVButton(xbox, 0);
        public static final POVButton dPadDown = new POVButton(xbox, 180);
        public static final POVButton dPadRight = new POVButton(xbox, 90);
        public static final POVButton dPadLeft = new POVButton(xbox, 270);
        
        
        public static final JoystickButton buttonA = new JoystickButton(xbox, 1);
        public static final JoystickButton buttonB = new JoystickButton(xbox, 2);
        public static final JoystickButton buttonX = new JoystickButton(xbox, 3);
        public static final JoystickButton buttonY = new JoystickButton(xbox, 4);
        public static final JoystickButton buttonLB = new JoystickButton(xbox, 5);
        public static final JoystickButton buttonRB = new JoystickButton(xbox, 6);
    }

}