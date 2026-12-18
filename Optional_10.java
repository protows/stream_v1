package stream.v2.stream_v1;
import java.util.Optional;

public class Optional_10 {
    static Optional<String> requestUserName() {
        //Здесь должен быть запрос к пользователю, но пока его не реализовали
        //Поместите в переменную username имя пользователя или оставьте ее пустой, если имя скрыто
        String username = "";

        if (username.isBlank()) {
            //вставьте код здесь
            return Optional.empty();
        } else {
            //вставьте код здесь
            return Optional.of(username);
        }
    }

    public static void main(String[] args) {
        Optional<String> maybeName = requestUserName();
        if (maybeName.isPresent()) {
            //вставьте код здесь
            String name = maybeName.get();
            System.out.println("Привет, " + name + "!");
        } else {
            System.out.println("Ваше право не называть имя!");
        }
    }
}

//https://github.com/practicetasks/java_tasks/blob/main/functional_style/task_6/README.md
//Попрактикуемся с методами в коде. Метод requestUserName запрашивает у пользователя его имя 
//(пока мы оставили за кадром эту часть логики и предполагаем, что полученное имя попало в переменную username).
//Затем имя пользователя отображается на экране. Но мы допускаем, что пользователь хочет сохранить своё имя в тайне,
//— и поэтому метод requestUserName возвращает 
//тип Optional. Ваша задача — реализовать недостающий код по работе с Optional-значениями.
//В методе requestUserName используйте методы Optional.of и Optional.empty, чтобы «обернуть» прочитанное имя пользователя в Optional.
//Извлечь имя из Optional помогут методы isPresent() и get().
