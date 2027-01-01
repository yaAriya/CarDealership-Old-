package src.entity;

import java.util.Objects;

public class Truck extends Car {
    private int vehicleBody;

    public Truck(){}

    public Truck(int id, int wheels, int power, String color, String  brand, String motorType, int passengerSeats, int stopSignals, int vehicleBody) {
        super(id, wheels, power, color, brand, motorType, passengerSeats, stopSignals);
            this.vehicleBody = vehicleBody;
    }

    public int getVehicleBody() {
        return vehicleBody;
    }

    public void setVehicleBody(int vehicleBody) {
        if (vehicleBody>= 0){
            this.vehicleBody = vehicleBody;
        } else {
            System.out.println("Упс, Кузовов не может быть меньше 0");
        }
    }

    @Override
    public int hashCode(){
        return Objects.hash(super.hashCode(),vehicleBody);
    }

    @Override
    public boolean equals(Object obj){
        if(!(obj instanceof Truck truck)) {
            return false;
        }
        return super.equals(obj) && vehicleBody == truck.vehicleBody;
    }

    @Override
    public Truck clone() throws CloneNotSupportedException {
        return (Truck) super.clone();
    }

    @Override
    public String toString(){
        return super.toString() + ", " + vehicleBody;
    }
}
