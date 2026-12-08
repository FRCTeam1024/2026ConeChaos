package frc.robot.subsystems;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;

import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj.drive.DifferentialDrive.WheelSpeeds;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Drivetrain extends SubsystemBase {
    SparkMax leftMotor = new SparkMax(1, MotorType.kBrushed);
    SparkMax rightMotor = new SparkMax(2, MotorType.kBrushed);

    public Drivetrain() {
        SparkMaxConfig config = new SparkMaxConfig();

        config.idleMode(IdleMode.kBrake);
        config.secondaryCurrentLimit(20);

        rightMotor.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

        config.inverted(true);

        leftMotor.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    }

    public void driveArcade(double x, double z) {
        WheelSpeeds speeds = DifferentialDrive.arcadeDriveIK(x, z, false);
        setLeftRight(speeds);
    }

    public void driveCurvature(double x, double z, boolean turnInPlace) {
        var speeds = DifferentialDrive.curvatureDriveIK(x, z, turnInPlace);
        setLeftRight(speeds);
    }

    public void setLeftRight(WheelSpeeds speeds) {
        setLeftRight(speeds.left, speeds.right);
    }

    public void setLeftRight(double left, double right) {
        leftMotor.set(left);
        rightMotor.set(right);
    }
}
