package Management;

import Vehicles.*;
import Exceptions.*;
import Interfaces.*;
import java.util.*;
import java.io.*;


//NOTE- ALL EXTRA CODE IS COMMENTED AND WAS NOT ASKED TO BE DONE IN THE ASSINGMENT FILE

public class FleetManager
{
    private List<Vehicle> fleet;

    private Set<String> uniqueModels;

    private TreeSet<String> vehicleIds;


    //constructor fleet manager
    public FleetManager()
    {
        this.fleet = new ArrayList<>();
        this.uniqueModels = new HashSet<>();
        this.vehicleIds = new TreeSet<>();
    }

    public int getFleetSize()
    {
        return fleet.size();
    }

    public void addVehicle(Vehicle v) throws InvalidOperationException
    {
        if (v == null)
        {
            throw new InvalidOperationException("Empty vehicle is not valid");
        }

        for (int i = 0; i < fleet.size(); i++)
        {
            Vehicle vehicle_infleet = fleet.get(i);
            String vname = v.getId();
            String v_infleetname = vehicle_infleet.getId();
            if (v_infleetname.equals(vname))
            {
                throw new InvalidOperationException("Vehicle with the ID-" + v.getId() + " already exists");
            }
        }
        fleet.add(v);
        uniqueModels.add(v.getModel());
        vehicleIds.add(v.getId());

    }

    public void removeVehicle(String id) throws InvalidOperationException
    {
        if (id == null)
        {
            throw new InvalidOperationException("Vehicle ID cannot be empty");
        }

        Vehicle v_remove = null;
        int count = 0;
        while (count < fleet.size())
        {
            Vehicle vehicle_infleet = fleet.get(count);
            String v_infleetname = vehicle_infleet.getId();

            if (v_infleetname.equals(id))
            {
                v_remove = vehicle_infleet;
                break;
            }
            count++;
        }

        if (v_remove == null)
        {
            throw new InvalidOperationException("Vehicle with the ID-" + id + " not found");
        }

        fleet.remove(v_remove);
        vehicleIds.remove(v_remove.getId());

        //incase multiple vehicles are of same model
        boolean modelExists = false;
        for (Vehicle v : fleet)
        {
            if (v.getModel().equals(v_remove.getModel()))
            {
                modelExists = true;
                break;
            }
        }
        if (modelExists == false)
        {
            uniqueModels.remove(v_remove.getModel());
        }
    }

    public void startAllJourneys(double distance)
    {
        System.out.println("All your vehicles have started moving..");

        int count = 0;
        while (count < fleet.size())
        {
            Vehicle vehicle_infleet = fleet.get(count);
            String v_infleetname = vehicle_infleet.getId();

            try
            {
                vehicle_infleet.move(distance);
            }
            catch (InvalidOperationException e)
            {
                System.out.println("There is an issue with vehicle " + v_infleetname);
            }
            catch (InsufficientFuelException e)
            {
                System.out.println("There is a fuel exception with vehicle " + v_infleetname);
            }

            count++;

        }
        System.out.println("All vechiles have completed their journey");
    }

    public double getTotalFuelConsumption(double distance)
    {
        double final_fuel = 0.0;
        int count = 0;
        while (count < fleet.size())
        {
            Vehicle vehicle_infleet = fleet.get(count);
            String v_id = vehicle_infleet.getId();
            if (vehicle_infleet instanceof FuelConsumable)
            {

                FuelConsumable fuelVehicle = null;
                fuelVehicle = (FuelConsumable) vehicle_infleet;

                try
                {
                    double starting_fuel = fuelVehicle.getFuelLevel();
                    double used = fuelVehicle.consumeFuel(distance);
                    final_fuel = final_fuel + used;
                }
                catch (InvalidOperationException e)
                {
                    System.out.println("There is an issue with vehicle " + v_id);
                }
                catch (InsufficientFuelException e)
                {
                    System.out.println("There is a fuel exception with vehicle " + v_id);
                }

            }


            count++;
        }
        return final_fuel;
    }


