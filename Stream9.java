package stream.v2.stream_v1;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class Stream9 {
     public static void main(String[] args) {
        System.setOut(new java.io.PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        
        Candy candy1 = new Candy("Рахат", "Рахат", 140, 4, Set.of("Рафаэлло", "Қарақұм"));
        Candy candy2 = new Candy("Шокобар", "Баян Сұлу", 160, 2, Set.of("Шоко", "Баян"));
        Candy candy3 = new Candy("Ақ Тілегім", "Рахат", 220, 5, Set.of("Ақ тілегім", "Ақ тілек"));
        Candy candy4 = new Candy("Тайжану", "Баян Сұлу", 70, 12, Set.of("ТАЙЖАНУ"));
        List<Candy> candies = new ArrayList<>(List.of(candy1, candy2, candy3, candy4));
        System.out.println("Сортировка по имени");
        candies.sort(Candy::compareByName);
        candies.forEach(System.out::println);
     }
     

}



class Candy {
    String name;
    String producer;
    int price;
    int amountSold;
    Set<String> alternateNames;

    public Candy(String name, String producer, int price, int amountSold, Set<String> alternateNames) {
        this.name = name;
        this.producer = producer;
        this.price = price;
        this.amountSold = amountSold;
        this.alternateNames = alternateNames;
    }
     public static int compareByName(Candy c1, Candy c2) {
        return c1.name.compareTo(c2.name);
    }
    @Override
    public String toString() {
        return "Candy{name=" + name + ", producer=" + producer + ", price=" + price
                + ", amountSold=" + amountSold + ", alternateNames=" + alternateNames + "}";
    }
}
