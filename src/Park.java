import java.util.ArrayList;
import java.util.List;

public class Park {

    private String name;
    private List<Attraction> attractions;

    public Park(String name){
        this.name = name;
        this.attractions = new ArrayList<>();
    }

    public List<Attraction> getAttractions(){
        return attractions;
    }

    public void addAttraction(Attraction attraction){
        attractions.add(attraction);
    }

    public void removeAttraction(Attraction attraction){
        attractions.remove(attraction);
    }

    public List<RollerCoaster> getAllRollerCoasters(){
        // 1. Schritt: leere Liste, in der wir unsere RollerCoasters gleich ergänzen
        List<RollerCoaster> rollerCoasterList = new ArrayList<>();

        // 2. Über alle Attraktionen iterieren
        for (Attraction attr : this.attractions){
            // 3. Prüfe, ob vom Typ RollerCoaster
            if (attr instanceof RollerCoaster r){
                // 4. Wenn ja, füge der Liste hinzu
                rollerCoasterList.add(r);
            }
        }
        // 5. Gib Liste aus
        return rollerCoasterList;
    }

    public List<Restaurant> getAllRestaurants(){
        List<Restaurant> restaurantList = new ArrayList<>();
        for (Attraction attr : attractions){
            if (attr instanceof Restaurant r){
                restaurantList.add(r);
            }
        }
        return restaurantList;
    }

    public List<Startable> getAllStartables(){
        List<Startable> startableList = new ArrayList<>();
        for (Attraction attr : attractions){
            if (attr instanceof Startable s){
                startableList.add(s);
            }
        }
        return startableList;
    }

}
