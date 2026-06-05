/*
Task 4 : Currency Converter
Currency Selection: Allow the user to choose the base currency and the target currency.
Currency Rates: Fetch real-time exchange rates from a reliable API.
Amount Input: Take input from the user for the amount they want to convert.
Currency Conversion: Convert the input amount from the base currency to the target currency using the fetched exchange rate.
Display Result: Show the converted amount and the target currency symbol to the user
*/


import java.util.Scanner;
import java.util.Currency;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ExchangeRateService rateService = new ExchangeRateService();
        CurrencyConverter converter = new CurrencyConverter();

        System.out.println("REAL-TIME CURRENCY CONVERTER");

        try {
            System.out.print("Enter the base currency code (INR, EUR, JPY,...): ");
            String baseCode = scanner.next().trim().toUpperCase();
            String baseName = getCurrencyName(baseCode);
            String baseSymbol = getCurrencySymbol(baseCode);

            System.out.print("Enter the target currency code (USD, GBP, CAD,...): ");
            String targetCode = scanner.next().trim().toUpperCase();
            String targetName = getCurrencyName(targetCode);
            String targetSymbol = getCurrencySymbol(targetCode);

            System.out.print("Enter the amount to convert: ");
            while (!scanner.hasNextDouble()) {
                System.out.println("Invalid number. Please enter a valid amount:");
                scanner.next();
            }
            double amount = scanner.nextDouble();

            System.out.println("\nFetching real-time exchange rates...");

            double rate = rateService.getExchangeRate(baseCode, targetCode);
            double convertedAmount = converter.convert(amount, rate);

            System.out.println("---------------------------------------");
            System.out.printf("Exchange Rate: 1 %s (%s) = %.4f %s (%s)%n", 
                    baseCode, baseName, rate, targetCode, targetName);
            System.out.printf("Result: %s%,.2f  ->  %s%,.2f%n", 
                    baseSymbol, amount, targetSymbol, convertedAmount);
            
            System.out.println("---------------------------------------");

        } catch (IllegalArgumentException e) {
            System.out.println("Input Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error processing request: " + e.getMessage());
            System.out.println("Please check your internet connection or currency codes and try again.");
        } finally {
            scanner.close();
        }
    }

    private static String getCurrencyName(String currencyCode) {
        try {
            Currency currency = Currency.getInstance(currencyCode);
            return currency.getDisplayName();
        } catch (IllegalArgumentException e) {
            return "Unknown Currency";
        }
    }

    private static String getCurrencySymbol(String currencyCode) {
        try {
            Currency currency = Currency.getInstance(currencyCode);
            return currency.getSymbol();
        } catch (IllegalArgumentException e) {
            return currencyCode; 
        }
    }
}