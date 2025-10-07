package src.printer;

import src.entity.Car;
import src.entity.Plane;
import src.entity.Transport;

import java.util.List;

public class PrinterImpl {
    private static PrinterImpl INSTANCE;
    private final String message = "Порядковый номер: %d";

    private PrinterImpl(){
    }

    public static PrinterImpl getInstance(){
      if(INSTANCE == null){
          INSTANCE = new PrinterImpl();
      }
      return INSTANCE;
    }

    public void printTransports(List<Transport> transports){
        for (int i = 0; i < transports.size(); i++){
            System.out.println(String.format("Порядковый номер: %d", i+1));
            System.out.println(transports.get(i).toString());
        }
    }

    public void printCars(List<Car> cars){
        for (int i = 0; i < cars.size(); i++ ){
            System.out.println(String.format(message, i+1, cars.get(i)));
        }
    }

    public void printPlanes(List<Plane> planes){
        for(int i = 0; i < planes.size(); i++){
            System.out.println(String.format(message, i + 1, planes.get(i)));
        }
    }

    /*public void printTransportObject(Transport transport){
        System.out.println(messageForFirstObjectByIDFromTransport + ": " + transport);
    }

    public void printCarObject(Car car){
        System.out.println(messageForFirstObjectByIDFromCar + ": " + car);
    }

    public void printPlaneObject(Plane plane){
        System.out.println(messageForFirstObjectByIDFromPlane + ": " + plane);
    }*/
}
