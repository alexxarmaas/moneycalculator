package software.ulpgc.moneycalculator.ui;

import com.formdev.flatlaf.FlatLightLaf;
import software.ulpgc.moneycalculator.control.ExchangeMoneyCommand;
import software.ulpgc.moneycalculator.io.ExchangeRateLoader;
import software.ulpgc.moneycalculator.model.Currency;

import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.ListCellRenderer;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.List;

public class MoneyCalculatorFrame extends JFrame {
    private final JTextField amountField = new JTextField("1.00", 10);
    private final JComboBox<Currency> fromCombo;
    private final JComboBox<Currency> toCombo;
    private final JLabel resultLabel = new JLabel(" ");

    public MoneyCalculatorFrame(List<Currency> currencies, ExchangeRateLoader exchangeRateLoader) {
        super("Money Calculator");
        FlatLightLaf.setup();
        this.fromCombo = new JComboBox<>(currencies.toArray(new Currency[0]));
        this.toCombo = new JComboBox<>(currencies.toArray(new Currency[0]));
        configureRenderer();

        SwingMoneyDialog moneyDialog = new SwingMoneyDialog(amountField, fromCombo);
        SwingCurrencyDialog currencyDialog = new SwingCurrencyDialog(toCombo);
        SwingMoneyDisplay moneyDisplay = new SwingMoneyDisplay(resultLabel);
        ExchangeMoneyCommand command = new ExchangeMoneyCommand(moneyDialog, currencyDialog, exchangeRateLoader, moneyDisplay);

        JButton convertButton = new JButton("Convert");
        convertButton.addActionListener(e -> execute(command));

        JPanel form = buildForm(convertButton);
        add(form, BorderLayout.CENTER);
        add(buildResultPanel(), BorderLayout.SOUTH);
        pack();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
    }

    private void execute(ExchangeMoneyCommand command) {
        try {
            command.execute();
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Invalid input", JOptionPane.WARNING_MESSAGE);
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, "Could not fetch exchange rate. " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private JPanel buildForm(JButton convertButton) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(new EmptyBorder(12, 12, 12, 12));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 6, 6, 6);
        c.fill = GridBagConstraints.HORIZONTAL;

        c.gridx = 0;
        c.gridy = 0;
        panel.add(new JLabel("Amount"), c);
        c.gridx = 1;
        panel.add(amountField, c);

        c.gridx = 0;
        c.gridy = 1;
        panel.add(new JLabel("From"), c);
        c.gridx = 1;
        panel.add(fromCombo, c);

        c.gridx = 0;
        c.gridy = 2;
        panel.add(new JLabel("To"), c);
        c.gridx = 1;
        panel.add(toCombo, c);

        c.gridx = 0;
        c.gridy = 3;
        c.gridwidth = 2;
        c.anchor = GridBagConstraints.CENTER;
        panel.add(convertButton, c);

        return panel;
    }

    private JPanel buildResultPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        resultLabel.setFont(resultLabel.getFont().deriveFont(Font.BOLD, resultLabel.getFont().getSize2D() + 1));
        panel.add(new JLabel("Result:"));
        panel.add(resultLabel);
        panel.setBorder(new EmptyBorder(0, 12, 12, 12));
        return panel;
    }

    private void configureRenderer() {
        ListCellRenderer<? super Currency> renderer = new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Currency currency) {
                    label.setText(currency.code() + " - " + currency.country());
                } else {
                    label.setText("");
                }
                return label;
            }
        };
        fromCombo.setRenderer(renderer);
        toCombo.setRenderer(renderer);
    }

    public static void launch(List<Currency> currencies, ExchangeRateLoader exchangeRateLoader) {
        SwingUtilities.invokeLater(() -> new MoneyCalculatorFrame(currencies, exchangeRateLoader).setVisible(true));
    }
}
