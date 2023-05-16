package ua.com.poseal.maven.project;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class JsonView implements View {
    private final static Logger LOGGER = LoggerFactory.getLogger(JsonView.class);
    private final ObjectMapper mapper;

    public JsonView() {
        this.mapper = new ObjectMapper();
    }

    @Override
    public void print(Message message) {
        LOGGER.trace("Entered print() method with argument message = {}", message);
        try {
            String valueAsString = mapper.writeValueAsString(message);
            LOGGER.info("Get valueAsString: {}", valueAsString);

            System.out.println(valueAsString);
        } catch (JsonProcessingException e) {
            LOGGER.error("Error writing json");
        }
        LOGGER.trace("Exited print() method, class: {}", JsonView.class.getName());
    }
}
