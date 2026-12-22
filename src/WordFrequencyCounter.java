import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class WordFrequencyCounter {


public static Map<String, Integer> countWords(String text){

    if ((text == null)||(text.isBlank())){
        return Map.of();
    }

     return Arrays.stream(text.split("\\s+"))
            .map(s -> s.replaceAll("[, , . , ! , [ , ] , ?]", ""))
            .filter(s -> !s.isEmpty())
            .map(String::toLowerCase)
            .collect(Collectors.toMap(
                    word -> word,
                    word -> 1,
                    Integer::sum
            ));

}

public static void main(String[] args){

    String text = "Java is great!   Java, is fast and JAVA is cool?";
    System.out.println("Обычный текст: " + countWords(text));

    // Проверка граничных случаев
    System.out.println("Пустая строка: " + countWords("   "));
    System.out.println("Только знаки:  " + countWords("!!! ... ???"));
    System.out.println("Null на входе: " + countWords(null));
}

}