package restFullTestScript;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import entity.token.GenerateTokenPayload;

public class PojoExamples  {

    public static void main(String[] args) throws JsonProcessingException {
        GenerateTokenPayload payload = GenerateTokenPayload.builder().username("admin").build();
        ObjectMapper objectMapper = new ObjectMapper();
        System.out.println(objectMapper.writeValueAsString(payload));
    }
}
