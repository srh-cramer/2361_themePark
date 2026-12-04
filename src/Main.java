public class Main {
    public static void main(String[] args) {
        Restaurant eisenhof = new Restaurant("Eisenhof", 80);
        RollerCoaster silverStar = new RollerCoaster("Silver Star", 120);
        System.out.println(eisenhof);

        Park myPark = new Park("Europapark");
        myPark.addAttraction(eisenhof);
        myPark.addAttraction(silverStar);
        System.out.println(myPark.getAttractions());
        silverStar.start();
        System.out.println(silverStar);

    }
}
