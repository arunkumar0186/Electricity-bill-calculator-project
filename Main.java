import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.text.NumberFormat;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * A beginner-friendly electricity bill calculator built with Java Swing.
 */
public class Main extends JFrame {
    private static final Color BLUE = new Color(28, 91, 166);
    private static final Color DARK_BLUE = new Color(20, 60, 110);
    private static final Color LIGHT_BLUE = new Color(239, 246, 253);
    private static final Color TEXT = new Color(45, 55, 72);

    private final JTextField nameField = new JTextField(22);
    private final JTextField numberField = new JTextField(22);
    private final JTextField unitsField = new JTextField(22);
    private final JTextArea resultArea = new JTextArea(8, 32);
    private final JLabel billMetric = new JLabel("—");
    private final JLabel unitsMetric = new JLabel("—");
    private final JLabel slabMetric = new JLabel("—");

    public Main() {
        setTitle("Electricity Billing Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(820, 700));
        setLocationRelativeTo(null);
        setContentPane(createMainPanel());
        pack();
        setLocationRelativeTo(null);
    }

    private JPanel createMainPanel() {
        JPanel root = new JPanel(new BorderLayout(0, 22));
        root.setBackground(LIGHT_BLUE);
        root.setBorder(BorderFactory.createEmptyBorder(26, 32, 24, 32));

        JPanel header = new JPanel(new BorderLayout(0, 6));
        header.setOpaque(false);
        JLabel title = new JLabel("Energy Overview");
        title.setFont(new Font("Segoe UI", Font.BOLD, 25));
        title.setForeground(DARK_BLUE);
        JLabel subtitle = new JLabel("Electricity billing dashboard  /  Calculate and review a consumer bill");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(new Color(93, 108, 126));
        header.add(title, BorderLayout.NORTH);
        header.add(subtitle, BorderLayout.SOUTH);
        root.add(header, BorderLayout.NORTH);

        JPanel dashboard = new JPanel(new BorderLayout(0, 18));
        dashboard.setOpaque(false);
        dashboard.add(createMetricsPanel(), BorderLayout.NORTH);
        dashboard.add(createWorkspacePanel(), BorderLayout.CENTER);
        root.add(dashboard, BorderLayout.CENTER);
        root.add(createButtonPanel(), BorderLayout.SOUTH);
        return root;
    }

    private JPanel createMetricsPanel() {
        JPanel metrics = new JPanel(new GridBagLayout());
        metrics.setOpaque(false);
        addMetric(metrics, 0, "CURRENT BILL", billMetric, "Calculated amount");
        addMetric(metrics, 1, "UNITS CONSUMED", unitsMetric, "Current calculation");
        addMetric(metrics, 2, "TOP SLAB REACHED", slabMetric, "Illustrative rate plan");
        return metrics;
    }

    private void addMetric(JPanel panel, int column, String title, JLabel value, String caption) {
        JPanel card = new JPanel(new BorderLayout(0, 10));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 229, 239)),
                BorderFactory.createEmptyBorder(16, 18, 16, 18)));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
        titleLabel.setForeground(new Color(93, 108, 126));
        value.setFont(new Font("Segoe UI", Font.BOLD, 23));
        value.setForeground(DARK_BLUE);
        JLabel captionLabel = new JLabel(caption);
        captionLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        captionLabel.setForeground(new Color(120, 133, 148));

        JPanel text = new JPanel(new BorderLayout(0, 4));
        text.setOpaque(false);
        text.add(value, BorderLayout.NORTH);
        text.add(captionLabel, BorderLayout.SOUTH);
        card.add(titleLabel, BorderLayout.NORTH);
        card.add(text, BorderLayout.CENTER);

        GridBagConstraints constraints = new GridBagConstraints();
        constraints.gridx = column;
        constraints.gridy = 0;
        constraints.weightx = 1;
        constraints.fill = GridBagConstraints.BOTH;
        constraints.insets = new Insets(0, column == 0 ? 0 : 8, 0, column == 2 ? 0 : 8);
        panel.add(card, constraints);
    }

    private JPanel createWorkspacePanel() {
        JPanel workspace = new JPanel(new GridBagLayout());
        workspace.setOpaque(false);
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.gridy = 0;
        constraints.weighty = 1;
        constraints.fill = GridBagConstraints.BOTH;
        constraints.insets = new Insets(0, 0, 0, 10);
        constraints.gridx = 0;
        constraints.weightx = 1.05;
        workspace.add(createFormPanel(), constraints);
        constraints.gridx = 1;
        constraints.weightx = 0.95;
        constraints.insets = new Insets(0, 10, 0, 0);
        workspace.add(createResultPanel(), constraints);
        return workspace;
    }

    private JPanel createFormPanel() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 229, 239)),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)));

        GridBagConstraints headingConstraints = new GridBagConstraints();
        headingConstraints.gridx = 0;
        headingConstraints.gridy = 0;
        headingConstraints.gridwidth = 2;
        headingConstraints.weightx = 1;
        headingConstraints.fill = GridBagConstraints.HORIZONTAL;
        headingConstraints.anchor = GridBagConstraints.WEST;
        headingConstraints.insets = new Insets(0, 0, 18, 0);
        form.add(createSectionHeading("New bill", "Enter the consumer and meter details."), headingConstraints);

        addFormRow(form, 1, "Consumer Name", nameField);
        addFormRow(form, 2, "Consumer Number", numberField);
        addFormRow(form, 3, "Units Consumed", unitsField);

        JLabel rates = new JLabel(
                "<html><b>Sample rates</b><br>"
                + "0–100 units: ₹1.50/unit<br>"
                + "101–200 units: ₹2.50/unit<br>"
                + "Above 200 units: ₹4.00/unit<br><br>"
                + "<font color='#788594'>Illustrative rates only; not official tariffs.</font></html>");
        rates.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        rates.setForeground(new Color(63, 78, 95));
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.gridx = 0;
        constraints.gridy = 4;
        constraints.gridwidth = 2;
        constraints.weightx = 1;
        constraints.fill = GridBagConstraints.HORIZONTAL;
        constraints.anchor = GridBagConstraints.WEST;
        constraints.insets = new Insets(4, 0, 0, 0);
        form.add(rates, constraints);

        JButton calculateButton = createButton("Calculate Electricity Bill", BLUE, Color.WHITE);
        calculateButton.addActionListener(event -> calculateBill());
        getRootPane().setDefaultButton(calculateButton);
        GridBagConstraints buttonConstraints = new GridBagConstraints();
        buttonConstraints.gridx = 0;
        buttonConstraints.gridy = 5;
        buttonConstraints.gridwidth = 2;
        buttonConstraints.weightx = 1;
        buttonConstraints.fill = GridBagConstraints.HORIZONTAL;
        buttonConstraints.insets = new Insets(18, 0, 0, 0);
        form.add(calculateButton, buttonConstraints);
        return form;
    }

    private JPanel createSectionHeading(String title, String subtitle) {
        JPanel heading = new JPanel(new BorderLayout(0, 4));
        heading.setOpaque(false);
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 19));
        titleLabel.setForeground(DARK_BLUE);
        JLabel subtitleLabel = new JLabel(subtitle);
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitleLabel.setForeground(new Color(93, 108, 126));
        heading.add(titleLabel, BorderLayout.NORTH);
        heading.add(subtitleLabel, BorderLayout.SOUTH);
        return heading;
    }

    private void addFormRow(JPanel form, int row, String labelText, JTextField field) {
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(TEXT);

        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setForeground(TEXT);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(195, 207, 222)),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)));

        GridBagConstraints labelConstraints = new GridBagConstraints();
        labelConstraints.gridx = 0;
        labelConstraints.gridy = row;
        labelConstraints.anchor = GridBagConstraints.WEST;
        labelConstraints.insets = new Insets(0, 0, 16, 12);
        form.add(label, labelConstraints);

        GridBagConstraints fieldConstraints = new GridBagConstraints();
        fieldConstraints.gridx = 1;
        fieldConstraints.gridy = row;
        fieldConstraints.weightx = 1;
        fieldConstraints.fill = GridBagConstraints.HORIZONTAL;
        fieldConstraints.insets = new Insets(0, 0, 16, 0);
        form.add(field, fieldConstraints);
    }

    private JPanel createResultPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 14));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 229, 239)),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)));

        resultArea.setEditable(false);
        resultArea.setFocusable(false);
        resultArea.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        resultArea.setForeground(TEXT);
        resultArea.setBackground(Color.WHITE);
        resultArea.setLineWrap(true);
        resultArea.setWrapStyleWord(true);
        resultArea.setText("Calculate a bill to see the consumer details and amount here.");

        JLabel sectionHeading = new JLabel("Bill details");
        sectionHeading.setFont(new Font("Segoe UI", Font.BOLD, 19));
        sectionHeading.setForeground(DARK_BLUE);
        panel.add(sectionHeading, BorderLayout.NORTH);
        panel.add(resultArea, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel buttons = new JPanel(new GridBagLayout());
        buttons.setOpaque(false);

        JButton clearButton = createButton("Clear", Color.WHITE, BLUE);
        JButton exitButton = createButton("Exit", Color.WHITE, new Color(90, 100, 112));

        clearButton.addActionListener(event -> clearForm());
        exitButton.addActionListener(event -> dispose());

        GridBagConstraints constraints = new GridBagConstraints();
        constraints.gridx = 0;
        constraints.weightx = 1;
        JPanel spacer = new JPanel();
        spacer.setOpaque(false);
        buttons.add(spacer, constraints);
        constraints.gridx = 1;
        constraints.weightx = 0;
        constraints.insets = new Insets(0, 0, 0, 8);
        buttons.add(clearButton, constraints);
        constraints.gridx = 2;
        constraints.insets = new Insets(0, 0, 0, 0);
        buttons.add(exitButton, constraints);
        return buttons;
    }

    private JButton createButton(String text, Color background, Color foreground) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(foreground);
        button.setBackground(background);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(background.equals(Color.WHITE)
                        ? new Color(195, 207, 222) : background),
                BorderFactory.createEmptyBorder(10, 14, 10, 14)));
        return button;
    }

    private void calculateBill() {
        String consumerName = nameField.getText().trim();
        String consumerNumber = numberField.getText().trim();
        String unitsText = unitsField.getText().trim();

        if (consumerName.isEmpty() || consumerNumber.isEmpty() || unitsText.isEmpty()) {
            showInputError("Please enter the consumer name, consumer number, and units consumed.");
            return;
        }

        int units;
        try {
            units = Integer.parseInt(unitsText);
        } catch (NumberFormatException exception) {
            showInputError("Units consumed must be a whole number.");
            unitsField.requestFocusInWindow();
            return;
        }

        if (units < 0) {
            showInputError("Units consumed cannot be negative.");
            unitsField.requestFocusInWindow();
            return;
        }

        double bill = calculateCharge(units);
        NumberFormat currency = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("en-IN"));
        billMetric.setText(currency.format(bill));
        unitsMetric.setText(Integer.toString(units));
        slabMetric.setText(units <= 100 ? "0–100 units" : units <= 200 ? "101–200 units" : "> 200 units");
        resultArea.setText(
                "CONSUMER\n"
                + consumerName + "\n"
                + "Consumer number\n"
                + consumerNumber + "\n\n"
                + "UNITS CONSUMED\n"
                + units + " units\n\n"
                + "TOTAL AMOUNT\n"
                + currency.format(bill) + "\n\n"
                + "Calculated using illustrative sample rates.");
    }

    // Applies each rate only to the units in its slab.
    private double calculateCharge(int units) {
        if (units <= 100) {
            return units * 1.50;
        }
        if (units <= 200) {
            return (100 * 1.50) + ((units - 100) * 2.50);
        }
        return (100 * 1.50) + (100 * 2.50) + ((units - 200) * 4.00);
    }

    private void showInputError(String message) {
        JOptionPane.showMessageDialog(
                this, message, "Check your input", JOptionPane.ERROR_MESSAGE);
    }

    private void clearForm() {
        nameField.setText("");
        numberField.setText("");
        unitsField.setText("");
        billMetric.setText("—");
        unitsMetric.setText("—");
        slabMetric.setText("—");
        resultArea.setText("Calculate a bill to see the consumer details and amount here.");
        nameField.requestFocusInWindow();
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception exception) {
            // Keep Swing's default look and feel if the system one is unavailable.
        }

        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}
