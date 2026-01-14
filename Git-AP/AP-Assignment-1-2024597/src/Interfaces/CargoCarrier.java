package Interfaces;

import Exceptions.*;

public interface CargoCarrier
{
    double getCargoCapacity();
    double getCurrentCargo();
    void loadCargo(double weight) throws OverloadException,InvalidOperationException;
    void unloadCargo(double weight) throws InvalidOperationException;

}
