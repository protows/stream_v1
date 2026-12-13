package stream.v2.stream_v1;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class Stream9 {
     public static void main(String[] args) {
        System.setOut(new java.io.PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        
        Candy2 candy1 = new Candy2("Рахат", "Рахат", 140, 4, Set.of("Рафаэлло", "Қарақұм"));
        Candy2 candy2 = new Candy2("Шокобар", "Баян Сұлу", 160, 2, Set.of("Шоко", "Баян"));
        Candy2 candy3 = new Candy2("Ақ Тілегім", "Рахат", 220, 5, Set.of("Ақ тілегім", "Ақ тілек"));
        Candy2 candy4 = new Candy2("Тайжану", "Баян Сұлу", 70, 12, Set.of("ТАЙЖАНУ"));
        List<Candy2> candies2 = new ArrayList<>(List.of(candy1, candy2, candy3, candy4));
        System.out.println("Сортировка по имени");
        candies2.sort(Candy2::compareByName);
        candies2.forEach(System.out::println);
     }
     

}



class Candy2 {
    String name;
    String producer;
    int price;
    int amountSold;
    Set<String> alternateNames;

    public Candy2(String name, String producer, int price, int amountSold, Set<String> alternateNames) {
        this.name = name;
        this.producer = producer;
        this.price = price;
        this.amountSold = amountSold;
        this.alternateNames = alternateNames;
    }
     public static int compareByName(Candy2 c1, Candy2 c2) {
        return c1.name.compareTo(c2.name);
    }
    @Override
    public String toString() {
        return "Candy{name=" + name + ", producer=" + producer + ", price=" + price
                + ", amountSold=" + amountSold + ", alternateNames=" + alternateNames + "}";
    }
}
