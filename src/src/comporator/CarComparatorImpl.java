package src.comporator;

import src.entity.Car;

public class CarComparatorImpl implements CarComparator {
        @Override
        public int compareByMinPassengerSeats(Car car1, Car car2){
            return car1.getPassengerSeatsNumber()- car2.getPassengerSeatsNumber();
        }
    }
