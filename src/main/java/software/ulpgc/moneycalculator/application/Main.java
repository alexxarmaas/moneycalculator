package software.ulpgc.moneycalculator.application;

import software.ulpgc.moneycalculator.model.Currency;
import software.ulpgc.moneycalculator.ui.MoneyCalculatorFrame;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        List<Currency> currencies = new WebService.CurrencyLoader().loadAll();
        if (currencies.size() < 2) {
            System.err.println("Could not load currencies. Check your internet connection and API key.");
            return;
        }

        MoneyCalculatorFrame.launch(currencies, new WebService.ExchangeRateLoader());
    }
}
