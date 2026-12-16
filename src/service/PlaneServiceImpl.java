package src.service;

import src.entity.Plane;
import src.exceptions.ServiceException;
import src.initializer.Initializer;

import java.util.List;

public class PlaneServiceImpl implements PlaneService {
    private static PlaneServiceImpl INSTANCE;

    private PlaneServiceImpl(){}

    public static PlaneServiceImpl getInstance(){
        if(INSTANCE == null){
            INSTANCE = new PlaneServiceImpl();
        }
        return INSTANCE;
    }

    public List<Plane> getPlanes() {
            return Initializer.getInstance().initializePlane();
    }

    public void create(Plane plane){
        getPlanes().add(plane);
    }

    public Plane search(int id) {
        return getPlanes().stream()
                .filter(plane -> plane.getId() == id)
                .findAny()
                .map(plane -> {
                    try{
                        return plane.clone();
                    } catch (CloneNotSupportedException e){
                        throw new RuntimeException(e);
                    }
                })
                .orElse(null);
    }

    public Plane update(Plane plane) throws ServiceException{
        try {
            Plane updatedPlane = new Plane();
            updatedPlane.setId(plane.getId());
            updatedPlane.setWheels(plane.getWheels());
            updatedPlane.setPower(plane.getPower());
            updatedPlane.setColor(plane.getColor());
            updatedPlane.setBrand(plane.getBrand());
            updatedPlane.setMotorType(plane.getMotorType());
            updatedPlane.setPassengerSeats(plane.getPassengerSeats());
            return updatedPlane.clone();
        } catch(CloneNotSupportedException e){
            throw new ServiceException(e);
        }
    }

    public void delete(int id){
        getPlanes().remove(search(id));
    }
}
