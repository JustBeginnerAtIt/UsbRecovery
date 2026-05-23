package com.recovery;
import java.awt.*;
import java.awt.image.BufferedImage;

public class TrayManager {

    public static void init()
            throws Exception {

        if (!SystemTray.isSupported()) {
            return;
        }

        SystemTray tray =
                SystemTray.getSystemTray();

        PopupMenu menu =
                new PopupMenu();

        MenuItem exit =
                new MenuItem("Exit");

        exit.addActionListener(e -> {
            System.exit(0);
        });

        menu.add(exit);

        BufferedImage image =
                new BufferedImage(
                        16,
                        16,
                        BufferedImage.TYPE_INT_ARGB);

        TrayIcon trayIcon =
                new TrayIcon(
                        image,
                        "USB Recovery",
                        menu);

        trayIcon.setImageAutoSize(true);

        tray.add(trayIcon);
    }
}