package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.MotorAlignmentValue;
import com.ctre.phoenix6.signals.NeutralModeValue;
import com.ctre.phoenix6.StatusSignalCollection;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.controls.PositionVoltage;

import static frc.robot.Constants.ArmConstants.*;

public class Arm {
    private TalonFX leader = new TalonFX(leaderId);
    private TalonFX follower = new TalonFX(followerId);

    public Arm() {
        var config = new TalonFXConfiguration();

        config.MotorOutput.NeutralMode = NeutralModeValue.Brake;
        config.MotorOutput.Inverted = InvertedValue.CounterClockwise_Positive;

        config.Feedback.SensorToMechanismRatio = motorToPivotRatio;

        config.CurrentLimits.StatorCurrentLimit = 60;
        config.CurrentLimits.StatorCurrentLimitEnable = true;
        config.CurrentLimits.SupplyCurrentLimit = 60;
        config.CurrentLimits.SupplyCurrentLimitEnable = true;

        config.SoftwareLimitSwitch.ForwardSoftLimitThreshold = forwardLimit;
        config.SoftwareLimitSwitch.ForwardSoftLimitEnable = false; // TODO: Remember to enable
        config.SoftwareLimitSwitch.ReverseSoftLimitThreshold = reverseLimit;
        config.SoftwareLimitSwitch.ReverseSoftLimitEnable = false;

        config.MotionMagic.MotionMagicCruiseVelocity = cruiseVelocity;
        config.MotionMagic.MotionMagicAcceleration = acceleration;

        config.Slot0.kP = kP;
        config.Slot0.kI = kI;
        config.Slot0.kD = kD;
        config.Slot0.kS = kS;
        config.Slot0.kV = kV;
        config.Slot0.kA = kA;
        config.Slot0.kG = kG;

        leader.getConfigurator().apply(config);
        follower.getConfigurator().apply(config);

        follower.setControl(new Follower(leader.getDeviceID(), MotorAlignmentValue.Aligned));
        leader.setPosition(0);

        new StatusSignalCollection(
                leader.getMotorVoltage(),
                leader.getPosition(),
                leader.getVelocity(),
                leader.getClosedLoopError(),
                leader.getClosedLoopReference()
        ).setUpdateFrequencyForAll(100);
    }

    public void setGoal(double goal) {
        leader.setControl(new MotionMagicVoltage(goal));
    }

}
