package nz.ac.massey.cs251;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 编辑功能：复制/粘贴/剪切、搜索、时间插入
 */
public class EditOperations {

    // 文本搜索
    public static void searchText(JTextArea textArea, Component parent) {
        String searchTerm = JOptionPane.showInputDialog(parent, "请输入搜索内容：", "搜索", JOptionPane.QUESTION_MESSAGE);
        if (searchTerm == null || searchTerm.trim().isEmpty()) return;

        String content = textArea.getText();
        int start = content.indexOf(searchTerm, textArea.getCaretPosition());
        if (start == -1) start = content.indexOf(searchTerm);

        if (start != -1) {
            textArea.setSelectionStart(start);
            textArea.setSelectionEnd(start + searchTerm.length());
            textArea.requestFocus();
        } else {
            JOptionPane.showMessageDialog(parent, "未找到：" + searchTerm, "结果", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // 插入时间日期
    public static void insertDateTime(JTextArea textArea) {
        LocalDateTime now = LocalDateTime.now();
        String dateTime = now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) + "\n";
        textArea.insert(dateTime, textArea.getCaretPosition());
    }

    // 绑定复制/剪切/粘贴快捷键（使用AbstractAction消除警告）
    public static void bindEditShortcuts(JTextArea textArea) {
        // 复制 (Ctrl+C)
        textArea.getActionMap().put("copy", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textArea.copy();
            }
        });
        textArea.getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_C, Toolkit.getDefaultToolkit().getMenuShortcutKeyMaskEx()), "copy");

        // 剪切 (Ctrl+X)
        textArea.getActionMap().put("cut", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textArea.cut();
            }
        });
        textArea.getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_X, Toolkit.getDefaultToolkit().getMenuShortcutKeyMaskEx()), "cut");

        // 粘贴 (Ctrl+V)
        textArea.getActionMap().put("paste", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textArea.paste();
            }
        });
        textArea.getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_V, Toolkit.getDefaultToolkit().getMenuShortcutKeyMaskEx()), "paste");
    }
}