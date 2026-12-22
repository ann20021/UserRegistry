import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class TaskMonitor {

    public static record StatusEvent(String taskId, String status, LocalDateTime timestamp){
    }

    public static List<String> findStaleTasks(List<StatusEvent> events, LocalDateTime now, Duration maxAge){

        if ((events == null)||(events.isEmpty())){
            return List.of();
        }

        Map<String, StatusEvent> list = events.stream()
                .filter(Objects::nonNull)
                .filter(n -> n.taskId() !=null && !n.taskId().isBlank())
                .collect(Collectors.toMap(
                                StatusEvent::taskId,
                                event -> event,
                                (existing, replacement) -> replacement.timestamp().isAfter(existing.timestamp()) ? replacement : existing)

                );

        return list.values().stream()
                .filter(e -> "IN_PROGRESS".equals(e.status()))
                .filter(e -> Duration.between(e.timestamp(), now).compareTo(maxAge) > 0)
                .map(StatusEvent::taskId)
                .sorted()
                .toList();



    }

    public static void main(String[] args){

        LocalDateTime now = LocalDateTime.of(2026, 12, 3, 12, 0);
        Duration maxAge = Duration.ofMinutes(30);

        List <StatusEvent> events = Arrays.asList(
                new StatusEvent("array", "CREATED", now.minusMinutes(60)),
                new StatusEvent("array", "IN_PROGRESS", now.minusMinutes(45)),
                new StatusEvent("array", "DONE", now.minusMinutes(10)),        // Завершена -> не попадёт

                new StatusEvent("massiv", "CREATED", now.minusMinutes(90)),
                new StatusEvent("massiv", "IN_PROGRESS", now.minusMinutes(50)), // Прошло 50 мин (> 30) -> ПОПАДЁТ!

                new StatusEvent("book", "IN_PROGRESS", now.minusMinutes(15)),   // Прошло 15 мин (< 30) -> не попадёт
                null,
                new StatusEvent(null, "IN_PROGRESS", now.minusMinutes(50)),
                new StatusEvent("lion", null, now.minusMinutes(50))
        );

        System.out.println(findStaleTasks(events,now,maxAge));

    }

}
