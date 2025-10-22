package nz.ac.massey.cs251;

import org.fife.ui.rsyntaxtextarea.RSyntaxTextArea;
import org.fife.ui.rsyntaxtextarea.SyntaxConstants;
import org.fife.ui.rtextarea.RTextScrollPane;

import javax.swing.*;
import java.awt.*;

/**
 * 语法高亮功能（支持.java/.py/.js）
 */
public class SyntaxHighlighter {

    // 创建支持高亮的文本区域
    public static RSyntaxTextArea createHighlightTextArea() {
        RSyntaxTextArea textArea = new RSyntaxTextArea();
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setCodeFoldingEnabled(true);
        return textArea;
    }

    // 根据文件后缀设置高亮样式
    public static void setSyntaxStyle(RSyntaxTextArea textArea, String fileName) {
        String lowerName = fileName.toLowerCase();
        if (lowerName.endsWith(".java")) {
            textArea.setSyntaxEditingStyle(SyntaxConstants.SYNTAX_STYLE_JAVA);
        } else if (lowerName.endsWith(".py")) {
            textArea.setSyntaxEditingStyle(SyntaxConstants.SYNTAX_STYLE_PYTHON);
        } else if (lowerName.endsWith(".js")) {
            textArea.setSyntaxEditingStyle(SyntaxConstants.SYNTAX_STYLE_JAVASCRIPT);
        } else {
            textArea.setSyntaxEditingStyle(SyntaxConstants.SYNTAX_STYLE_NONE);
        }
    }

    // 创建带滚动条的高亮面板
    public static JScrollPane createHighlightScrollPane(RSyntaxTextArea textArea) {
        return new RTextScrollPane(textArea);
    }
}