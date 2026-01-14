package Vehicles;

import Exceptions.*;
import Interfaces.*;

public class CargoShip extends WaterVehicle implements CargoCarrier, Maintainable,FuelConsumable
{
    private final double cargoCapacity = 50000.0;
    private double currentCargo;
    private boolean maintenanceNeeded;
    private double fuelLevel;
    private int maintenanceCount = 0;

    public CargoShip(String id, String model, double maxSpeed,double currentMileage, boolean hasSail) throws InvalidOperationException
    {
        super(id, model, maxSpeed,currentMileage, hasSail);
        this.currentCargo = 0;
        this.maintenanceNeeded = false;
        this.fuelLevel = 0;
    }

    @Override
    public void move(double distance) throws InvalidOperationException,InsufficientFuelException
    {
        if (distance<0)
        {
            throw new InvalidOperationException("Distance cannot be negative");
        }

        if (hasSail()==false)
        {
            double fuel_needed = distance / calculateFuelEfficiency();

            if (fuelLevel < fuel_needed)
            {
                throw new InsufficientFuelException("Insufficient fuel for journey");
            }

            fuelLevel = fuelLevel - fuel_needed; // Using the fuel
        }

        addMileage(distance);

        //info
        System.out.println("Sailing with cargo...");
        if (!hasSail())
        {
            double fuelUsed = distance / calculateFuelEfficiency();
            System.out.println("Fuel used- " + fuelUsed + " liters");
            System.out.println("Fuel remaining- " + fuelLevel + " liters");
        }
        else
        {
            System.out.println("Using sail - no fuel consumption");
        }
        System.out.println("Current cargo load- " + currentCargo + " kg");
    }

    @Override
    public double calculateFuelEfficiency()
    {
        if (!hasSail())
        {
            return 4.0;
        }
        return 0.0;
    }
    @Override
    public double getFuelLevel()
    {
        return fuelLevel;
    }


    public double consumeFuel(double distance) throws InsufficientFuelException,InvalidOperationException
    {
        if (hasSail())
        {
            throw new InvalidOperationException("While on sail it wont consume fuel");
        }
        double fuelNeeded = distance / calculateFuelEfficiency();
        if (fuelLevel < fuelNeeded) {
            throw new InsufficientFuelException("Not enough fuel");
        }
        fuelLevel = fuelLevel - fuelNeeded;
        return fuelNeeded;
    }
    public void refuel(double fuelamt) throws InvalidOperationException
    {
        if (fuelamt<0)
        {
            throw new InvalidOperationException("Invalid refuel amount");
        }

        fuelLevel += fuelamt;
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
        System.out.println("The Cargoship- "+getId());
        System.out.println("Has been maintained");
        maintenanceCount++;
    }

}
