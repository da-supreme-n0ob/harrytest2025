package team5427.frc.robot.subsystems.Shooter;

import org.littletonrobotics.junction.Logger;

import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.units.measure.AngularAcceleration;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Current;
import edu.wpi.first.units.measure.LinearAcceleration;
import edu.wpi.first.units.measure.LinearVelocity;
import edu.wpi.first.units.measure.Voltage;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import team5427.frc.robot.subsystems.Shooter.io.ShooterIO;
import team5427.frc.robot.subsystems.Shooter.io.ShooterIOTalonFX;
import team5427.frc.robot.subsystems.Shooter.io.ShooterIO.ShooterIOInputs;

public class ShooterSubsystem extends SubsystemBase{

    private static ShooterIOInputs inputs = new ShooterIOInputs();
    public static ShooterIOTalonFX shooterIOTalonFX;
    public static ShooterSubsystem m_instance;

    public static ShooterSubsystem getInstance(){
        if(m_instance==null){
            m_instance = new ShooterSubsystem();
        }
        return m_instance;
    }
    @Override
    public void periodic(){
        shooterIOTalonFX.updateShooterInputs(inputs);
    }


}


