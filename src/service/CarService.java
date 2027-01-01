package src.service;

import src.entity.Car;
import src.exceptions.ServiceException;

import java.util.List;

public interface CarService {
    List<Car> getCars();
    void create(Car car);
    Car search(int id);
    Car update(Car car) throws ServiceException;
    void delete(int id);
}
