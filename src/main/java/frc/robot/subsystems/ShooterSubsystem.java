// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.VelocityVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.ShooterConstants;

public class ShooterSubsystem extends SubsystemBase {
  /** Creates a new ShooterSubsystem. */

  private static ShooterSubsystem instance = null;

  private SparkMax upperIntakeMotor;

  private TalonFX topFlywheelMotor;
  private TalonFX leftFlywheelMotor;
  private TalonFX rightFlywheelMotor;

  private TalonFXConfiguration flywheelConfig;

  final VelocityVoltage ccRequest;

  public ShooterSubsystem() {
    upperIntakeMotor = new SparkMax(3, MotorType.kBrushless);

    topFlywheelMotor = new TalonFX(4);
    leftFlywheelMotor = new TalonFX(5);
    rightFlywheelMotor = new TalonFX(6);

    flywheelConfig = new TalonFXConfiguration();
    flywheelConfig.Slot0.kP = ShooterConstants.flywheelKP;
    flywheelConfig.Slot0.kI = ShooterConstants.flywheelKI;
    flywheelConfig.Slot0.kD = ShooterConstants.flywheelKD;
    flywheelConfig.Slot0.kS = ShooterConstants.flywheelKS;
    flywheelConfig.Slot0.kV = ShooterConstants.flywheelKV;

    topFlywheelMotor.getConfigurator().apply(flywheelConfig);
    leftFlywheelMotor.getConfigurator().apply(flywheelConfig);
    rightFlywheelMotor.getConfigurator().apply(flywheelConfig);

    ccRequest = new VelocityVoltage(0).withSlot(0);

  }

  public static ShooterSubsystem getInstance() {
    if (instance == null) {
      instance = new ShooterSubsystem();
    }
    return instance;
  }

  public void runUpperIntake(double speed) {
    upperIntakeMotor.set(speed);
  }

  public void setTopVelocityTarget(double velocity) {
    topFlywheelMotor.setControl(ccRequest.withVelocity(velocity));
  }

  public void setLeftVelocityTarget(double velocity) {
    leftFlywheelMotor.setControl(ccRequest.withVelocity(velocity));
  }

  public void setRightVelocityTarget(double velocity) {
    rightFlywheelMotor.setControl(ccRequest.withVelocity(velocity));
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}