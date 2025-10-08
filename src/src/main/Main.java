package src.main;

import src.comporator.MaxPassengerSeatsComparator;
import src.entity.Plane;
import src.entity.Transport;

import src.comporator.MaxWheelsComparator;

import src.initializer.Initializer;
import src.printer.PrinterImpl;

import src.entity.Car;
import src.service.*;


import java.util.Collections;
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

        printer.printCars(carService.getCars());
        //printer.printPlanes(planeService.getPlanes());
        //printer.printTransports(transportService.getTransports());

        Collections.sort(firstCarShowroom);
        printer.printCars(firstCarShowroom);

        MaxPassengerSeatsComparator comparator = new MaxPassengerSeatsComparator();
        firstCarShowroom.sort(comparator);
        printer.printCars(firstCarShowroom);
    }
}
