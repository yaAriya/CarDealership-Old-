package src.main;

import src.entity.Plane;
import src.entity.Transport;

import src.comporator.MaxWheelsComparator;

import src.initializer.Initializer;
import src.printer.PrinterImpl;

import src.entity.Car;
import src.service.*;


import java.util.List;
import java.util.Scanner;

public class Main {
    public static Initializer initializer = Initializer.getInstance();
    public static PrinterImpl printer = PrinterImpl.getInstance();
    public static TransportServiceImpl transportService = TransportServiceImpl.getInstance();
    public static CarServiceImpl carService = CarServiceImpl.getInstance();
    public static PlaneServiceImpl planeService = PlaneServiceImpl.getInstance();


    public static void main(String[] args) {
        List<Car> firstCarShowroom = initializer.initializeCar();
        List<Plane> firstPlaneShowroom = initializer.initializePlane();
        List<Transport> transportShowroom = initializer.initializeTransport();

        PrinterImpl.getInstance().printCars(carService.getCars());
        PrinterImpl.getInstance().printPlanes(planeService.getPlanes());
        PrinterImpl.getInstance().printTransports(transportService.getTransports());

        MaxWheelsComparator maxWheelsComparator = new MaxWheelsComparator();
        firstCarShowroom.sort(maxWheelsComparator);
        printer.printCars(firstCarShowroom);
    }
}

      /*  Scanner scanner = new Scanner(System.in);
      // int[] IDOfObjectsByUser = new int[2];// Подумать как вписать кол-во вызовов nextInt
        System.out.println("Введите ID первого объекта, который Вы бы хотели сравнить");
        int IDOfFirstObjectByUser = scanner.nextInt();
       // IDOfObjectsByUser[0] = IDOfFirstObjectByUser;
        System.out.println("Введите ID второго объекта, который Вы бы хотели сравнить");
        int IDOfSecondObjectByUser = scanner.nextInt();
       // IDOfObjectsByUser[1] = IDOfSecondObjectByUser;
        scanner.close();
        */
            // private static final String messageForTransport = "Среди транспортов такого объекта нет";
            // private static final String messageForCar = "Среди машин такого объекта нет";
            // private static final String messageForPlane = "Среди самолетов нет вашего объекта";


   /*  public static void checkingPresenceOfFirstObjectByID(List<Transport> firstTransportShowroom, List<Car> firstCarShowroom, List<Plane> firstPlaneShowroom,int[] IDOfObjectsByUser, int IDOfFirstObjectByUser, int IDOfSecondObjectByUser){
        for(int i = 0; i<IDOfObjectsByUser.length; i++) {
            if (checkingPresenceOfObjectByIDFromTransport(firstTransportShowroom, IDOfObjectsByUser[i], messageForTransport) == 1) {
            } else {
                if (checkingPresenceOfObjectByIDFromCar(firstCarShowroom, IDOfObjectsByUser[i], messageForCar) == 1) {
                } else {
                    if (checkingPresenceOfObjectByIDFromPlane(firstPlaneShowroom, IDOfObjectsByUser[i], messageForPlane) == 1) {
                    }

            public static Transport checkingPresenceOfObjectByIDFromTransport(List<Transport> transports, int IDOfObjectByUser) {
            Transport firstResultForTransport = findObjectByIDFromTransport(transports, IDOfObjectByUser);
            if (firstResultForTransport != null) {
                // System.out.println(firstResultForTransport);
                return firstResultForTransport;
            } else {
                return null;
            }
        }
            public static Car checkingPresenceOfObjectByIDFromCar(List<Car> cars, int IDOfObjectByUser) {
            Car firstResultForCar = findObjectByIDFromCars(cars, IDOfObjectByUser);
            if (firstResultForCar != null) {
                // System.out.println(firstResultForCar);
                return firstResultForCar;
            } else {
                return null;
            }
        }

            public static Plane checkingPresenceOfObjectByIDFromPlane(List<Plane> planes, int IDOfObjectByUser){
            Plane firstResultForPlanes = findObjectByIDFromPlanes(planes, IDOfObjectByUser);
            if (firstResultForPlanes != null) {
                // System.out.println(firstResultForPlanes);
                return firstResultForPlanes;
            } else {
                return null;
            }
        }
        }


    }
}*/
