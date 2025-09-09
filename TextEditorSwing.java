import java.io.*;
import javax.swing.*;
import java.awt.*;

public class TextEditorSwing extends JFrame {
    private JTextArea textArea;
    private String clipboard = "";

    public TextEditorSwing() {
        setTitle("Simple Text Editor");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        textArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(textArea);

        JButton typeBtn = new JButton("Type");
        JButton copyBtn = new JButton("Copy");
        JButton cutBtn = new JButton("Cut");
        JButton pasteBtn = new JButton("Paste");
        JButton deleteBtn = new JButton("Delete");
        JButton exitBtn = new JButton("Exit");

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(1, 6, 5, 5));
        buttonPanel.add(typeBtn);
        buttonPanel.add(copyBtn);
        buttonPanel.add(cutBtn);
        buttonPanel.add(pasteBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(exitBtn);

        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        typeBtn.addActionListener(e -> {
            String input = JOptionPane.showInputDialog(this, "Enter text to type:");
            if (input != null) {
                textArea.append(input);
            }
        });

        copyBtn.addActionListener(e -> {
            clipboard = textArea.getText();
            JOptionPane.showMessageDialog(this, "Copied entire text to clipboard.");
        });

        cutBtn.addActionListener(e -> {
            clipboard = textArea.getText();
            textArea.setText("");
            JOptionPane.showMessageDialog(this, "Cut entire text to clipboard.");
        });

        pasteBtn.addActionListener(e -> {
            textArea.append(clipboard);
            JOptionPane.showMessageDialog(this, "Pasted clipboard at the end.");
        });

        deleteBtn.addActionListener(e -> {
            textArea.setText("");
            JOptionPane.showMessageDialog(this, "Deleted all text.");
        });

        exitBtn.addActionListener(e -> System.exit(0));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TextEditorSwing().setVisible(true);
        });
    }
}
