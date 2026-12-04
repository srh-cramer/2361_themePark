public class RollerCoaster extends Attraction implements Startable {

    private int maxSpeed;
    private boolean running;

    public RollerCoaster(String name, int maxSpeed) {
        super(name);
        this.maxSpeed = maxSpeed;
        this.running = false;
    }

    public int getMaxSpeed() {
        return maxSpeed;
    }

    public void setMaxSpeed(int maxSpeed) {
        this.maxSpeed = maxSpeed;
    }

    public boolean isRunning() {
        return running;
    }

    public void setRunning(boolean running) {
        this.running = running;
    }

    @Override
    public String toString() {
        return "RollerCoaster{" +
                "name=" + this.getName() +
                "maxSpeed=" + this.maxSpeed +
                ", running=" + this.running +
                '}';
    }

    @Override
    public void start(){
        running = true;
    }

    @Override
    public void stop(){
        running = false;
    }
}