    public void maintainAll()
    {
        System.out.println("Maintaining the vehicles");
        int count = 0;
        while (count < fleet.size()) {
            Vehicle vehicle_infleet = fleet.get(count);

            if (vehicle_infleet instanceof Maintainable)
            {
                Maintainable maintainableVehicle = null;
                maintainableVehicle = (Maintainable) vehicle_infleet;

                boolean needs_maintainence = maintainableVehicle.needsMaintenance();
                if (needs_maintainence)
                {
                    maintainableVehicle.performMaintenance();
                }
            }
            count++;
        }
        System.out.println("All the vehicles are maintained");
    }


    public List<Vehicle> searchByType(Class<?> type)
    {
        List<Vehicle> result = new ArrayList<>();

        int index = 0;
        while (index < fleet.size()) {
            Vehicle vehicle_infleet = fleet.get(index);

            boolean match = type.isInstance(vehicle_infleet);
            if (match) {
                result.add(vehicle_infleet);
            }

            index++;
        }

        return result;
    }

    ///
    public void sortMaxspeed()
    {
        Collections.sort(fleet, new Comparator<Vehicle>()
        {
            @Override
            public int compare(Vehicle o1, Vehicle o2)
            {
                return Double.compare(o2.getMaxSpeed(), o1.getMaxSpeed());//comparing maxspeeds
            }
        });
        System.out.println("Fleet has been sorted by speed (fastest speed first) ");
    }

    public void sortEfficiency()
    {
        Collections.sort(fleet, new Comparator<Vehicle>()
        {
            @Override
            public int compare(Vehicle o1, Vehicle o2)
            {
                return Double.compare(o2.calculateFuelEfficiency(), o1.calculateFuelEfficiency());//comparing fuel efficiency
            }
        });

        System.out.println("Fleet sorted by fuel efficiency (most efficient first) ");
    }

    public void sortModelName()
    {
        Collections.sort(fleet, new Comparator<Vehicle>()
        {
            @Override
            public int compare(Vehicle o1, Vehicle o2)
            {
                return o1.getModel().compareTo(o2.getModel());//comparing models
            }
        });

        System.out.println("Fleet sorted by model name (Alphabetical order) ");
    }


//    public void sortById()
//    {
//        Collections.sort(fleet, new Comparator<Vehicle>()
//        {
//            public int compare(Vehicle v1, Vehicle v2)
//            {
//                return v1.getId().compareTo(v2.getId());
//            }
//        });
//        System.out.println("Fleet sorted by ID (alphabetical)");
//    }

    public Vehicle getFastestVehicle()
    {
        //Error handling
        if (fleet.isEmpty())
        {
            System.out.println("Fleet is empty");
            return null;
        }

        return Collections.max(fleet, new Comparator<Vehicle>()
        {
            @Override
            public int compare(Vehicle o1, Vehicle o2)
            {
                return Double.compare(o1.getMaxSpeed(), o2.getMaxSpeed());
            }
        });
    }

    public Vehicle getSlowestVehicle()
    {
        //Error handling
        if (fleet.isEmpty())
        {
            System.out.println("Fleet is empty");
            return null;
        }

        return Collections.min(fleet, new Comparator<Vehicle>()
        {
            @Override
            public int compare(Vehicle o1, Vehicle o2)
            {
                return Double.compare(o1.getMaxSpeed(), o2.getMaxSpeed());//comparing maxspeeds
            }
        });
    }



//    public Vehicle getMostEfficientVehicle()
//    {
//        if (fleet.isEmpty())
//        {
//            return null;
//        }
//
//        return Collections.max(fleet, new Comparator<Vehicle>()
//        {
//            public int compare(Vehicle v1, Vehicle v2)
//            {
//                return Double.compare(v1.calculateFuelEfficiency(), v2.calculateFuelEfficiency());
//            }
//        });
//    }
//
//
//    public Vehicle getLeastEfficientVehicle()
//    {
//        if (fleet.isEmpty())
//        {
//            return null;
//        }
//
//        return Collections.min(fleet, new Comparator<Vehicle>()
//        {
//            public int compare(Vehicle v1, Vehicle v2)
//            {
//                return Double.compare(v1.calculateFuelEfficiency(), v2.calculateFuelEfficiency());
//            }
//        });
//    }


