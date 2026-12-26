package utilita;

import tools.jackson.databind.ObjectMapper;

import java.io.File;

public class HelpMapper {

    private  final static ObjectMapper mapper = new ObjectMapper();

    public static <T> T fromJsonToObject(File patch, Class<T> nameClass){
        return mapper.readValue(patch, nameClass);
    }

    public static String fromObjecttoJson(Object o){
        return mapper.writeValueAsString(o);
    }


}
