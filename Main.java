import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        File inputFile = new File("tasks/input2.txt");
        File outputFile = new File("tasks/output2.txt");

        try (Scanner in = new Scanner(inputFile);
             PrintWriter out = new PrintWriter(outputFile)) {

            double totalIncome = 0;
            double totalOutcome = 0;
            int skipped = 0;
            int num = 0;

            while (in.hasNextLine()) {
                String line = in.nextLine();
                if (line.isEmpty()) {
                    break;
                }
                num++;

                String lower = line.toLowerCase();

                // 1. Тип операции
                String type = "UNKNOWN";
                if (lower.contains("received") || lower.contains("salary") || lower.contains("bonus") || line.contains("+")) {
                    type = "INCOME";
                } else if (lower.contains("paid") || lower.contains("spent") || lower.contains("bought") || line.contains("-")) {
                    type = "EXPENSE";
                }

                // 2. Валюта и курс к KGS
                String currency = "???";
                double rate = 0;
                if (lower.contains("usd") || line.contains("$")) {
                    currency = "USD";
                    rate = 87.0;
                } else if (lower.contains("eur") || line.contains("€")) {
                    currency = "EUR";
                    rate = 95.0;
                } else if (lower.contains("rub") || line.contains("₽")) {
                    currency = "RUB";
                    rate = 0.95;
                } else if (lower.contains("kgs") || lower.contains("som") || lower.contains("сом") || lower.contains("с.") || lower.contains(" с")) {
                    currency = "KGS";
                    rate = 1.0;
                }

                // 3. Сумма
                String numText = "";
                for (int i = 0; i < line.length(); i++) {
                    char c = line.charAt(i);
                    if (Character.isDigit(c) || c == '.') {
                        numText = numText + c;
                    } else if (!numText.isEmpty()) {
                        break;
                    }
                }
                boolean hasAmount = !numText.isEmpty();
                double amount = hasAmount ? Double.parseDouble(numText) : 0;

                // 4. Предупреждения
                String warning = "";
                if (!hasAmount) {
                    warning += " [No amount]";
                }
                if (currency.equals("???")) {
                    warning += " [No currency]";
                }
                if (type.equals("UNKNOWN")) {
                    warning += " [No type]";
                }

                // 5. Итоги и запись в файл
                if (hasAmount && !currency.equals("???") && !type.equals("UNKNOWN")) {
                    double kgs = amount * rate;
                    if (type.equals("INCOME")) {
                        totalIncome += kgs;
                    } else {
                        totalOutcome += kgs;
                    }
                    out.println(num + ". [" + type + "] | Amount: " + amount + " " + currency + " (" + kgs + " KGS)");
                } else {
                    skipped++;
                    out.printf("%d. [%s] | Amount: %.2f %s (INVALID)%s%n",
                            num, type, amount, currency, warning);
                }
            }

            out.println();
            out.println("Чек (Cом) ");
            out.printf("Прибыль:  %.2f KGS%n", totalIncome);
            out.printf("Минуса: %.2f KGS%n", totalOutcome);
            out.printf("Остаток:  %+.2f KGS%n", totalIncome - totalOutcome);
            out.println("Пропущенный элементы :" + skipped);

            System.out.println("Готово! Результат сохранён в output2.txt");

        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден! Проверь, что input1.txt лежит в корне проекта.");
        }
    }
}
