package com.recovery;
import javax.swing.*;

public class NotificationService {

    public static void show(
            int files,
            int dirs) {

        SwingUtilities.invokeLater(() ->
                JOptionPane.showMessageDialog(
                        null,
                        "Копирование с флеш-накопителя завершено!\n\n" +
                                "Количество скопированных папок: " + dirs + "\n" +
                                "Количество скопированных файлов: " + files,
                        "USB Recovery",
                        JOptionPane.INFORMATION_MESSAGE));
    }
}
