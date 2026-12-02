package controller;

import dao.CurrencyDao;
import entity.Currency;
import java.util.List;

public class CurrencyController {

    private CurrencyDao dao = new CurrencyDao();

    public String[] getCurrencyShortName(){
        List<Currency> all = dao.findAll();
        String[] shortNames = new String[all.size()];
        for (int i = 0; i < all.size(); i++) {
            shortNames[i] = all.get(i).getShortName();
        }
        return shortNames;
    }

    public String convert(String amount, String fromShortName, String toShortName ){

        double fromRate = dao.getExchangeRate(fromShortName);
        double toRate = dao.getExchangeRate(toShortName);
        double amountConvert;

        try{
            amountConvert = Double.parseDouble(amount.trim());
        }catch (NumberFormatException e){
            return "Enter a valid amount";
        }

        if (amountConvert <= 0 ){
            return "Amount must be higher than 0";
        }

        if (fromRate < 0 || toRate < 0) {
            return "Database error: could not get the exchange rates";
        }

        double result = amountConvert * fromRate / toRate;
        return String.format("%.2f", result);
    }

    public String addCurrency(String shortName, String name, String rate) {
        if (shortName == null || shortName.trim().isEmpty()
                || name == null || name.trim().isEmpty()) {
            return "Please fill in all fields";
        }
        double rateValue;
        try {
            rateValue = Double.parseDouble(rate.trim());
        } catch (NumberFormatException e) {
            return "Enter a valid rate";
        }
        if (rateValue <= 0) {
            return "Rate must be higher than 0";
        }
        try {
            dao.persist(new Currency(name.trim(), shortName.trim().toUpperCase(), rateValue));
        } catch (Exception e) {
            e.printStackTrace();
            return "Database error: could not add the currency";
        }
        return "OK";
    }
}
