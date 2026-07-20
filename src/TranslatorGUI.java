import javax.swing.*;
import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.util.Map;
import java.awt.Font;

public class TranslatorGUI extends JFrame {
    private JTextArea inputArea;
    private JTextArea outputArea;
    private JComboBox<String> sourceLanguage;
    private JComboBox<String> targetLanguage;
    private JButton translateButton;
    private JButton copyButton;
    private Map<String, String> languages;

    public TranslatorGUI() {

        languages = Language.getLanguages();

        setTitle("Language Translation Tool");
        setSize(700, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        createUI();

        setVisible(true);
    }

    private void createUI() {

        setLayout(new BorderLayout(10, 10));

        JPanel topPanel = new JPanel(new GridLayout(2, 2, 10, 10));

        sourceLanguage = new JComboBox<>(languages.keySet().toArray(new String[0]));
        targetLanguage = new JComboBox<>(languages.keySet().toArray(new String[0]));

        sourceLanguage.setSelectedItem("English");
        targetLanguage.setSelectedItem("Hindi");

        topPanel.add(new JLabel("Source Language"));
        topPanel.add(new JLabel("Target Language"));

        topPanel.add(sourceLanguage);
        topPanel.add(targetLanguage);

        add(topPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridLayout(2, 1, 10, 10));

        inputArea = new JTextArea();
        inputArea.setLineWrap(true);
        inputArea.setWrapStyleWord(true);

        outputArea = new JTextArea();
        outputArea.setLineWrap(true);
        outputArea.setWrapStyleWord(true);
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Nirmala UI", Font.PLAIN, 18));

        centerPanel.add(new JScrollPane(inputArea));
        centerPanel.add(new JScrollPane(outputArea));

        add(centerPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();

        translateButton = new JButton("Translate");
        copyButton = new JButton("Copy");

        bottomPanel.add(translateButton);
        bottomPanel.add(copyButton);

        add(bottomPanel, BorderLayout.SOUTH);

        translateButton.addActionListener(e -> translateText());

        copyButton.addActionListener(e -> {

            StringSelection selection =
                    new StringSelection(outputArea.getText());

            Toolkit.getDefaultToolkit()
                    .getSystemClipboard()
                    .setContents(selection, null);

            JOptionPane.showMessageDialog(this,
                    "Translated text copied!");
        });
    }

    private void translateText() {

        String text = inputArea.getText().trim();

        if (text.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter text.");
            return;
        }
        String source =
                languages.get(sourceLanguage.getSelectedItem());
        String target =
                languages.get(targetLanguage.getSelectedItem());
        String translated =
                TranslatorService.translate(text, source, target);
        outputArea.setText(translated);
    }
}
