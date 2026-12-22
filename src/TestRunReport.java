import java.util.*;
import java.util.stream.Collectors;

public class TestRunReport {

    public static record TestExecution(String suiteName, String testName, boolean passed, long durationMs){
    }

    public static Map<String, Double> getSuccessRateBySuite(List<TestExecution> executions){

        if (executions == null){
            return Map.of();
        }

            return executions.stream()
                    .filter(Objects::nonNull)
                    .filter(name -> name.suiteName() != null && !name.suiteName().isBlank())
                    .collect(Collectors.groupingBy(
                            TestExecution::suiteName,
                            Collectors.averagingDouble(e -> e.passed() ? 100.0 : 0.0)
                    ));



    }

    public static void main(String[] args){

        List<TestExecution> executions = Arrays.asList(
                new TestExecution ("RUNABLE", "parse", true, 100),
                new TestExecution ("STOPABLE", "fale", true, 15),
                new TestExecution ("RUNABLE", "faler", true, 85),
                new TestExecution ("STOPABLE", "parser", true, 10),
                new TestExecution ("RUNABLE", "liver", true, 150),
                new TestExecution ("STOPABLE", "live", false, 10),
                null,
                new TestExecution (null, "parse", true, 100)
        );

        Map<String, Double> results = getSuccessRateBySuite(executions);
        System.out.println(results);
    }

}
