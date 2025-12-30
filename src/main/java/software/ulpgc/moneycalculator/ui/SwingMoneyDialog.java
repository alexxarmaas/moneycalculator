package software.ulpgc.moneycalculator.ui;

import software.ulpgc.moneycalculator.model.Currency;
import software.ulpgc.moneycalculator.model.Money;

import javax.swing.JComboBox;
import javax.swing.JTextField;

public class SwingMoneyDialog implements MoneyDialog {
    private final JTextField amountField;
    private final JComboBox<Currency> fromCombo;

    public SwingMoneyDialog(JTextField amountField, JComboBox<Currency> fromCombo) {
        this.amountField = amountField;
        this.fromCombo = fromCombo;
    }

    @Override
    public Money get() {
        Currency currency = (Currency) fromCombo.getSelectedItem();
        if (currency == null) {
            throw new IllegalArgumentException("Please select a source currency.");
        }
        double amount = parseAmount(amountField.getText());
        return new Money(amount, currency);
    }

    private double parseAmount(String text) {
        try {
            return Double.parseDouble(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Enter a valid numeric amount.");
        }
    }
}
