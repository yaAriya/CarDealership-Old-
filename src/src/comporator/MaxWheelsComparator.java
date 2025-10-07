package src.comporator;

import src.entity.Transport;

import java.util.Comparator;

public class MaxWheelsComparator implements Comparator<Transport> {
    @Override
    public int compare(Transport transport1, Transport transport2) {
        return transport1.getWheels() - transport2.getWheels();
    }
}
