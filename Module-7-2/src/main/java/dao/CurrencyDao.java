package dao;

import model.Currency;
import java.sql.*;
import datasource.MariaDbConnection;
import java.util.*;

public class CurrencyDao {

    public List<Currency> getAllCurrency() {
        Connection conn = MariaDbConnection.getConnection();
        String sql = "SELECT abbreviation, name, rate_to_usd FROM currency";
        List<Currency> currencies = new ArrayList<Currency>();

        try {
            Statement s = conn.createStatement();
            ResultSet rs = s.executeQuery(sql);

            while (rs.next()) {
                String abbreviation = rs.getString(1);
                String name = rs.getString(2);
                double rate_to_usd = rs.getDouble(3);
                Currency emp = new Currency(name, abbreviation, rate_to_usd);
                currencies.add(emp);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return currencies;
    }

    public List<String> getShortNames() {
        Connection conn = MariaDbConnection.getConnection();
        String sql = "SELECT abbreviation FROM currency";
        List<String> shortNames = new ArrayList<String>();

        if (conn == null) {
            return shortNames;
        }

        try {
            Statement ps = conn.createStatement();
            ResultSet rs = ps.executeQuery(sql);

            while (rs.next()) {
                shortNames.add(rs.getString(1));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return shortNames;
        }

    public double getExchangeRate(String shortName) {
        Connection conn = MariaDbConnection.getConnection();
        String sql = "SELECT rate_to_usd FROM currency WHERE abbreviation=?";

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, shortName);
            ResultSet rs = ps.executeQuery();

            if (rs.next()){
                return rs.getDouble(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }
}
