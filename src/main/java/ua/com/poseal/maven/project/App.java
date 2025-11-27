package ua.com.poseal.maven.project;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.Properties;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class App {
    private static final Logger LOGGER = LoggerFactory.getLogger(App.class);
    private final static String PROPERTY_FILE = "application.properties";
    private final static String PROPERTY_FOLDER = "config";
    private final static String OUTPUT_FORMAT_KEY = "format";
    private final static String FORMAT_XML = "xml";
    private final static String USER_NAME = "username";
    private final static String START_TEXT_MESSAGE = "Привіт, ";
    private final static String END_TEXT_MESSAGE = "!";

    public static void main(String[] args) {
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
        LOGGER.debug("Entered createMessage() method");

        String username = properties.getProperty(USER_NAME);
        LOGGER.info("Get username: \"{}\" from {}", username, PROPERTY_FILE);

        LOGGER.debug("Exited createMessage() method");
        return new Message(START_TEXT_MESSAGE + username + END_TEXT_MESSAGE);

    }

    /**
     * This method downloads properties from file
     *
     * @return (Properties) downloaded properties
     */
    private static Properties downloadProperties() {
        LOGGER.debug("Entered downloadProperties() method");

        Properties properties = new Properties();
        LOGGER.debug("Instance of {} was created", Properties.class.getName());
        File file = new File(PROPERTY_FOLDER + "/" + PROPERTY_FILE);
        if (file.exists()) {
            downloadExternalProperties(properties, file);
        } else {
            downloadInternalProperties(properties);
        }

        LOGGER.debug("Exited downloadProperties() method");
        return properties;
    }

    /**
     * This method downloads properties from a resource (internal) file (PROPERTY_FILE)
     *
     * @param properties (Properties) downloaded properties
     */
    private static void downloadInternalProperties(Properties properties) {
        try (InputStream is = App.class.getClassLoader().getResourceAsStream(PROPERTY_FILE)) {
            LOGGER.debug("Instance of {} was created", InputStream.class.getName());

            Reader reader = new InputStreamReader(Objects.requireNonNull(is), StandardCharsets.UTF_8);
            LOGGER.debug("Instance of {} was created", Reader.class.getName());

            properties.load(reader);
            LOGGER.debug("Properties were loaded from {}", PROPERTY_FILE);
        } catch (IOException e) {
            LOGGER.error("Error getting data from file");
        }
    }

    /**
     * This method downloads properties from an external file (PROPERTY_FOLDER + PROPERTY_FILE)
     *
     * @param properties (Properties) downloaded properties
     * @param file       (File) external file
     */
    private static void downloadExternalProperties(Properties properties, File file) {
        try (InputStream is = new FileInputStream(file)) {
            LOGGER.debug("Instance of {} was created", InputStream.class.getName());

            Reader reader = new InputStreamReader(is, StandardCharsets.UTF_8);
            LOGGER.debug("Instance of {} was created", Reader.class.getName());

            properties.load(reader);
            LOGGER.debug("Properties were loaded from {}", PROPERTY_FOLDER + "/" + PROPERTY_FILE);
        } catch (IOException e) {
            LOGGER.error("Error getting data from file");
        }
    }

    /**
     * This method creates instance of View.class. It depends on system property (format).
     * If format=xml XMLView.class will be initialized otherwise JsonView.class.
     *
     * @return (View) instance of View
     */
    private static View createView() {
        LOGGER.debug("Entered initView() method");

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

        LOGGER.debug("Exited initView() method");
        return view;
    }
}
