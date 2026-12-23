package soa.jaxrslabs.booktrainwebservicerest;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class BookTrainBD {

    private static final List<Train> trains = new CopyOnWriteArrayList<Train>();
    private static final List<BookTrain> bookTrains = new CopyOnWriteArrayList<BookTrain>();

    static {
        trains.add(new Train("TR123", "Poitiers", "Paris", 1250));
        trains.add(new Train("TR127", "Poitiers", "Paris", 1420));
        trains.add(new Train("TR129", "Poitiers", "Paris", 1710));
    }

    public static List<Train> getTrains() {
        return trains;
    }

    public static List<BookTrain> getBookTrains() {
        return bookTrains;
    }
}
