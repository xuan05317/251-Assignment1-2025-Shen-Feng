package nz.ac.massey.cs251;

import javax.swing.*;
import java.awt.*;
import java.awt.print.PageFormat;
import java.awt.print.Printable;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;

/**
 * 打印功能实现
 */
public class PrintOperations {

    // 打印文本内容
    public static void printText(JTextArea textArea, Component parent) {
        PrinterJob printerJob = PrinterJob.getPrinterJob();
        PageFormat pageFormat = printerJob.defaultPage();

        printerJob.setPrintable((graphics, format, pageIndex) -> {
            if (pageIndex > 0) return Printable.NO_SUCH_PAGE;

            Graphics2D g2d = (Graphics2D) graphics;
            g2d.translate(format.getImageableX(), format.getImageableY());
            g2d.setFont(new Font("Arial", Font.PLAIN, 12));

            String[] lines = textArea.getText().split("\n");
            int y = 20;
            for (String line : lines) {
                g2d.drawString(line, 0, y);
                y += 15;
                if (y > format.getImageableHeight()) break;
            }
            return Printable.PAGE_EXISTS;
        }, pageFormat);

        if (printerJob.printDialog()) {
            try {
                printerJob.print();
            } catch (PrinterException e) {
                JOptionPane.showMessageDialog(parent, "打印失败：" + e.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}