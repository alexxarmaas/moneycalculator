package software.ulpgc.moneycalculator.ui;

import software.ulpgc.moneycalculator.model.Money;

import javax.swing.JLabel;
import java.text.DecimalFormat;

public class SwingMoneyDisplay implements MoneyDisplay {
    private final JLabel label;
    private final DecimalFormat formatter = new DecimalFormat("#,##0.00");

    public SwingMoneyDisplay(JLabel label) {
        this.label = label;
    }

    @Override
    public void show(Money money) {
        String text = formatter.format(money.amount()) + " " + money.currency().code();
        label.setText(text);
    }
}
