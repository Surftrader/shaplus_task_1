package ua.com.poseal.maven.project;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.Properties;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class App {
    private static final Logger LOGGER = LoggerFactory.getLogger(App.class);
    private final static String PROPERTY_FILE = "application.properties";
    private final static String OUTPUT_FORMAT_KEY = "format";
    private final static String FORMAT_XML = "xml";
    private final static String USER_NAME = "username";
    private final static String START_TEXT_MESSAGE = "Привіт, ";
    private final static String END_TEXT_MESSAGE = "!";

    public static void main(String[] args) throws IOException {
        Properties properties = downloadProperties();
        Message message = createMessage(properties);
        View view = createView();
        view.print(message);
    }

    /**
     * This method gets username from properties by the key and creates a message
     *
     * @param properties (Properties) Input properties
     * @return (Message) created message
     */
    private static Message createMessage(Properties properties) {
        LOGGER.trace("Entered createMessage() method");

        String username = properties.getProperty(USER_NAME);
        LOGGER.info("Get username: \"{}\" from {}", username, PROPERTY_FILE);

        LOGGER.trace("Exited createMessage() method");
        return new Message(START_TEXT_MESSAGE + username + END_TEXT_MESSAGE);

    }

    /**
     * This method downloads properties from file (PROPERTY_FILE)
     *
     * @return (Properties) downloaded properties
     */
    private static Properties downloadProperties() {
        LOGGER.trace("Entered downloadProperties() method");

        Properties properties = new Properties();
        LOGGER.trace("Instance of {} was created", Properties.class.getName());

        try (InputStream is = App.class.getClassLoader().getResourceAsStream(PROPERTY_FILE)) {
            LOGGER.trace("Instance of {} was created", InputStream.class.getName());

            Reader reader = new InputStreamReader((Objects.requireNonNull(is)), StandardCharsets.UTF_8);
            LOGGER.trace("Instance of {} was created", Reader.class.getName());

            properties.load(reader);
            LOGGER.debug("Properties were loaded");
        } catch (IOException e) {
            LOGGER.error("Error getting data from file");
        }

        LOGGER.trace("Exited downloadProperties() method");
        return properties;
    }

    /**
     * This method creates instance of View.class. It depends on system property (format).
     * If format=xml XMLView.class will be initialized otherwise JsonView.class.
     *
     * @return (View) instance of View
     */
    private static View createView() {
        LOGGER.trace("Entered initView() method");

        String format = System.getProperty(OUTPUT_FORMAT_KEY);
        LOGGER.info("Get format: \"{}\" from system properties", format);

        View view;
        if (format != null && format.equalsIgnoreCase(FORMAT_XML)) {
            view = new XMLView();
            LOGGER.debug("View was initialized as {}", XMLView.class.getName());
        } else {
            view = new JsonView();
            LOGGER.debug("View was initialized as {}", JsonView.class.getName());
        }

        LOGGER.trace("Exited initView() method");
        return view;
    }
}
