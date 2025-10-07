package src.filter;

import src.entity.Car;

import java.util.ArrayList;

import java.util.List;

public class CarFilter {
    public static List<Car> filterCarByPassengerSeatsNumber(List<Car> cars) {

        List<Car> filteredByPassengerSeatsNumberCars = new ArrayList<>();
        for (Car car: cars) {
           if (car.getPassengerSeats()>3){
               filteredByPassengerSeatsNumberCars.add(car);
           }
        }
        return filteredByPassengerSeatsNumberCars;
    }
    public static List<Car> filterCarByPower(List<Car> cars){
        List<Car> filteredByPowerCar = new ArrayList<>();
        for (Car car: cars){
            if (car.getPower() < 380) {
                filteredByPowerCar.add(car);
            }
        }
        return filteredByPowerCar;
    }
}
