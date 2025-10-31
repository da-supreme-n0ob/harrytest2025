
package team5427.frc.robot.subsystems.Shooter.io;

import static edu.wpi.first.units.Units.Amps;
import static edu.wpi.first.units.Units.MetersPerSecond;
import static edu.wpi.first.units.Units.Rotation;
import static edu.wpi.first.units.Units.RotationsPerSecond;
import static edu.wpi.first.units.Units.RotationsPerSecondPerSecond;
import static edu.wpi.first.units.Units.Volts;

import org.littletonrobotics.junction.AutoLog;

import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.units.measure.AngularAcceleration;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Current;
import edu.wpi.first.units.measure.LinearAcceleration;
import edu.wpi.first.units.measure.LinearVelocity;
import edu.wpi.first.units.measure.Voltage;

public interface ShooterIO {
    @AutoLog
    public static class ShooterIOInputs {
        public Rotation2d kRotationalMotorPosition = new Rotation2d(0.0);
        public Rotation2d kPivotMotorPosition = new Rotation2d(0.0);
        public Rotation2d kShooterMotorPosition = new Rotation2d(0.0);

        public AngularVelocity kRotationalMotorVelocity = RotationsPerSecond.of(0.0);
        public AngularVelocity kPivotMotorVelocity = RotationsPerSecond.of(0.0);
        public AngularVelocity kShooterMotorAngularVelocity = RotationsPerSecond.of(0.0);
        public LinearVelocity kShooterMotorLinearVelocity = MetersPerSecond.of(0.0);

        public AngularAcceleration kRotationalMotorAcceleration = RotationsPerSecondPerSecond.of(0.0);
        public AngularAcceleration kPivotMotorAcceleration = RotationsPerSecondPerSecond.of(0.0);
        public AngularAcceleration kShooterMotorAcceleration = RotationsPerSecondPerSecond.of(0.0);

        public Voltage kRotationalMotorVoltage= Volts.of(0.0);
        public Voltage kPivotMotorVoltage = Volts.of(0.0);
        public Voltage kShooterMotorVoltage = Volts.of(0.0);

        public Current kRotationalMotorCurrent = Amps.of(0.0);
        public Current kPivotMotoCurrent = Amps.of(0.0);
        public Current kShooterMotoCurrent = Amps.of(0.0);

    }


    public default void updateShooterInputs(ShooterIOInputs inputs) {}

    public default void setRotationalMotorPosition(Rotation2d Rotation2d) {}

    public default void setPivotMotorPosition(Rotation2d Rotation2d) {}

    public default void setShooterMotorPosition(Rotation2d Rotation2d) {}

    public default void setRotationalMotorAngularVelocity(AngularVelocity angularVelocity){}

    public default void setPivotMotorAngularVelocity(AngularVelocity angularVelocity){}

    public default void setShooterMotorLinearVelocity(LinearVelocity linearVelocity){}

    public default void setShooterMotorAngularVelocity(AngularVelocity angularVelocity){}

    public default void setRotationalMotorAcceleration(AngularAcceleration angularAcceleration) {}

    public default void setPivotMotorAcceleration(AngularAcceleration angularAcceleration) {}

    public default void setShooterMotorAcceleration(LinearAcceleration linearAcceleration){}

    public default void setRotationalMotorVoltage(Voltage voltage){}

    public default void setPivotMotorVoltage(Voltage voltage){}

    public default void setShooterMotorVoltage(Voltage voltage){}

    public default void setRotationalMotorCurrent(Current current){}

    public default void setPivotMotorCurrent(Current current){}

    public default void setShooterMotorCurrent(Current current){}

}

