public class Restaurant extends Attraction{

    private int noOfTables;

    public Restaurant(String name, int noOfTables) {
        super(name);
        this.noOfTables = noOfTables;
    }

    public int getNoOfTables() {
        return noOfTables;
    }

    public void setNoOfTables(int noOfTables) {
        this.noOfTables = noOfTables;
    }

    @Override
    public String toString(){
        return "Restaurant " +
                this.getName() + " with " +
                this.noOfTables + " tables.";
    }
}
