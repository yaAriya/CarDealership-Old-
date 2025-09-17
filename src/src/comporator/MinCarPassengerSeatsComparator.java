package src.comporator;

import java.util.Comparator;

import src.entity.Car;

public class MinCarPassengerSeatsComparator implements Comparator<Car> {

    public int compareMinByPassengerSeats(Car car1, Car car2){
     return car1.getPassengerSeatsNumber()- car2.getPassengerSeatsNumber();
    }
}
