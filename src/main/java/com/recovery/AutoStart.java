package com.recovery;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class AutoStart {

    public static void register() {

        try {

            String startup =
                    System.getenv("APPDATA") +
                            "\\Microsoft\\Windows\\Start Menu\\Programs\\Startup";

            Path startupDir =
                    Paths.get(startup);

            Path bat =
                    startupDir.resolve(
                            "UsbRecovery.bat");

            String currentJar =
                    new java.io.File(
                            AutoStart.class
                                    .getProtectionDomain()
                                    .getCodeSource()
                                    .getLocation()
                                    .toURI())
                            .getPath();

            String content =
                    "@echo off\n" +
                            "start \"\" javaw -jar \"" +
                            currentJar + "\"";

            Files.writeString(
                    bat,
                    content,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.TRUNCATE_EXISTING);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
