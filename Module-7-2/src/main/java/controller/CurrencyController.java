package controller;
import model.Currency;
import dao.CurrencyDao;
import java.util.List;

public class CurrencyController {

    private CurrencyDao dao = new CurrencyDao();

    public String[] getCurrencyShortName(){
        List<String> abbreviations = dao.getShortNames();
        return abbreviations.toArray(new String[0]);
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
}
