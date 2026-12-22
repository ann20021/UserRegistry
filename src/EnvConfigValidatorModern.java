import java.util.HashMap;
import java.util.Map;

public class EnvConfigValidatorModern {

    public static class InvalidConfigException extends RuntimeException{
        public InvalidConfigException(String message) {
            super(message);
        }
    }

    public record ValidationResult(
            Map<String, Integer> validPorts,
            Map<String, String> invalidEntries
    ) {}

    //public static Map<String, String> rawConfig;

    public static ValidationResult parsePorts(Map<String, String> rawConfig) {



        if (rawConfig == null || rawConfig.isEmpty()) {
            throw new InvalidConfigException("Переданная таблица null");
        }

        Map<String, Integer> validPorts = new HashMap<>();
        Map<String, String> invalidEntries = new HashMap<>();

        for (Map.Entry<String, String> entry : rawConfig.entrySet()) {


            String key = entry.getKey();
            String value = entry.getValue();

            //где entry текущая пара из мапы
            if (entry.getKey() == null) {
                continue;//exception прервет код
            }

            if (!entry.getKey().toString().toLowerCase().endsWith(".port")){
                continue;
            }

            if (value == null) {
                invalidEntries.put(key.toLowerCase(), " Передан порт со значением: " + value);
                continue;
            }

            int valueInt;
            try{
                valueInt = Integer.parseInt(value.trim());
            } catch (NumberFormatException e){
                invalidEntries.put(key.toLowerCase(), " Недопустимый номер порта, ведите числовое значение для порта: " + value);
                continue;
            }

            if ((valueInt<1) || (valueInt> 65535)){
                invalidEntries.put(key.toLowerCase()," Недопустимый номер порта: " + value);
                continue;
            }

            validPorts.put(key.toLowerCase(), valueInt);

        }

        return new ValidationResult(validPorts, invalidEntries);
    }


    public static void main(String[] args) throws InvalidConfigException {
        Map<String, String> rawConfig = new HashMap<>();

        rawConfig.put("und.port","2");   //+
        rawConfig.put("fkflPort","101");
        rawConfig.put("dkfl.POrt","88");   //+
        rawConfig.put("gmtfn.Port","65535");   //+
        rawConfig.put("fgkgks","750");
        rawConfig.put("gjgkwn","1020");
        rawConfig.put("tjtjo.PORT","95000"); //exc сработал
        rawConfig.put("tutu.port", null); //exc сработал
        rawConfig.put(null,"71");
        rawConfig.put("abafl.POrt","asd12");    //exc сработал


        try {
            ValidationResult result = parsePorts(rawConfig);
            System.out.println("Валидные порты: " + result.validPorts());
            System.out.println("Ошибки валидации: " + result.invalidEntries());
        } catch (InvalidConfigException e) {
            System.out.println("В карте есть ошибка! " + e.getMessage());
        }


    }

}
