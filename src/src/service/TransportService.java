package src.service;

import src.entity.Transport;
import src.exceptions.ServiceException;

import java.util.List;

public interface TransportService {
    List<Transport> getTransports();
    void create(Transport transport);
    Transport search (int id);
    Transport update(Transport transport) throws ServiceException;
    void delete(int id);

}
