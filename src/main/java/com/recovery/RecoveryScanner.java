package com.recovery;

import java.nio.file.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

public class RecoveryScanner {

    public static void scan(Path usbRoot) throws Exception {
        AtomicInteger filesCopied = new AtomicInteger();
        AtomicInteger dirsCopied = new AtomicInteger();

        String date = LocalDate.now()
                .format(DateTimeFormatter.ofPattern("dd_MM_yyyy"));

        Path desktop = Paths.get(
                System.getProperty("user.home"),
                "Desktop",
                "recovery_folder_" + date);

        Files.createDirectories(desktop);

        var executor =
                Executors.newVirtualThreadPerTaskExecutor();

        Files.walk(usbRoot)
                .forEach(path -> {

                    executor.submit(() -> {

                        try {

                            if (Files.isDirectory(path)) {
                                return;
                            }

                            String hash =
                                    FileHasher.sha256(path);

                            String key =
                                    path.toString();

                            String oldHash =
                                    HashDatabase.get(key);

                            if (!hash.equals(oldHash)) {

                                Path relative =
                                        usbRoot.relativize(path);

                                Path target =
                                        desktop.resolve(relative);

                                if (target.getParent() != null) {

                                    Files.createDirectories(
                                            target.getParent());
                                }

                                dirsCopied.incrementAndGet();

                                Files.copy(
                                        path,
                                        target,
                                        StandardCopyOption.REPLACE_EXISTING,
                                        StandardCopyOption.COPY_ATTRIBUTES);

                                HashDatabase.put(key, hash);

                                filesCopied.incrementAndGet();

                                System.out.println(
                                        "Copied: " + path);
                            }

                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    });
                });

        executor.shutdown();

        while (!executor.isTerminated()) {
            Thread.sleep(500);
        }

        NotificationService.show(
                filesCopied.get(),
                dirsCopied.get());
    }
}
