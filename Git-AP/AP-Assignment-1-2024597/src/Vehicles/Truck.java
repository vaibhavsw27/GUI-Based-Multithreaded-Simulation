package Vehicles;

import Exceptions.*;
import Interfaces.*;


public class Truck extends LandVehicle implements FuelConsumable, CargoCarrier, Maintainable
{
    private double fuelLevel;
    private final double cargoCapacity = 5000.0;
    private double currentCargo;
    private boolean maintenanceNeeded;
    private int maintenanceCount = 0;

    public Truck(String id, String model, double maxSpeed,double currentMileage, int numWheels) throws InvalidOperationException
    {
        super(id, model, maxSpeed,currentMileage, numWheels);
        this.fuelLevel = 0;
        this.currentCargo = 0;
        this.maintenanceNeeded = false;
    }

    @Override
    public void move(double distance) throws InvalidOperationException, InsufficientFuelException
    {
        if (distance < 0)
        {
            throw new InvalidOperationException("Distance negative error");
        }

        double fuel_needed = distance / calculateFuelEfficiency();

        if (fuelLevel < fuel_needed)
        {
            throw new InsufficientFuelException("Fuel not enough");
        }

        fuelLevel=fuelLevel-fuel_needed; // Using the fuel
        addMileage(distance);



        System.out.println("Hauling Cargo");
        System.out.println("Distance traveled on road- " + distance + " km");
        System.out.println("Fuel used- " + fuel_needed+ " liters");
        System.out.println("Fuel remaining- " + fuelLevel + " liters");
        System.out.println("Current cargo load- " + currentCargo + " kg");

    }

    @Override
    public double calculateFuelEfficiency()
    {
        double base_efficiency = 8.0;

        double threshold=cargoCapacity * 0.5;
        if (currentCargo>threshold) //more than 50 percent capacity
        {
            double f_efficiency=base_efficiency * 0.9;
            return f_efficiency;//after decreasing efficiency by 10 percent
        }
        else
        {
            return base_efficiency;
        }
    }

    @Override
    public double getFuelLevel()
    {
        return fuelLevel;
    }

    @Override
    public void refuel(double fuelamt) throws InvalidOperationException
    {
        if (fuelamt<0)
        {
            throw new InvalidOperationException("Invalid refuel amount");
        }

        fuelLevel += fuelamt;
    }

    @Override
    public double consumeFuel(double distance) throws InsufficientFuelException
    {
        double fuel_needed = distance / calculateFuelEfficiency();
        if (fuelLevel < fuel_needed)
        {
            throw new InsufficientFuelException("Not enough fuel");
        }
        fuelLevel=fuelLevel-fuel_needed;
        return fuel_needed;
    }


    //cargo operations
    @Override
    public void loadCargo(double weight) throws OverloadException, InvalidOperationException
    {
        if (weight <0)
        {
            throw new InvalidOperationException("Cargo weight cant be negative");
        }
        if (currentCargo + weight >cargoCapacity)
        {
            throw new OverloadException("There is a cargo overload");
        }
        currentCargo = currentCargo + weight;
    }

    @Override
    public void unloadCargo(double weight) throws InvalidOperationException
    {
        if (weight < 0)
        {
            throw new InvalidOperationException("Cargo weight cant be negative");
        }

        if (weight > currentCargo)
        {
            throw new InvalidOperationException("Cannot remove more weight than there already is");
        }
        currentCargo = currentCargo - weight;
    }


    @Override
    public double getCargoCapacity()
    {
        return cargoCapacity;
    }

    @Override
    public double getCurrentCargo()
    {
        return currentCargo;
    }





    //maintainence issues
    @Override
    public void scheduleMaintenance()
    {
        maintenanceNeeded = true;
    }

    @Override
    public boolean needsMaintenance()
    {
        double mileage = getCurrentMileage();
        double nextThreshold = (maintenanceCount + 1) * 10000;
        return mileage >= nextThreshold;
    }

    @Override
    public void performMaintenance()
    {
        maintenanceNeeded=false;
        System.out.println("The truck- "+getId());
        System.out.println("Has been maintained");
        maintenanceCount++;
    }

}
