package nz.ac.massey.cs251;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.poi.hwpf.HWPFDocument;
import org.apache.poi.hwpf.extractor.WordExtractor;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

public class FileOperations {

    // 打开文件（仅支持.txt/.rtf）
    public static void openFile(JTextArea textArea, Component parent) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new javax.swing.filechooser.FileFilter() {
            @Override
            public boolean accept(File f) {
                return f.isDirectory() || f.getName().toLowerCase().matches(".*\\.(txt|rtf)"); // 移除.odt
            }
            @Override
            public String getDescription() {
                return "支持的文件 (.txt, .rtf)"; // 更新描述
            }
        });

        int result = fileChooser.showOpenDialog(parent);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try {
                textArea.setText(readFileContent(file));
            } catch (Exception e) {
                JOptionPane.showMessageDialog(parent, "打开失败：" + e.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // 读取文件内容（移除.odt处理）
    private static String readFileContent(File file) throws Exception {
        String name = file.getName().toLowerCase();
        if (name.endsWith(".txt")) {
            return Files.readString(Paths.get(file.getPath()), StandardCharsets.UTF_8);
        } else if (name.endsWith(".rtf")) {
            try (HWPFDocument doc = new HWPFDocument(new FileInputStream(file));
                 WordExtractor extractor = new WordExtractor(doc)) {
                return String.join("\n", extractor.getParagraphText());
            }
        }
        throw new IllegalArgumentException("不支持的文件格式（仅支持.txt和.rtf）");
    }

    // 保存为.txt（不变）
    public static void saveFile(JTextArea textArea, Component parent) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new javax.swing.filechooser.FileFilter() {
            @Override
            public boolean accept(File f) {
                return f.isDirectory() || f.getName().toLowerCase().endsWith(".txt");
            }
            @Override
            public String getDescription() {
                return "文本文件 (.txt)";
            }
        });

        int result = fileChooser.showSaveDialog(parent);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            if (!file.getName().endsWith(".txt")) {
                file = new File(file.getPath() + ".txt");
            }
            try {
                Files.writeString(Paths.get(file.getPath()), textArea.getText(), StandardCharsets.UTF_8);
                JOptionPane.showMessageDialog(parent, "已保存至：" + file.getPath(), "成功", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(parent, "保存失败：" + e.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // 保存为PDF（不变，已修复）
    public static void saveAsPdf(JTextArea textArea, Component parent) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new javax.swing.filechooser.FileFilter() {
            @Override
            public boolean accept(File f) {
                return f.isDirectory() || f.getName().toLowerCase().endsWith(".pdf");
            }
            @Override
            public String getDescription() {
                return "PDF文件 (.pdf)";
            }
        });

        int result = fileChooser.showSaveDialog(parent);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            if (!file.getName().endsWith(".pdf")) {
                file = new File(file.getPath() + ".pdf");
            }

            try (PDDocument document = new PDDocument()) {
                PDPage page = new PDPage();
                document.addPage(page);

                float currentY = 700;
                PDPageContentStream contentStream = new PDPageContentStream(document, page);
                contentStream.setFont(PDType1Font.HELVETICA, 12);
                contentStream.beginText();
                contentStream.newLineAtOffset(50, currentY);

                String[] lines = textArea.getText().split("\n");
                for (String line : lines) {
                    contentStream.showText(line);
                    currentY -= 15;
                    contentStream.newLineAtOffset(0, -15);

                    if (currentY < 50) {
                        contentStream.endText();
                        contentStream.close();
                        page = new PDPage();
                        document.addPage(page);
                        contentStream = new PDPageContentStream(document, page);
                        contentStream.setFont(PDType1Font.HELVETICA, 12);
                        contentStream.beginText();
                        currentY = 700;
                        contentStream.newLineAtOffset(50, currentY);
                    }
                }
                contentStream.endText();
                contentStream.close();
                document.save(file);
                JOptionPane.showMessageDialog(parent, "PDF已保存至：" + file.getPath(), "成功", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(parent, "PDF转换失败：" + e.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}