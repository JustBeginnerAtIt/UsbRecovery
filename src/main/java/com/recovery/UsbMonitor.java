package com.recovery;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class UsbMonitor {

    private static final Set<String> known =
            new HashSet<>();

    public static void start()
            throws Exception {

        while (true) {

            List<Path> usbDrives =
                    UsbDetector.getUsbDrives();

            for (Path path : usbDrives) {

                String p = path.toString();

                if (!known.contains(p)) {

                    known.add(p);

                    System.out.println(
                            "USB connected: " + p);

                    Thread.startVirtualThread(() -> {

                        try {
                            RecoveryScanner.scan(path);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    });
                }
            }

            Thread.sleep(2000);
        }
    }
}
