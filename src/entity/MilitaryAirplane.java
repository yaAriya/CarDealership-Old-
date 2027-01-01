package src.entity;

import java.util.Objects;

public class MilitaryAirplane extends Plane {
    private int guns;
    private int missiles;

    public MilitaryAirplane(){}

    public MilitaryAirplane (int Id, int wheels,int power, String color, String  brand, String motorType, int passengerSeats, int wings, int porthole, int flaps, int guns, int missiles){
        super (Id, wheels, power, color, brand, motorType, passengerSeats, wings, porthole, flaps);
        this.guns = guns;
        this.missiles = missiles;
    }

    public int getGuns() {
        return guns;
    }

    public void setGuns(int guns) {
        if (guns>=0){
            this.guns = guns;
        } else{
            System.out.println("Не может быть отрицательное количество пушек!");
        }
    }

    public int getMissiles() {
        return missiles;
    }

    public void setMissiles(int missiles) {
        if (missiles>=0){
            this.missiles = missiles;
        } else{
            System.out.println("Не может быть отрицательное количество ракет!");
        }
    }

    @Override
    public int hashCode(){
        return Objects.hash(super.hashCode(),missiles,guns);
    }

    @Override
    public boolean equals(Object obj){
        if(!(obj instanceof MilitaryAirplane militaryAirplane)) return false;
        return super.equals(obj) && missiles == militaryAirplane .missiles && guns == militaryAirplane.guns;

    }

    @Override
    public MilitaryAirplane clone() throws CloneNotSupportedException{
        return (MilitaryAirplane) super.clone();
    }

    @Override
    public String toString(){
        return super.toString() + ", " + guns + ", " + missiles;
    }
}
