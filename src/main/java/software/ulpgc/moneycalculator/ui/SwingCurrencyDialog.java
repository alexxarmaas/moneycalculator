package software.ulpgc.moneycalculator.ui;

import software.ulpgc.moneycalculator.model.Currency;

import javax.swing.JComboBox;

public class SwingCurrencyDialog implements CurrencyDialog {
    private final JComboBox<Currency> comboBox;

    public SwingCurrencyDialog(JComboBox<Currency> comboBox) {
        this.comboBox = comboBox;
    }

    @Override
    public Currency get() {
        Currency currency = (Currency) comboBox.getSelectedItem();
        if (currency == null) {
            throw new IllegalArgumentException("Please select a target currency.");
        }
        return currency;
    }
}
