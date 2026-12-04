public abstract class Attraction {

    private String name;

    public Attraction(String name){
        this.name = name;
    }

    public String getName(){
        return this.name;
    }

    public void setName(String name){
        this.name = name;
    }

    public abstract String toString();
}
