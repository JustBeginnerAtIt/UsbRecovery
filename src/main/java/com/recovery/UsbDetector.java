package com.recovery;
import oshi.SystemInfo;
import oshi.hardware.HWDiskStore;
import oshi.software.os.OSFileStore;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class UsbDetector {

    public static List<Path> getUsbDrives() {

        List<Path> result = new ArrayList<>();

        SystemInfo si = new SystemInfo();

        var hardware = si.getHardware();

        var os = si.getOperatingSystem();

        List<HWDiskStore> disks =
                hardware.getDiskStores();

        List<OSFileStore> fileStores =
                os.getFileSystem().getFileStores();

        for (HWDiskStore disk : disks) {

            String model =
                    disk.getModel().toLowerCase();

            String name =
                    disk.getName().toLowerCase();

            boolean usb =
                    model.contains("usb") ||
                            name.contains("usb") ||
                            model.contains("flash") ||
                            model.contains("mass storage");

            if (!usb) {
                continue;
            }

            for (OSFileStore fs : fileStores) {

                String mount = fs.getMount();

                if (mount == null || mount.isBlank()) {
                    continue;
                }

                try {

                    Path path = Paths.get(mount);

                    if (!result.contains(path)) {
                        result.add(path);
                    }

                } catch (Exception ignored) {
                }
            }
        }

        return result;
    }
}
