package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Utils {

    public static Properties initProperties() {
        Properties prop = new Properties();
        try (FileInputStream ip = new FileInputStream("src/test/resources/config.properties")) {
            prop.load(ip);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return prop;
    }
}