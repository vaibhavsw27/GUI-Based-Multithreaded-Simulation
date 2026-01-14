package Vehicles;

import Exceptions.*;

public abstract class WaterVehicle extends Vehicle
{
    private boolean hasSail;

    public WaterVehicle(String id,String model,double maxSpeed,double currentMileage,boolean hasSail) throws InvalidOperationException
    {
        super(id,model,maxSpeed,currentMileage);
        this.hasSail=hasSail;
    }

    public boolean hasSail()
    {
        return hasSail;
    }

    @Override
    public double estimateJourneyTime(double distance) throws InvalidOperationException
    {
        if (distance<0)
        {
            throw new InvalidOperationException("Distance negative error");
        }
        double speed=getMaxSpeed();
        double baseTime = distance/ speed;
        return baseTime * 1.15;

    }
}
