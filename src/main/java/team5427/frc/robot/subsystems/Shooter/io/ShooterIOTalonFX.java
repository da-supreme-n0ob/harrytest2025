package team5427.frc.robot.subsystems.Shooter.io;

import static edu.wpi.first.units.Units.RotationsPerSecond;

import com.ctre.phoenix6.StatusSignal;

import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.units.Units;
import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Current;
import edu.wpi.first.units.measure.LinearVelocity;
import edu.wpi.first.units.measure.Temperature;
import edu.wpi.first.units.measure.Voltage;
import team5427.frc.robot.subsystems.Shooter.ShooterConstants;
import team5427.lib.motors.SteelTalonFX;

public class ShooterIOTalonFX implements ShooterIO{
    private SteelTalonFX rotationalMotor;
    private SteelTalonFX pivotMotor;
    private SteelTalonFX shooterMotor;
    private StatusSignal<Angle> RotationalMotorPosition;
    private StatusSignal<Angle> PivotMotorPosition;
    private StatusSignal<AngularVelocity> RotationalMotorVelocity;
    private StatusSignal<AngularVelocity> PivotMotorVelocity;
    private StatusSignal<AngularVelocity> ShooterMotorAngularVelocity;
    private LinearVelocity ShooterMotorLinearVelocity;
    private StatusSignal<Current> RotationalMotorCurrent;
    private StatusSignal<Current> PivotMotorCurrent;
    private StatusSignal<Current> ShooterMotorCurrent;
    private StatusSignal<Temperature> RotationalMotorTemperature;
    private StatusSignal<Temperature> PivotMotorTemperature;
    private StatusSignal<Temperature> ShooterMotorTemperature;
    private StatusSignal<Voltage> RotationalMotorVoltage;
    private StatusSignal<Voltage> PivotMotorVoltage;
    private StatusSignal<Voltage> ShooterMotorVoltage;


    private boolean isIntakeProjectile = true;

    public ShooterIOTalonFX(){
        rotationalMotor = new SteelTalonFX(ShooterConstants.rotationalMotorCanDeviceId);
        pivotMotor = new SteelTalonFX(ShooterConstants.pivotMotorCanDeviceId);
        shooterMotor = new SteelTalonFX(ShooterConstants.shooterMotorCanDeviceId);

        rotationalMotor.apply(ShooterConstants.kRotationalMotorConfiguration);
        pivotMotor.apply(ShooterConstants.kPivotMotorConfiguration);
        shooterMotor.apply(ShooterConstants.kShooterMotorConfiguration);

        RotationalMotorPosition = rotationalMotor.getTalonFX().getPosition();
        PivotMotorPosition = pivotMotor.getTalonFX().getPosition();

        RotationalMotorVelocity = rotationalMotor.getTalonFX().getVelocity();
        PivotMotorVelocity = pivotMotor.getTalonFX().getVelocity();
        ShooterMotorAngularVelocity = shooterMotor.getTalonFX().getVelocity();

        ShooterMotorLinearVelocity = Units.MetersPerSecond.of(ShooterMotorAngularVelocity.getValue().in(RotationsPerSecond)
            * ShooterConstants.kShooterMotorConfiguration.finalDiameterMeters
            * Math.PI);

        RotationalMotorCurrent = rotationalMotor.getTalonFX().getStatorCurrent();
        PivotMotorCurrent = pivotMotor.getTalonFX().getStatorCurrent();
        ShooterMotorCurrent = shooterMotor.getTalonFX().getStatorCurrent();

        RotationalMotorTemperature = rotationalMotor.getTalonFX().getDeviceTemp();
        PivotMotorTemperature = pivotMotor.getTalonFX().getDeviceTemp();
        ShooterMotorTemperature = shooterMotor.getTalonFX().getDeviceTemp();

        RotationalMotorVoltage = rotationalMotor.getTalonFX().getMotorVoltage();
        PivotMotorVoltage = pivotMotor.getTalonFX().getMotorVoltage();
        ShooterMotorVoltage = shooterMotor.getTalonFX().getMotorVoltage();
    }

    public void updateShooterInputs(ShooterIOInputs inputs){
        RotationalMotorPosition.refresh();
        PivotMotorPosition.refresh();

        RotationalMotorVelocity.refresh();
        PivotMotorVelocity.refresh();

        RotationalMotorCurrent.refresh();
        PivotMotorCurrent.refresh();
        ShooterMotorCurrent.refresh();
        
        RotationalMotorTemperature.refresh();
        PivotMotorTemperature.refresh();
        ShooterMotorTemperature.refresh();

        RotationalMotorVoltage.refresh();
        PivotMotorVoltage.refresh();
        ShooterMotorVoltage.refresh();

        // Convert shooter angular velocity (rot/s) to linear velocity (m/s)
        ShooterMotorAngularVelocity.refresh();
        double shooterLinearMps = 
        ShooterMotorAngularVelocity.getValue().in(RotationsPerSecond)
           * ShooterConstants.kShooterMotorConfiguration.finalDiameterMeters
           * Math.PI;
        
        inputs.kRotationalMotorPosition = 
            Rotation2d.fromRotations(RotationalMotorPosition.getValue().in(Units.Rotation));
        inputs.kPivotMotorPosition = 
            Rotation2d.fromRotations(PivotMotorPosition.getValue().in(Units.Rotation));  
            
        inputs.kRotationalMotorVelocity = RotationalMotorVelocity.getValue();
        inputs.kPivotMotorVelocity = PivotMotorVelocity.getValue();
        inputs.kShooterMotorLinearVelocity = Units.MetersPerSecond.of(shooterLinearMps);
        inputs.kShooterMotorAngularVelocity = ShooterMotorAngularVelocity.getValue();
        
        inputs.kRotationalMotorCurrent = RotationalMotorCurrent.getValue();
        inputs.kPivotMotoCurrent = PivotMotorCurrent.getValue();
        
        inputs.kRotationalMotorVelocity = RotationalMotorVelocity.getValue();
        inputs.kPivotMotorVelocity = PivotMotorVelocity.getValue();
    }
    public boolean getIntakeProjectile(){
        return true;
    }
    
    public void setPivotMotorRotation(Rotation2d rotation ){
        pivotMotor.setSetpoint(rotation);
    }
    public void setRotationalMotorRotation(Rotation2d rotation){
        rotationalMotor.setSetpoint(rotation);
    }
    public void setShooterMotorLinearVelocity(LinearVelocity velocity){
        shooterMotor.setSetpoint(velocity);
    }
    public void setShooterMotorAngularVelocity(AngularVelocity velocity){
        shooterMotor.setSetpoint(velocity);
    }
}
