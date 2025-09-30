package currency;

import java.util.Scanner;

public class CurrencyConverter {
    private static final double USD_TO_EUR = 0.95;
    private static final double USD_TO_RUB = 96.0;
    private static final double USD_TO_GBP = 0.82;
    private static final double USD_TO_JPY = 149.0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите сумму в USD: ");
        double usd = scanner.nextDouble();

        double eur = usd * USD_TO_EUR;
        double rub = usd * USD_TO_RUB;
        double gbp = usd * USD_TO_GBP;
        double jpy = usd * USD_TO_JPY;

        System.out.println(usd + " USD = " + eur + " EUR");
        System.out.println(usd + " USD = " + rub + " RUB");
        System.out.println(usd + " USD = " + gbp + " GBP");
        System.out.println(usd + " USD = " + jpy + " JPY");
    }
}