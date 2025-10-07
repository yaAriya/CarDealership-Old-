package src.entity;

import java.util.Objects;

public class Car extends Transport {
    private int stopSignals;

    public Car(){
    }

    public Car (int id, int wheels,int power, String color, String  brand, String motorType, int passengerSeats, int stopSignals){
        super(id, wheels, power, color, brand, motorType, passengerSeats);
        this.stopSignals = stopSignals;
    }

    public int getStopSignals() {
        return stopSignals;
    }

    public void setStopSignals(int stopSignals) {
        this.stopSignals = stopSignals;
    }

    @Override
    public int hashCode(){
        return Objects.hash(super.hashCode(),stopSignals);
    }

    public boolean equals(Object obj){
        if (!(obj instanceof Car car)) {
            return false;
        }
        return super.equals(obj) && stopSignals == car.stopSignals;
    }

    @Override
    public Car clone() throws CloneNotSupportedException{
        return (Car) super.clone();
    }

    @Override
    public String toString(){
        return super.toString() + "," + stopSignals;
    }
}
