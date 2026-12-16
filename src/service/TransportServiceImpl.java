package src.service;

import src.entity.Transport;
import src.exceptions.ServiceException;
import src.initializer.Initializer;

import java.util.List;

public class TransportServiceImpl implements TransportService {
    private static TransportServiceImpl INSTANCE;

    private TransportServiceImpl(){}

    public static TransportServiceImpl getInstance(){
        if(INSTANCE == null){
            INSTANCE = new TransportServiceImpl();
        }
        return INSTANCE;
    }

    @Override
    public List<Transport> getTransports(){
        return Initializer.getInstance().initializeTransport();
    }

    @Override
    public void create(Transport transport){
        getTransports().add(transport);
    }

    @Override
    public Transport search (int id) {
        return getTransports().stream()
                .filter(transport -> transport.getId() == id)
                .findAny()
                .map(transport -> {
                    try {
                        return transport.clone();
                    } catch (CloneNotSupportedException e) {
                        throw new RuntimeException(e);
                    }
                }).orElse(null);
    }

    @Override
    public Transport update(Transport transport) throws ServiceException{
        try {
            Transport updatedTransport = new Transport();
            updatedTransport.setId(transport.getId());
            updatedTransport.setWheels(transport.getWheels());
            updatedTransport.setPower(transport.getPower());
            updatedTransport.setColor(transport.getColor());
            updatedTransport.setBrand(transport.getBrand());
            updatedTransport.setMotorType(transport.getMotorType());
            updatedTransport.setPassengerSeats(transport.getPassengerSeats());
            return updatedTransport.clone();
        } catch(CloneNotSupportedException e){
            throw new ServiceException(e);
        }
    }

    @Override
    public void delete(int id){
        getTransports().remove(search(id));
    }
}
