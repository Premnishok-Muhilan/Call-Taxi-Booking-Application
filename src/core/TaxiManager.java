package core;

import model.Taxi;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TaxiManager {

    private static volatile TaxiManager instance;
    private static final List<Taxi> allTaxis = new ArrayList<>();

    private TaxiManager() {}

    public static TaxiManager getInstance() {
        if (instance == null) {
            synchronized (TaxiManager.class) {
                if (instance == null) {
                    instance = new TaxiManager();
                }
            }
        }
        return instance;
    }

    public List<Taxi> getAllTaxis() {
        return Collections.unmodifiableList(allTaxis);
    }

    public void addTaxis(int count) {
        for (int i = 0; i < count; i++) {
            allTaxis.add(new Taxi());
        }
    }
}
