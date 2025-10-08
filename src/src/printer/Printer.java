package src.printer;

import src.entity.Car;
import src.entity.Plane;
import src.entity.Transport;

import java.util.List;

public interface Printer {
    void printTransports(List<Transport> transports);
    void printCars(List<Car> cars);
    void printPlanes(List<Plane> planes);
    void printTransportObject(Transport transport);
    void printCarObject(Car car);
    void printPlaneObject(Plane plane);
}
