package src.entity;

import java.util.Objects;

public class Plane extends Transport {
    private int wings;
    private int porthole;
    private int flaps;

    public Plane(){}

    public Plane (int id, int wheels, int power, String color, String  brand, String motorType, int passengerSeats, int wings, int porthole, int flaps){
        super(id, wheels, power, color, brand, motorType, passengerSeats);
        this.wings = wings;
        this.porthole = porthole;
        this.flaps = flaps;
    }

    public int getWings() {
        return wings;
    }

    public void setWings(int wings) {
        if (wings>=0){
            this.wings = wings;
        } else {
            System.out.println("Произошла ошибка, крыльев не может быть отрицательное количество");
        }
    }

    public int getPorthole() {
        return porthole;
    }

    public void setPorthole(int porthole) {
        if (porthole>=0){
            this.porthole = porthole;
        } else {
            System.out.println("Произошла ошибка, иллюминаторов не может быть отрицательное количество");
        }
    }

    public int getFlaps() {
        return flaps;
    }

    public void setFlaps(int flaps) {
        if (flaps>=0){
            this.flaps = flaps;
        } else {
            System.out.println("Произошла ошибка, закрылок не может быть отрицательное количество");
        }
    }

    @Override
   public int hashCode(){
        return Objects.hash(super.hashCode(),wings,porthole,flaps);
    }

    @Override
    public boolean equals(Object obj){
        if(!(obj instanceof Plane plane)){
            return false;
        }
        return super.equals(obj) && wings == plane.wings && porthole == plane.porthole && flaps == plane.flaps;
    }

    @Override
    public Plane clone() throws CloneNotSupportedException{
        return (Plane) super.clone();
    }

    @Override
    public String toString(){
        return super.toString() + ", " + wings + "," + porthole + "," + flaps + ".";
    }
}