    public void displayUniqueModels()
    {
        System.out.println("Unique Models in Fleet- ");

        if (uniqueModels.isEmpty())
        {
            System.out.println("No models in fleet");
        }
        else
        {
            int count = 1;
            for (String model : uniqueModels)
            {
                System.out.println(count + ")" + model);//printing each unique model
                count++;
            }
        }
    }


//    public int getUniqueModelCount()
//    {
//        return uniqueModels.size();
//    }
//

//    public Set<String> getUniqueModels()
//    {
//        return new HashSet<>(uniqueModels);
//    }
//
//    public TreeSet<String> getSortedIds()
//    {
//        return new TreeSet<>(vehicleIds);
//    }




    public List<Vehicle> getVehiclesNeedingMaintenance()
    {
        List<Vehicle> maintenanceList = new ArrayList<>();
        int count = 0;
        while (count < fleet.size())
        {
            Vehicle vehicle_infleet = fleet.get(count);

            if (vehicle_infleet instanceof Maintainable)
            {
                Maintainable maintainableVehicle = (Maintainable) vehicle_infleet;
                if (maintainableVehicle.needsMaintenance())
                {
                    maintenanceList.add(vehicle_infleet);
                }
            }
            count++;
        }
        return maintenanceList;
    }


    public void generateReport()
    {
        System.out.println("Heres the Fleet management report");


        System.out.println("Num of Vehicles- " + fleet.size());


        int carCount = 0;
        int truckCount = 0;
        int busCount = 0;
        int airplaneCount = 0;
        int cargoShipCount = 0;

        double totalMileage = 0.0;
        double totalEfficiency = 0.0;
        int fuelVehicleCount = 0;

        int count = 0;
        while (count < fleet.size())
        {
            Vehicle vehicle = fleet.get(count);
            if (vehicle instanceof Car) {
                carCount++;
            }
            else if (vehicle instanceof Truck)
            {
                truckCount++;
            }
            else if (vehicle instanceof Bus)
            {
                busCount++;
            }
            else if (vehicle instanceof Airplane)
            {
                airplaneCount++;
            }
            else if (vehicle instanceof CargoShip)
            {
                cargoShipCount++;
            }
            count++;
            totalMileage += vehicle.getCurrentMileage();

            double efficiency = vehicle.calculateFuelEfficiency();
            if (efficiency > 0)
            {
                totalEfficiency += efficiency;
                fuelVehicleCount++;
            }
        }


        System.out.println("Vehicle Types-");
        if (carCount > 0)
        {
            System.out.println("Car- " + carCount);
        }
        if (truckCount > 0)
        {
            System.out.println("Truck- " + truckCount);
        }
        if (busCount > 0)
        {
            System.out.println("Bus- " + busCount);
        }
        if (airplaneCount > 0)
        {
            System.out.println("Airplane- " + airplaneCount);
        }
        if (cargoShipCount > 0)
        {
            System.out.println("CargoShip- " + cargoShipCount);
        }


        if (fleet.size() == 0)
        {
            System.out.println("There are no vehicles in the fleet");
        }


        double avg_efficiency = 0.0;
        if (fuelVehicleCount > 0)
        {
            avg_efficiency = totalEfficiency / fuelVehicleCount;
        }
        else
        {
            avg_efficiency = 0.0;
        }


        System.out.println("Average Fuel Efficiency- " + avg_efficiency + " km/l");
        System.out.println("Total Fleet Mileage- " + totalMileage + " km");


        List<Vehicle> maintenanceNeeded = getVehiclesNeedingMaintenance();


        System.out.println("Vehicles that need maintainence- " + maintenanceNeeded.size());

        if (maintenanceNeeded.size() == 0)
        {
            System.out.println("No vehicles need maintenance");
        }
        else
        {
            System.out.print("IDs of vehicles needing maintainence-");
            for (int i = 0; i < maintenanceNeeded.size(); i++)
            {
                System.out.println(i + 1 + ") " + maintenanceNeeded.get(i).getId());

            }
        }

    }



    public List<Vehicle> getFleet()
    {
        return new ArrayList<>(fleet);
    }


