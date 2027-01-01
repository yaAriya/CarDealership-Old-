package src.initializer;

import src.entity.Plane;

import src.entity.Car;

import src.entity.Transport;

import java.util.ArrayList;

import java.util.List;

public class Initializer {
    public static Initializer INSTANCE;

    private Initializer(){}

    public static Initializer getInstance(){
        if(INSTANCE == null){
            INSTANCE = new Initializer();
        }
        return INSTANCE;
    }

    public List <Transport> initializeTransport(){
        List<Transport> firstTransportShowroom = new ArrayList<>();

        Transport firstTransport = new Transport(1, 4, 87, "black", "Audi", "petrol", 5);

        firstTransportShowroom.add(firstTransport);
        return firstTransportShowroom;
    }

    public List <Car> initializeCar(){
        List<Car> firstCarShowroom = new ArrayList<>();

        Car firstCar = new Car(1, 4, 249, "black", "Audi", "petrol", 5, 4);
        Car secondCar =  new Car(2, 4, 85, "grey", "BMW", "diesel", 4, 2);
        Car thirdCar = new Car(3, 4, 300, "White", "Mercedes", "electricity", 5, 4);

        firstCarShowroom.add(firstCar);
        firstCarShowroom.add(thirdCar);
        firstCarShowroom.add(secondCar);

        return firstCarShowroom;
    }

    public List <Plane> initializePlane(){
        List <Plane> firstPlaneShowroom = new ArrayList<>();

        Plane firstPlane = new Plane(1, 2, 390, "white", "Belavia", "petrol", 40, 2, 4, 4 );
        Plane secondPlane =  new Plane(2, 3, 360, "blue", "Belavia", "petrol", 45, 2, 4, 4 );
        //Plane thirdPlane = secondPlane.clone();

        firstPlaneShowroom.add(firstPlane);
        firstPlaneShowroom.add(secondPlane);
        //firstPlaneShowroom.add(thirdPlane);

            return firstPlaneShowroom;
    }
}
