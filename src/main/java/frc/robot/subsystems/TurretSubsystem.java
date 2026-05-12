// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.revrobotics.PersistMode;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.FeedbackSensor;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkFlexConfig;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.TurretConstants;

public class TurretSubsystem extends SubsystemBase {
  /** Creates a new PivoterSubsystem. */

  public static TurretSubsystem instance = null;

  private SparkMax turretRotationMotor;

  private SparkFlex leftPivotMotor;
  private SparkFlex rightPivotMotor;

  private RelativeEncoder leftEncoder;
  private RelativeEncoder turretRotationEncoder;

  private SparkClosedLoopController closedLoopController;

  private SparkMaxConfig rotationMotorConfig;

  private SparkFlexConfig leftMotorConfig;
  private SparkFlexConfig rightMotorConfig;

  public TurretSubsystem() {
    turretRotationMotor = new SparkMax(1, MotorType.kBrushless);

    leftPivotMotor = new SparkFlex(1, MotorType.kBrushless);
    rightPivotMotor = new SparkFlex(2, MotorType.kBrushless);

    closedLoopController = leftPivotMotor.getClosedLoopController();
    leftEncoder = leftPivotMotor.getEncoder();
    turretRotationEncoder = turretRotationMotor.getEncoder();

    rotationMotorConfig = new SparkMaxConfig();
    rotationMotorConfig.encoder.positionConversionFactor(TurretConstants.turretGearRatio);

    leftMotorConfig = new SparkFlexConfig();
    leftMotorConfig.encoder.positionConversionFactor(TurretConstants.pivoterGearRatio);
    leftMotorConfig.closedLoop
        .feedbackSensor(FeedbackSensor.kPrimaryEncoder)
        .p(TurretConstants.pivoterKP)
        .i(0)
        .d(0)
        .outputRange(-1, 1);

    rightMotorConfig.follow(leftPivotMotor, true);

    leftPivotMotor.configure(leftMotorConfig, ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);
    rightPivotMotor.configure(rightMotorConfig, ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);
  }

  public static TurretSubsystem getInstance() {
    if (instance == null) {
      instance = new TurretSubsystem();
    }
    return instance;
  }

  public void setPivotTargetPosition(double angle) {
    closedLoopController.setSetpoint(angle, ControlType.kPosition);
  }

  public void runPivotMotor(double speed) {
    leftPivotMotor.set(speed);
  }

  public double getPivoterPosition() {
    return leftEncoder.getPosition();
  }

  public double getPivoterVelocity() {
    return leftEncoder.getVelocity();
  }

  public void runTurret(double speed) {
    turretRotationMotor.set(speed);
  }

  public double getTurretPosition() {
    return turretRotationEncoder.getPosition();
  }

  public double getTurretCurrent() {
    return turretRotationMotor.getOutputCurrent();
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    SmartDashboard.putNumber("Pivoter Position", getPivoterPosition());
    SmartDashboard.putNumber("Pivot Velocity", getPivoterVelocity());
    SmartDashboard.putNumber("Turret Angle", getTurretPosition());

  }
}
