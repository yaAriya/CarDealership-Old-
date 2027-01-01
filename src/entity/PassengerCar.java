package src.entity;

import java.util.Objects;

public class PassengerCar extends Car {
    private int backRows;

    public PassengerCar(){}

    public PassengerCar (int id, int wheels,int power, String color, String  brand, String motorType, int passengerSeats, int stopSignals, int backRows){
        super(id, wheels, power, color, brand, motorType, passengerSeats, stopSignals);
            this.backRows = backRows;
    }

    public int getBackRows() {
        return backRows;
    }

    public void setBackRows(int backRows) {
        this.backRows = backRows;
    }

    @Override
    public int hashCode(){
        return Objects.hash(super.hashCode(),backRows);
    }

    @Override
    public boolean equals(Object obj){
        if(!(obj instanceof PassengerCar passengerCar)) return false;
        return super.equals(obj) && backRows == passengerCar.backRows;
    }

    @Override
    public PassengerCar clone() throws CloneNotSupportedException {
        return (PassengerCar) super.clone();
    }

    @Override
    public String toString(){
        return super.toString() + ", " + backRows;
    }
}
