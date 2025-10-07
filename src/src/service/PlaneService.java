package src.service;

import src.entity.Plane;
import src.exceptions.ServiceException;

import java.util.List;

public interface PlaneService {
    List<Plane> getPlanes();
    void create(Plane plane);
    Plane search(int id);
    Plane update(Plane plane) throws ServiceException;
    void delete(int id);
}
