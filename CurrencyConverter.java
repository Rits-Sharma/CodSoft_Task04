public class CurrencyConverter {
    public double convert(double amount, double exchangeRate) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount cannot be negative.");
        }
        
        return amount * exchangeRate;
    }
}