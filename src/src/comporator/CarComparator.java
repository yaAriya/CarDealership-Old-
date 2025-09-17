package src.comporator;

import src.entity.Car;

public interface CarComparator { // extends Comparator<Car>
    int compareByMinPassengerSeats(Car car1, Car car2);
}
