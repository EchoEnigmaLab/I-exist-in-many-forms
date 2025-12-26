class Wonder {
    String name;
    String country;
    Wonder(String name, String country) {
        this.name = name;
        this.country = country;
    }
    void display() {
        System.out.println(name + " is located in " + country);
    }
}

public class SevenWonders {
    public static void main(String[] args) {

        Wonder w1 = new Wonder("Taj Mahal", "India");
        Wonder w2 = new Wonder("Great Wall of China", "China");
        Wonder w3 = new Wonder("Petra", "Jordan");
        Wonder w4 = new Wonder("Christ the Redeemer", "Brazil");
        Wonder w5 = new Wonder("Machu Picchu", "Peru");
        Wonder w6 = new Wonder("Chichen Itza", "Mexico");
        Wonder w7 = new Wonder("Colosseum", "Italy");

        System.out.println("Seven Wonders of the World:\n");

        w1.display();
        w2.display();
        w3.display();
        w4.display();
        w5.display();
        w6.display();
        w7.display();
    }
}
