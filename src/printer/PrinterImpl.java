package src.printer;

import src.entity.Car;
import src.entity.Plane;
import src.entity.Transport;

import java.util.List;

public class PrinterImpl implements Printer {
    private static PrinterImpl INSTANCE;

    private PrinterImpl() {
    }

    public static PrinterImpl getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new PrinterImpl();
        }
        return INSTANCE;
    }

    @Override
    public void printTransports(List<Transport> transports) {
        System.out.println("Данные о транспортах: ");
        transports.forEach(System.out::println);
    }

    @Override
    public void printCars(List<Car> cars) {
        System.out.println("Данные о машинах: ");
        cars.forEach(System.out::println);
    }

    @Override
    public void printPlanes(List<Plane> planes) {
        System.out.println("Данные о самолетах: ");
        planes.forEach(System.out::println);
    }

    @Override
    public void printTransportObject(Transport transport){
        System.out.println("Данные о транспорте: " + transport);
    }

    @Override
    public void printCarObject(Car car){
        System.out.println("Данные о машине: " + car);
    }

    @Override
    public void printPlaneObject(Plane plane){
        System.out.println("Данные о самолете: " + plane);
    }
}