    // saving in file
    public void saveToFile(String filename) throws IOException
    {
        PrintWriter writer = null;
        try
        {
            writer = new PrintWriter(new FileWriter(filename));

            int count = 0;
            while (count < fleet.size())
            {
                Vehicle vehicle = fleet.get(count);
                String csvLine = "";

                if (vehicle instanceof Car)
                {
                    Car car = (Car) vehicle;
                    csvLine = "Car," + car.getId() + "," + car.getModel() + "," + car.getMaxSpeed() + "," + car.getCurrentMileage() + "," + car.getFuelLevel() + "," + car.getCurrentPassengers();
                }
                else if (vehicle instanceof Truck)
                {
                    Truck truck = (Truck) vehicle;
                    csvLine = "Truck," + truck.getId() + "," + truck.getModel() + "," + truck.getMaxSpeed() + "," + truck.getCurrentMileage() + "," + truck.getFuelLevel() + "," + truck.getCurrentCargo();
                }
                else if (vehicle instanceof Bus)
                {
                    Bus bus = (Bus) vehicle;
                    csvLine = "Bus," + bus.getId() + "," + bus.getModel() + "," + bus.getMaxSpeed() + "," + bus.getCurrentMileage() + "," + bus.getFuelLevel() + "," + bus.getCurrentCargo() + "," + bus.getCurrentPassengers();
                }
                else if (vehicle instanceof Airplane)
                {
                    Airplane airplane = (Airplane) vehicle;
                    csvLine = "Airplane," + airplane.getId() + "," + airplane.getModel() + "," + airplane.getMaxSpeed() + "," + airplane.getCurrentMileage() + "," + airplane.getFuelLevel() + "," + airplane.getCurrentCargo() + "," + airplane.getCurrentPassengers();
                }
                else if (vehicle instanceof CargoShip)
                {
                    CargoShip ship = (CargoShip) vehicle;
                    csvLine = "CargoShip," + ship.getId() + "," + ship.getModel() + "," + ship.getMaxSpeed() + "," + ship.getCurrentMileage() + "," + ship.getFuelLevel() + "," + ship.getCurrentCargo();
                }

                writer.println(csvLine);
                count++;
            }

            System.out.println("The fleet was saved- " + filename);
        }
        catch (IOException e)
        {
            System.out.println("There was an error saving the file");
            throw e;
        }
        finally
        {
            if (writer != null)
            {
                writer.close();
            }
        }
    }



