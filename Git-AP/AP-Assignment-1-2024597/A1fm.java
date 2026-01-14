//import Vehicles.*;
//import Exceptions.*;
//import Interfaces.*;
//import java.util.*;
//import java.io.*;
//
//public class FleetManager
//{
//    private List<Vehicle> fleet;
//
//    public FleetManager()
//    {
//        this.fleet = new ArrayList<>();
//    }
//
//
//    public void addVehicle(Vehicle v) throws InvalidOperationException
//    {
//        if (v==null)
//        {
//            throw new InvalidOperationException("Empty vehicle is not valid");
//        }
//
//        for (int i = 0; i < fleet.size(); i++)
//        {
//            Vehicle vehicle_infleet=fleet.get(i);
//            String vname=v.getId();
//            String v_infleetname=vehicle_infleet.getId();
//            if (v_infleetname.equals(vname))
//            {
//                throw new InvalidOperationException("Vehicle with the ID-"+v.getId()+" already exists");
//            }
//        }
//        fleet.add(v);
//    }
//
//
//
//    public void removeVehicle(String id) throws InvalidOperationException
//    {
//        if (id == null)
//        {
//            throw new InvalidOperationException("Vehicle ID cannot be empty");
//        }
//
//        Vehicle v_remove=null;
//        int count=0;
//        while (count<fleet.size())
//        {
//            Vehicle vehicle_infleet=fleet.get(count);
//            String v_infleetname=vehicle_infleet.getId();
//
//            if (v_infleetname.equals(id))
//            {
//                v_remove=vehicle_infleet;
//                break;
//            }
//            count++;
//        }
//
//        if (v_remove == null)
//        {
//            throw new InvalidOperationException("Vehicle with the ID-" +id+ " not found");
//        }
//
//        fleet.remove(v_remove);
//    }
//
//
//
//    public void startAllJourneys(double distance)
//    {
//        System.out.println("All your vehicles have started moving..");
//
//        int count=0;
//        while (count<fleet.size())
//        {
//            Vehicle vehicle_infleet = fleet.get(count);
//            String v_infleetname = vehicle_infleet.getId();
//
//            try
//            {
//                vehicle_infleet.move(distance);
//            }
//            catch (InvalidOperationException e)
//            {
//                System.out.println("There is an issue with vehicle " + v_infleetname);
//            }
//            catch (InsufficientFuelException e)
//            {
//                System.out.println("There is a fuel exception with vehicle "+v_infleetname);
//            }
//
//            count++;
//
//        }
//        System.out.println("All vechiles have completed their journey");
//    }
//
//
//
//
//    public double getTotalFuelConsumption(double distance)
//    {
//        double final_fuel = 0.0;
//        int count=0;
//        while (count < fleet.size())
//        {
//            Vehicle vehicle_infleet = fleet.get(count);
//            String v_id=vehicle_infleet.getId();
//            if (vehicle_infleet instanceof FuelConsumable)
//            {
//
//                FuelConsumable fuelVehicle=null;
//                fuelVehicle=(FuelConsumable) vehicle_infleet;
//
//                try
//                {
//                    double starting_fuel= fuelVehicle.getFuelLevel();
//                    double used= fuelVehicle.consumeFuel(distance);
//                    final_fuel=final_fuel+used;
//                }
//                catch (InvalidOperationException e)
//                {
//                    System.out.println("There is an issue with vehicle "+v_id);
//                }
//                catch (InsufficientFuelException e)
//                {
//                    System.out.println("There is a fuel exception with vehicle "+v_id);
//                }
//
//            }
//
//
//            count++;
//        }
//        return final_fuel;
//    }
//
//
//
//
//
//
//    // Maintain all vehicles that need maintenance
//    public void maintainAll()
//    {
//        System.out.println("Maintaining the vehicles");
//        int count = 0;
//        while (count < fleet.size())
//        {
//            Vehicle vehicle_infleet = fleet.get(count);
//
//            if (vehicle_infleet instanceof Maintainable)
//            {
//                Maintainable maintainableVehicle = null;
//                maintainableVehicle = (Maintainable) vehicle_infleet;
//
//                boolean needs_maintainence=maintainableVehicle.needsMaintenance();
//                if (needs_maintainence)
//                {
//                    maintainableVehicle.performMaintenance();
//                }
//            }
//            count++;
//        }
//        System.out.println("All the vehicles are maintaine");
//    }
//
//
//
//
//    public List<Vehicle> searchByType(Class<?> type)
//    {
//        List<Vehicle> result = new ArrayList<>();
//
//        int index = 0;
//        while (index < fleet.size())
//        {
//            Vehicle vehicle_infleet=    fleet.get(index);
//
//            boolean match = type.isInstance(vehicle_infleet);
//            if (match)
//            {
//                result.add(vehicle_infleet);
//            }
//
//            index++;
//        }
//
//        return result;
//    }
//
//
//
//    public void sortFleetByEfficiency()
//    {
//        System.out.println("Sorting the fleet based on fuel efficiency-");
//        Collections.sort(fleet);
//
//
//    }
//
//
//
//
//
//    public void generateReport()
//    {
//        System.out.println("Heres the Fleet management report");
//
//
//        System.out.println("No. of Vehicles- " + fleet.size());
//
//
//        int carCount = 0;
//        int truckCount = 0;
//        int busCount = 0;
//        int airplaneCount = 0;
//        int cargoShipCount = 0;
//
//        double totalMileage = 0.0;
//        double totalEfficiency = 0.0;
//        int fuelVehicleCount = 0;
//
//        int count = 0;
//        while (count < fleet.size())
//        {
//            Vehicle vehicle = fleet.get(count);
//            if (vehicle instanceof Car)
//            {
//                carCount++;
//            }
//            else if (vehicle instanceof Truck)
//            {
//                truckCount++;
//            }
//            else if (vehicle instanceof Bus)
//            {
//                busCount++;
//            }
//            else if (vehicle instanceof Airplane)
//            {
//                airplaneCount++;
//            }
//            else if (vehicle instanceof CargoShip)
//            {
//                cargoShipCount++;
//            }
//            count++;
//            totalMileage += vehicle.getCurrentMileage();
//
//            double efficiency = vehicle.calculateFuelEfficiency();
//            if (efficiency > 0)
//            {
//                totalEfficiency += efficiency;
//                fuelVehicleCount++;
//            }
//        }
//
//
//        System.out.println("Vehicle Types-");
//        if (carCount > 0)
//        {
//            System.out.println("Car- " + carCount);
//        }
//        if (truckCount > 0)
//        {
//            System.out.println("Truck- " + truckCount);
//        }
//        if (busCount > 0)
//        {
//            System.out.println("Bus- " + busCount);
//        }
//        if (airplaneCount > 0)
//        {
//            System.out.println("Airplane- " + airplaneCount);
//        }
//        if (cargoShipCount > 0)
//        {
//            System.out.println("CargoShip- " + cargoShipCount);
//        }
//
//
//        if (fleet.size() == 0)
//        {
//            System.out.println("There are no vehicles in the fleet");
//        }
//
//
//        double avg_efficiency = 0.0;
//        if (fuelVehicleCount > 0)
//        {
//            avg_efficiency = totalEfficiency / fuelVehicleCount;
//        }
//        else
//        {
//            avg_efficiency=0.0;
//        }
//
//
//        System.out.println("Average Fuel Efficiency- " + avg_efficiency + " km/l");
//        System.out.println("Total Fleet Mileage- " + totalMileage+ " km");
//
//
//        List<Vehicle> maintenanceNeeded = getVehiclesNeedingMaintenance();
//
//
//        System.out.println("Vehicles that need maintainence- " +maintenanceNeeded.size());
//
//        if (maintenanceNeeded.size() == 0)
//        {
//            System.out.println("No vehicles need maintenance");
//        }
//        else
//        {
//            System.out.print("IDs of vehicles needing maintainence-");
//            for (int i=0;i<maintenanceNeeded.size();i++)
//            {
//                System.out.println(i+1+") "+maintenanceNeeded.get(i).getId());
//
//            }
//        }
//
//    }
//
//
//
//
//    public List<Vehicle> getVehiclesNeedingMaintenance()
//    {
//        List<Vehicle> maintenanceList = new ArrayList<>();
//        int count = 0;
//        while (count < fleet.size())
//        {
//            Vehicle vehicle_infleet = fleet.get(count);
//
//            if (vehicle_infleet instanceof Maintainable)
//            {
//                Maintainable maintainableVehicle = (Maintainable) vehicle_infleet;
//                if (maintainableVehicle.needsMaintenance())
//                {
//                    maintenanceList.add(vehicle_infleet);
//                }
//            }
//            count++;
//        }
//        return maintenanceList;
//    }
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//    public void saveToFile(String filename) throws IOException
//    {
//        try (PrintWriter writer = new PrintWriter(new FileWriter(filename)))
//        {
//            int count = 0;
//            while (count < fleet.size())
//            {
//                Vehicle vehicle = fleet.get(count);
//                String csvLine = "";
//
//                if (vehicle instanceof Car)
//                {
//                    Car car = (Car)vehicle;
//                    csvLine = "Car," + car.getId() + "," + car.getModel() + "," + car.getMaxSpeed() + "," + car.getCurrentMileage() + "," +car.getFuelLevel() + "," + car.getCurrentPassengers();
//                }
//                else if (vehicle instanceof Truck)
//                {
//                    Truck truck = (Truck) vehicle;
//                    csvLine = "Truck," + truck.getId() + "," + truck.getModel() + "," + truck.getMaxSpeed() + "," + truck.getCurrentMileage() + "," + truck.getFuelLevel() + "," + truck.getCurrentCargo();
//                }
//                else if (vehicle instanceof Bus)
//                {
//                    Bus bus = (Bus) vehicle;
//                    csvLine = "Bus," + bus.getId() + "," + bus.getModel() + "," + bus.getMaxSpeed() + "," + bus.getCurrentMileage() + "," + bus.getFuelLevel() + "," + bus.getCurrentCargo() + "," + bus.getCurrentPassengers();
//                }
//                else if (vehicle instanceof Airplane)
//                {
//                    Airplane airplane = (Airplane) vehicle;
//                    csvLine = "Airplane," + airplane.getId() + "," + airplane.getModel() + "," + airplane.getMaxSpeed() + "," + airplane.getCurrentMileage() + "," + airplane.getFuelLevel() + "," + airplane.getCurrentCargo() + "," + airplane.getCurrentPassengers();
//                }
//                else if (vehicle instanceof CargoShip)
//                {
//                    CargoShip ship = (CargoShip) vehicle;
//                    csvLine = "CargoShip," + ship.getId() + "," + ship.getModel() + "," + ship.getMaxSpeed() + "," + ship.getCurrentMileage() + "," + ship.getFuelLevel() + "," + ship.getCurrentCargo();
//                }
//
//                writer.println(csvLine);
//                count++;
//
//            }
//            System.out.println("The fleet was saved- " + filename);
//        }
//        catch (IOException e)
//        {
//            System.out.println("There was an error saving the file");
//        }
//    }
//
//
//
//    // due to difficulty retrieving info from csv ,i cannot retrieve fuel levels mileage etc
//    public void loadFromFile(String filename) throws IOException, InvalidOperationException
//    {
//        BufferedReader read = null;
//        try
//        {
//            read = new BufferedReader(new FileReader(filename));
//
//            String l = null;
//            while ((l = read.readLine()) != null)
//            {
//                if (!l.trim().isEmpty())
//                {
//
//                    try {
//                        String[] parts = l.split(",");
//                        if (parts.length<4)
//                        {
//                            System.out.println("Invalid CSV line- " + l);
//                            continue;
//                        }
//
//                        String type = parts[0].trim();
//                        String id = parts[1].trim();
//                        String model = parts[2].trim();
//                        double maxSpeed = Double.parseDouble(parts[3].trim());
//                        double mileage  = Double.parseDouble(parts[4].trim());
//
//                        Vehicle vehicle = null;
//
//                        if (type.equals("Car"))
//                        {
//                            vehicle = new Car(id, model,maxSpeed,mileage,4);
//                        }
//                        else if (type.equals("Truck"))
//                        {
//                            vehicle = new Truck(id, model, maxSpeed,mileage, 6);
//                        }
//                        else if (type.equals("Bus"))
//                        {
//                            vehicle = new Bus(id, model, maxSpeed, mileage,6);
//                        }
//                        else if (type.equals("Airplane"))
//                        {
//                            vehicle = new Airplane(id, model, maxSpeed, mileage,10000.0);
//                        }
//                        else if (type.equals("CargoShip"))
//                        {
//                            vehicle = new CargoShip(id, model, maxSpeed, mileage,false);
//                        }
//                        else
//                        {
//                            System.out.println("Unknown vehicle type- " + type);
//                            continue;
//                        }
//
//
//                        if (vehicle != null)
//                        {
//                            addVehicle(vehicle);
//                        }
//
//                    }
//                    catch (Exception e)
//                    {
//                        System.out.println("Error parsing CSV line- " + l );
//
//                    }
//                }
//            }
//            System.out.println("Fleet loaded from " + filename);
//        }
//        catch (IOException e)
//        {
//            System.out.println("There was an error while loading the file");
//        }
//        finally
//        {
//            if (read != null)
//            {
//                read.close();
//            }
//        }
//    }
//
//
//
//
//
//
//    public List<Vehicle> getFleet()
//    {
//        return new ArrayList<>(fleet);
//    }
//
//    public int getFleetSize()
//    {
//        return fleet.size();
//    }
//
//
//}
