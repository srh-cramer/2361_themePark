import java.util.List;

public class ParkManager {

    public void startAllStartables(Park park){
        // 1. Hole Liste aller Startables aus Park
        List<Startable> startableList = park.getAllStartables();

        // 2. Starte jedes Objekt in der Liste
        for (Startable startable : startableList){
            startable.start();
        }
    }
}
