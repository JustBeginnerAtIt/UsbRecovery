package com.recovery;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;

public class HashDatabase {

    private static final Path DB =
            Paths.get("hashes.properties");

    private static final Properties props =
            new Properties();

    static {

        try {

            if (Files.exists(DB)) {

                try (InputStream in =
                             Files.newInputStream(DB)) {

                    props.load(in);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static synchronized String get(
            String key) {

        return props.getProperty(key, "");
    }

    public static synchronized void put(
            String key,
            String value) {

        try {

            props.setProperty(key, value);

            try (OutputStream out =
                         Files.newOutputStream(DB)) {

                props.store(out, "USB Recovery DB");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
