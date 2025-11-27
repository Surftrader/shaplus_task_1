package ua.com.poseal.maven.project;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class XMLView implements View {
    private final static Logger LOGGER = LoggerFactory.getLogger(XMLView.class);
    private final ObjectMapper mapper;

    public XMLView() {
        mapper = new XmlMapper();
    }

    @Override
    public void print(Message message) {
        LOGGER.debug("Entered print() method with argument message = {}", message);
        try {
            String valueAsString = mapper.writeValueAsString(message);
            LOGGER.info("Get valueAsString: {}", valueAsString);
        } catch (JsonProcessingException e) {
            LOGGER.error("Error writing json", e);
        }
        LOGGER.debug("Exited print() method, class: {}", XMLView.class.getName());
    }
}