    public void loadFromFile(String filename) throws IOException, InvalidOperationException
    {
        BufferedReader read = null;
        int loadedCount = 0;

        try
        {
            read = new BufferedReader(new FileReader(filename));

            String line = null;
            while ((line = read.readLine()) != null)
            {
                if (!line.trim().isEmpty())
                {
                    try
                    {
                        String[] parts = line.split(",");

                        if (parts.length < 5)
                        {
                            System.out.println("This line is invalid- "+line);
                            continue;
                        }

                        String type = parts[0].trim();
                        String id = parts[1].trim();
                        String model = parts[2].trim();
                        double maxSpeed = Double.parseDouble(parts[3].trim());
                        double mileage = Double.parseDouble(parts[4].trim());

                        Vehicle vehicle = null;

                        //loading car
                        if (type.equals("Car") && parts.length >= 7)
                        {
                            double fuelLevel = Double.parseDouble(parts[5].trim());
                            int passengers = Integer.parseInt(parts[6].trim());

                            vehicle = new Car(id, model, maxSpeed, mileage, 4);

                            // Restore fuel and passengers
                            if (vehicle instanceof FuelConsumable)
                            {
                                ((FuelConsumable)vehicle).refuel(fuelLevel);
                            }
                            if (vehicle instanceof PassengerCarrier && passengers > 0)
                            {
                                try
                                {
                                    ((PassengerCarrier)vehicle).boardPassengers(passengers);
                                }
                                catch (Exception e)
                                {
                                    System.out.println("error restoring passengers for vehicle " + id);
                                }
                            }
                        }
                        //Loading truck
                        else if (type.equals("Truck") && parts.length >= 7)
                        {
                            double fuelLevel = Double.parseDouble(parts[5].trim());
                            double cargo = Double.parseDouble(parts[6].trim());

                            vehicle = new Truck(id, model, maxSpeed, mileage, 6);

                            // Restore fuel and cargo
                            if (vehicle instanceof FuelConsumable)
                            {
                                ((FuelConsumable)vehicle).refuel(fuelLevel);
                            }
                            if (vehicle instanceof CargoCarrier && cargo > 0)
                            {
                                try
                                {
                                    ((CargoCarrier)vehicle).loadCargo(cargo);
                                }
                                catch (Exception e)
                                {
                                    System.out.println("error restoring cargo for vehicle " + id);
                                }
                            }
                        }
                        //loading bus
                        else if (type.equals("Bus") && parts.length >= 8)
                        {
                            double fuelLevel = Double.parseDouble(parts[5].trim());
                            double cargo = Double.parseDouble(parts[6].trim());
                            int passengers = Integer.parseInt(parts[7].trim());

                            vehicle = new Bus(id, model, maxSpeed, mileage, 6);

                            // Restore fuel, cargo, and passengers
                            if (vehicle instanceof FuelConsumable)
                            {
                                ((FuelConsumable)vehicle).refuel(fuelLevel);
                            }
                            if (vehicle instanceof CargoCarrier && cargo > 0)
                            {
                                try
                                {
                                    ((CargoCarrier)vehicle).loadCargo(cargo);
                                }
                                catch (Exception e)
                                {
                                    System.out.println("error restoring cargo for vehicle- "+ id);
                                }
                            }
                            if (vehicle instanceof PassengerCarrier && passengers > 0)
                            {
                                try
                                {
                                    ((PassengerCarrier)vehicle).boardPassengers(passengers);
                                }
                                catch (Exception e)
                                {
                                    System.out.println("error restoring passengers for vehicle " + id);
                                }
                            }
                        }
                        //loading airplane
                        else if (type.equals("Airplane") && parts.length >= 8)
                        {
                            double fuelLevel = Double.parseDouble(parts[5].trim());
                            double cargo = Double.parseDouble(parts[6].trim());
                            int passengers = Integer.parseInt(parts[7].trim());

                            vehicle = new Airplane(id, model, maxSpeed, mileage, 10000.0);

                            // Restore fuel, cargo, and passengers
                            if (vehicle instanceof FuelConsumable)
                            {
                                ((FuelConsumable)vehicle).refuel(fuelLevel);
                            }
                            if (vehicle instanceof CargoCarrier && cargo > 0)
                            {
                                try
                                {
                                    ((CargoCarrier)vehicle).loadCargo(cargo);
                                }
                                catch (Exception e)
                                {
                                    System.out.println("error restoring cargo for vehicle " + id);
                                }
                            }
                            if (vehicle instanceof PassengerCarrier && passengers > 0)
                            {
                                try
                                {
                                    ((PassengerCarrier)vehicle).boardPassengers(passengers);
                                }
                                catch (Exception e)
                                {
                                    System.out.println("error restoring passengers for vehicle " + id);
                                }
                            }
                        }
                        //loading cargoship
                        else if (type.equals("CargoShip") && parts.length >= 7)
                        {
                            double fuelLevel = Double.parseDouble(parts[5].trim());
                            double cargo = Double.parseDouble(parts[6].trim());

                            vehicle = new CargoShip(id, model, maxSpeed, mileage, false);

                            // Restore fuel and cargo
                            if (vehicle instanceof FuelConsumable)
                            {
                                ((FuelConsumable)vehicle).refuel(fuelLevel);
                            }
                            if (vehicle instanceof CargoCarrier && cargo > 0)
                            {
                                try
                                {
                                    ((CargoCarrier)vehicle).loadCargo(cargo);
                                }
                                catch (Exception e)
                                {
                                    System.out.println("error restoring cargo for vehicle " + id);
                                }
                            }
                        }
                        else
                        {
                            System.out.println("Error with data" + line);
                            continue;
                        }

                        //adding vehicle to fleet
                        if (vehicle != null)
                        {
                            addVehicle(vehicle);
                            loadedCount++;
                        }
                    }
                    catch (NumberFormatException e)
                    {
                        System.out.println("Error");
                    }
                    catch (Exception e)
                    {
                        System.out.println("Error");
                    }
                }
            }

            System.out.println("Fleet loaded from " + filename);
            System.out.println("Successfully loaded " + loadedCount + " vehicles");
        }
        catch (FileNotFoundException e)
        {
            System.out.println("File not found error ");
            throw e;
        }
        catch (IOException e)
        {
            System.out.println("Error reading file");
            throw e;
        }
        finally
        {
            if (read != null)
            {
                try
                {
                    read.close();
                }
                catch (IOException e)
                {
                    System.out.println("Error closing file");
                }
            }
        }

    }





}


