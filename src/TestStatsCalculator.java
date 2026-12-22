import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class TestStatsCalculator{

public static record TestResult(String name, boolean passed, int durationsMs){

}

public List TestResult = new ArrayList<>();

public static List<String> getFailedTestNames(List<TestResult> results){
    if (results == null){
        return List.of();
    }

    return results.stream()
            .filter(Objects::nonNull)
            .filter(r -> r.passed == false)
            .map(r -> r.name())
            .sorted()
            .toList();

}

public static double getAverageDuration(List<TestResult> results){
    if ((results == null)||(results.isEmpty())){
        return 0.0;
    }

    return results.stream()
            .filter(Objects::nonNull)

            /*.collect(Collectors.groupingBy (
                    r -> r.passed == false,
                    Collectors.averagingInt(results::durationsMs)
            ));
            */
            .mapToInt(r -> r.durationsMs)
            .average()
            .orElse(0.0);

}

public static void main (String[] args){

    List<TestResult> results = Arrays.asList(
            new TestResult("PaymentTest", false, 450),
            new TestResult("AuthTest", true, 120),
            null,
            new TestResult("CartTest", false, 300),
            new TestResult("SearchTest", true, 130),
            new TestResult("ApiOrderTest", false, 500)
    );

    getFailedTestNames(results);
    getAverageDuration(results);

    System.out.println(getFailedTestNames(results));
    System.out.println(getAverageDuration(results));

}

}
