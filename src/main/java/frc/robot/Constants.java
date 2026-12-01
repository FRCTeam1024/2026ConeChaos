package frc.robot;

public class Constants {
    public static final class DrivetrainConstants {
        public static final int leftMotorId = 1;
        public static final int rightMotorId = 2;
    }

    public static final class ArmConstants {
        public static final int motorId = 3;

        public static final double motorToPivotRatio = 1; // TODO: Fix this when we have the actual ratio

        public static final double forwardLimit = 0;
        public static final double reverseLimit = 0;

        public static final double kP = 0;
        public static final double kI = 0;
        public static final double kD = 0;
        public static final double kS = 0.0;
        public static final double kV = 12.0 / (6000.0 / 60.0 / motorToPivotRatio);
        public static final double kA = 0;
        public static final double kG = 0;
        public static final double cruiseVelocity = 1.0;
        public static final double acceleration = 1;
    }
}
