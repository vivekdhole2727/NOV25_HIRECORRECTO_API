package utility;

import com.fasterxml.jackson.databind.ObjectMapper;

public class ObjectToJson {

    public static String convertObjectToJson(Object obj) throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(obj);
    }
}
