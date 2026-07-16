package utils;

import org.openqa.selenium.bidi.module.Input;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static final Properties PROPERTIES = loadProperties();

    public static Properties loadProperties() {
        Properties properties = new Properties();

        try
            (InputStream inputStream =
                    ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")){
                if (inputStream ==null){
                    throw new RuntimeException("File not found");
                }
                properties.load(inputStream);
            } catch(IOException e){
                throw new RuntimeException(e);
            }
            return properties;
    }
    public  static String get(String key){
        String value = PROPERTIES.getProperty(key);

        if (value == null){
            throw  new RuntimeException("key not found" + key);
        }
        return value.trim();
    }

    public static int getInt(String key){
        return Integer.parseInt(get(key));
    }

}