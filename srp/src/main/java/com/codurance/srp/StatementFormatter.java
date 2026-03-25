package com.codurance.srp;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.MessageFormat;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class StatementFormatter {
    private static final String DATE_FORMAT = "dd/MM/yyyy";
    private static final String AMOUNT_FORMAT = "#.00";

    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern(DATE_FORMAT);
    private final DecimalFormat decimalFormat = new DecimalFormat(
            AMOUNT_FORMAT, DecimalFormatSymbols.getInstance(Locale.UK));

    public String format(Transaction transaction, int balance) {
        return MessageFormat.format("{0} | {1} | {2}",
                dateFormatter.format(transaction.date()),
                decimalFormat.format(transaction.amount()),
                decimalFormat.format(balance));
    }
}