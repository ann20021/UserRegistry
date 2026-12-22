import java.lang.reflect.Array;
import java.util.*;
import java.util.stream.Collectors;


public class RateLimitService {

    public static record RequestLog(String userId, long timeStampSec){
    }

    public static Set<String> findBlockedUsers(List<RequestLog> logs, int maxRequests, long windowSec){
        if ((logs == null)||(maxRequests <= 0)||(windowSec < 0)){
            return Set.of();
        }

        Map<String, List<Long>> userTimeStamps = logs.stream()
                .filter(Objects::nonNull)
                .filter(log -> log.userId() != null && !log.userId().isBlank())
                .collect(Collectors.groupingBy(
                        RequestLog::userId,
                        Collectors.mapping(RequestLog::timeStampSec, Collectors.toList())
                ));

        Set<String> blockedUsers = new HashSet<>();

        for (Map.Entry<String, List<Long>> entry : userTimeStamps.entrySet()) {
            String userId = entry.getKey();
            List<Long> times = entry.getValue();
            Collections.sort(times); // 3. Обязательно отсортировать времена по возрастанию!

            for (int i = 0; i + maxRequests < times.size(); i++) {
                if (times.get(i + maxRequests) - times.get(i) <= windowSec) {
                    blockedUsers.add(userId);
                    break;
                }
            }
        }

        return blockedUsers;
    }


    public static void main(String[] args){

        List<RequestLog> logs = Arrays.asList(
                // user1: 4 запроса в окне 10 секунд (100, 102, 105, 109 -> разница 109 - 100 = 9 <= 10) -> В БАН!
                new RequestLog("user1", 105), // специально перемешаны по времени!
                new RequestLog("user1", 100),
                new RequestLog("user1", 109),
                new RequestLog("user1", 102),

                // user2: 4 запроса, но растянуты на 15 секунд (в любое окно 10 сек попадает максимум 3 запроса) -> ЧИСТ!
                // Окна по 3 запроса: [200, 204, 208] (разница 8 <= 10, но запросов 3, не > 3), [204, 208, 215] (разница 11 > 10)
                new RequestLog("user2", 200),
                new RequestLog("user2", 215),
                new RequestLog("user2", 204),
                new RequestLog("user2", 208),

                // user3: ровно 3 запроса за 1 секунду (разница 1 <= 10, но 3 не больше 3) -> ЧИСТ!
                new RequestLog("user3", 50),
                new RequestLog("user3", 50),
                new RequestLog("user3", 51),

                // Мусорные данные (не должны уронить программу)
                null,
                new RequestLog(null, 300),
                new RequestLog("   ", 305)
        );

        Set<String> blocked = findBlockedUsers(logs, 3, 10);
        System.out.println("Заблокированные пользователи: " + blocked);
    }

}