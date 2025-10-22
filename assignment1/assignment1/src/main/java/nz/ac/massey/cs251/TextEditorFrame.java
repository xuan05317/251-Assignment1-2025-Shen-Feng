package nz.ac.massey.cs251;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.List;

/**
 * 文本编辑器主窗口类（直接放在根包nz.ac.massey.cs251下）
 * 功能：初始化GUI界面、创建菜单、管理窗口实例，作为程序入口
 */
public class TextEditorFrame extends JFrame {
    // 管理所有打开的窗口，用于统一退出
    private static final List<TextEditorFrame> openWindows = new ArrayList<>();
    // 文本编辑区域（后续可替换为支持语法高亮的组件）
    protected JTextArea textArea;

    /**
     * 构造方法：初始化窗口、菜单和文本区域
     */
    public TextEditorFrame() {
        initializeFrame();    // 初始化窗口基本属性
        createMenuBar();      // 创建顶部菜单
        createTextArea();     // 创建文本编辑区域
        bindEditShortcuts();  // 绑定复制/粘贴/剪切快捷键
        openWindows.add(this);
        setVisible(true);
    }

    /**
     * 初始化窗口基本属性
     */
    private void initializeFrame() {
        setTitle("Massey Text Editor");
        setSize(800, 600);
        setLocationRelativeTo(null); // 居中显示

        // 窗口关闭逻辑：关闭当前窗口，所有窗口关闭时退出程序
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                openWindows.remove(TextEditorFrame.this);
                dispose();
                if (openWindows.isEmpty()) {
                    System.exit(0);
                }
            }
        });
    }

    /**
     * 创建顶部菜单栏及子菜单（File/Search/View/Help）
     */
    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        // 1. File菜单：New/Open/Save/Save as PDF/Print/Exit
        JMenu fileMenu = new JMenu("File");
        fileMenu.setMnemonic('F');

        // 新建窗口（New）
        JMenuItem newItem = new JMenuItem("New");
        newItem.setAccelerator(KeyStroke.getKeyStroke("ctrl N"));
        newItem.addActionListener(e -> new TextEditorFrame());

        // 打开文件（Open）- 调用FileOperations
        JMenuItem openItem = new JMenuItem("Open");
        openItem.setAccelerator(KeyStroke.getKeyStroke("ctrl O"));
        openItem.addActionListener(e -> FileOperations.openFile(textArea, this));

        // 保存文件（Save）- 调用FileOperations
        JMenuItem saveItem = new JMenuItem("Save");
        saveItem.setAccelerator(KeyStroke.getKeyStroke("ctrl S"));
        saveItem.addActionListener(e -> FileOperations.saveFile(textArea, this));

        // 保存为PDF（Save as PDF）- 调用FileOperations
        JMenuItem savePdfItem = new JMenuItem("Save as PDF");
        savePdfItem.addActionListener(e -> FileOperations.saveAsPdf(textArea, this));

        // 打印（Print）- 调用PrintOperations
        JMenuItem printItem = new JMenuItem("Print");
        printItem.setAccelerator(KeyStroke.getKeyStroke("ctrl P"));
        printItem.addActionListener(e -> PrintOperations.printText(textArea, this));

        // 退出（Exit）
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> openWindows.forEach(win ->
                win.dispatchEvent(new WindowEvent(win, WindowEvent.WINDOW_CLOSING))
        ));

        // 添加File子菜单
        fileMenu.add(newItem);
        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        fileMenu.add(savePdfItem);
        fileMenu.addSeparator();
        fileMenu.add(printItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        // 2. Search菜单：搜索功能
        JMenu searchMenu = new JMenu("Search");
        searchMenu.setMnemonic('S');
        JMenuItem searchItem = new JMenuItem("Search");
        searchItem.setAccelerator(KeyStroke.getKeyStroke("ctrl F"));
        searchItem.addActionListener(e -> EditOperations.searchText(textArea, this));
        searchMenu.add(searchItem);

        // 3. Edit菜单：时间日期插入（补充SCPC快捷键之外的编辑功能）
        JMenu editMenu = new JMenu("Edit");
        editMenu.setMnemonic('E');
        JMenuItem dateTimeItem = new JMenuItem("Insert DateTime");
        dateTimeItem.addActionListener(e -> EditOperations.insertDateTime(textArea));
        editMenu.add(dateTimeItem);

        // 4. Help菜单：About
        JMenu helpMenu = new JMenu("Help");
        helpMenu.setMnemonic('H');
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e -> showAboutDialog());
        helpMenu.add(aboutItem);

        // 组装菜单栏
        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        menuBar.add(searchMenu);
        menuBar.add(helpMenu);
        setJMenuBar(menuBar);
    }

    /**
     * 创建文本编辑区域（带滚动条）
     */
    private void createTextArea() {
        textArea = new JTextArea();
        textArea.setFont(new Font("Arial", Font.PLAIN, 12));
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        getContentPane().add(scrollPane, BorderLayout.CENTER);
    }

    /**
     * 绑定复制/粘贴/剪切快捷键（调用EditOperations）
     */
    private void bindEditShortcuts() {
        EditOperations.bindEditShortcuts(textArea);
    }

    /**
     * 显示关于对话框
     */
    private void showAboutDialog() {
        String info = "Massey University 159.251 Assignment 1\n\n"
                + "Text Editor\n\n"
                + "Developers:\n"
                + " - Student 1 (ID: XXXXXXXX)\n"
                + " - Student 2 (ID: YYYYYYYY)";
        JOptionPane.showMessageDialog(this, info, "About", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * 程序入口
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(TextEditorFrame::new);
    }
}