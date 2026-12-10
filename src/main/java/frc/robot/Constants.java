package frc.robot;

public class Constants {
    public static final class DrivetrainConstants {
        public static final int leftMotorId = 1;
        public static final int rightMotorId = 2;
    }

    public static final class ArmConstants {
        public static final int leaderId = 41;
        public static final int followerId = 42;

        public static final double motorToPivotRatio = 10.86; // TODO: Fix this when we have the actual ratio

        public static final double forwardLimit = 0;
        public static final double reverseLimit = 0;

        public static final double kP = 35;
        public static final double kI = 0;
        public static final double kD = 0;
        public static final double kS = 0.05;
        public static final double kV = 12.0 / (6000.0 / 60.0 / motorToPivotRatio);
        public static final double kA = 0;
        public static final double kG = 0.19;
        public static final double cruiseVelocity = 10;
        public static final double acceleration = 50;
    }
}
