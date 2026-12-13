//Перепишите код с использованием стримов, избегая использования изменяемых
//переменных.
//package stream.v2.stream_v1;
//import java.util.ArrayList;
//import java.util.List;
//public class Stream8 {
//public static void main(String[] args) {
//    List<Integer> inputNumbers = List.of(2, 5, 4, 2, 3, 8);
//    List<Integer> evenNumbers = new ArrayList<>();
//    for (Integer number: inputNumbers) {
//        if (number % 2 == 0) {
//            evenNumbers.add(number);
//        }
//    }
//}
//}
package stream.v2.stream_v1;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Stream8 {
public static void main(String[] args) {
    List<Integer> inputNumbers = List.of(2, 5, 4, 2, 3, 8);
    List<Integer> evenNumbers2 = inputNumbers.stream()
            .filter(line->line%2==0)
            .peek(System.out::println)
            .collect(Collectors.toList());

}
}
