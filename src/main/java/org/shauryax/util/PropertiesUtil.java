package org.shauryax.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class PropertiesUtil {

    public static Properties getProperties() {
        Properties properties = new Properties();
        InputStream input = PropertiesUtil.class.getClassLoader().getResourceAsStream("application.properties");

        try {
            properties.load(input);
        } catch (IOException e) {
            System.out.println("Error message IOEception: " + e.getMessage());
            throw new RuntimeException(e);
        }
        return properties;


    }

}
