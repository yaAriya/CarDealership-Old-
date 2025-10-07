package src.service;

import src.entity.Car;
import src.exceptions.ServiceException;
import src.initializer.Initializer;

import java.util.List;

public class CarServiceImpl implements CarService {
    private static CarServiceImpl INSTANCE;

    private CarServiceImpl(){}

    public static CarServiceImpl getInstance(){
        if(INSTANCE == null){
            INSTANCE = new CarServiceImpl();
        }
        return INSTANCE;
    }

    @Override
    public List<Car> getCars(){
        return Initializer.getInstance().initializeCar();
    }

    @Override
    public void create(Car car){
        getCars().add(car);
    }

    @Override
    public Car search(int id) {
        return getCars().stream()
                .filter(car -> car.getId() == id)
                .findAny()
                .map(car -> {
                    try{
                        return car.clone();
                    } catch (CloneNotSupportedException e){
                        throw new RuntimeException(e);
                    }
                })
                .orElse(null);
    }

    @Override
    public Car update(Car car) throws ServiceException{
        try {
            Car updatedCar = new Car();
            updatedCar.setId(car.getId());
            updatedCar.setWheels(car.getWheels());
            updatedCar.setPower(car.getPower());
            updatedCar.setColor(car.getColor());
            updatedCar.setBrand(car.getBrand());
            updatedCar.setMotorType(car.getMotorType());
            updatedCar.setPassengerSeats(car.getPassengerSeats());
            return updatedCar.clone();
        } catch(CloneNotSupportedException e){
            throw new ServiceException(e);
        }
    }

    @Override
    public void delete(int id){
        getCars().remove(search(id));
    }
}
