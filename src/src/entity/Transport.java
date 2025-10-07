package src.entity;

import java.util.Objects;

public class Transport implements Cloneable, Comparable<Transport>{
    private int id;
    private int wheels;
    private int power;
    private String color;
    private String  brand;
    private String motorType;
    private int passengerSeats;

    public Transport() {
    }

    public Transport (int id, int wheels,int power, String color, String  brand, String motorType, int passengerSeats){
        this.id = id;
        this.wheels = wheels;
        this.power = power;
        this.color = color;
        this.brand = brand;
        this.motorType = motorType;
        this.passengerSeats = passengerSeats;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getWheels(){
        return wheels;
    }

    public void setWheels(int wheels) {
        if (wheels >= 0) {
            this.wheels = wheels;
        } else{
            System.out.println("Упс, произошла ошибка! Не может быть меньше 0 колес");
        }
    }

    public int getPower(){
        return power;
    }

    public void setPower(int power) {
        if (power>0) {
            this.power = power;
        } else {
            System.out.println("Мощность автомобиля не может быть отрицательной");
        }
    }

    public String getColor(){
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getMotorType() {
        return motorType;
    }

    public void setMotorType(String motorType) {
        this.motorType = motorType;
    }

    public int getPassengerSeats() {
        return passengerSeats;
    }

    public void setPassengerSeats (int passengerSeats) {
        if(passengerSeats>= 0){
            this.passengerSeats = passengerSeats;
        } else{
            System.out.println("Увы, не может быть отрицательное количество поссажирских мест");
        }
    }

    @Override
    public int hashCode(){
        return Objects.hash(id,wheels,power, color, brand, motorType, passengerSeats);
    }

    public boolean equals(Object obj){
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof Transport transport)) {
            return false;
        }
        return id == transport.id &&  wheels == transport.wheels && power == transport.power && Objects.equals(color, transport.color) && Objects.equals(brand, transport.brand) && Objects.equals(motorType,transport.motorType) && passengerSeats == transport.passengerSeats;
    }

    @Override
    public Transport clone() throws CloneNotSupportedException{
        return (Transport) super.clone();
    }



    @Override
    public String toString(){
        return id + "," + wheels + "," + power + "," + color + "," + brand + "," + motorType + "," + passengerSeats;
    }

    @Override
    public int compareTo(Transport obj) {
        return this.getPower() - obj.getPower();
    }
}
