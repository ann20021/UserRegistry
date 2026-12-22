import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class EnvConfigValidator{

    public static class InvalidConfigException extends RuntimeException{
        public InvalidConfigException(String message) {
            super(message);
        }
    }

    //public static Map<String, String> rawConfig;

    public static Map<String, Integer> parsePorts(Map<String, String> rawConfig) {



        if (rawConfig == null || rawConfig.isEmpty()) {
            throw new InvalidConfigException("Переданная таблица null");
        }

        Map<String, Integer> result = new HashMap<>();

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
                throw new InvalidConfigException("Номер порта не может быть null для ключа: " + value);
            }

            int valueInt;
            try{
                valueInt = Integer.parseInt(value.trim());
            } catch (NumberFormatException e){
                throw new InvalidConfigException("Недопустимый номер порта, ведите числовое значение для порта: " + value);
            }

            if ((valueInt<1) || (valueInt> 65535)){
                throw new InvalidConfigException("Недопустимый номер порта: " + valueInt);
            }

            result.put(key.toLowerCase(), valueInt);

        }

        return result;
    }


    public static void main(String[] args) throws InvalidConfigException{
        Map<String, String> rawConfig = new HashMap<>();

        rawConfig.put("und.port","2");   //+
        rawConfig.put("fkflPort","101");
        rawConfig.put("dkfl.POrt","88");   //+
        rawConfig.put("gmtfn.Port","65535");   //+
        rawConfig.put("fgkgks","750");
        rawConfig.put("gjgkwn","1020");
        //rawConfig.put("tjtjo.PORT","95000");//exc сработал
        //rawConfig.put("tutu.port", null);//exc сработал
        rawConfig.put(null,"71");
        //rawConfig.put("abafl.POrt","asd12");//exc сработал


        try {
            parsePorts(rawConfig);
            System.out.println("Карта верная для: " + parsePorts(rawConfig));
        } catch (InvalidConfigException e) {
            System.out.println("В карте есть ошибка! " + e.getMessage());
        }


    }

}
