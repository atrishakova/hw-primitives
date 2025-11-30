import java.util.Scanner;
import static ru.netology.services.TaxClass.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Здравствуйте!");

        int earnings = 0;    // доходы
        int spendings = 0;   // расходы

        while (true) {
            System.out.println("Выберите операцию и введите её номер:\n1. Добавить новый доход\n2. Добавить новый расход\n3. Выбрать систему налогообложения");

            String input = scanner.nextLine();

            if("end".equals(input)) {
                break;
            }

            int operation = Integer.parseInt(input);

            switch (operation) {
                case 1:
                    System.out.println("Введите сумму дохода:");

                    String earningsStr = scanner.nextLine();
                    int earningsInt = Integer.parseInt(earningsStr);

                    earnings += earningsInt;
                    break;
                case 2:
                    System.out.println("Введите сумму расхода:");

                    String spendingsStr = scanner.nextLine();
                    int spendingsInt = Integer.parseInt(spendingsStr);

                    spendings += spendingsInt;
                    break;
                case 3:
                    int taxWithoutSpendings = taxWithoutSpendings(earnings);
                    int taxEarningsMinusSpendings = taxEarningsMinusSpendings(earnings, spendings);


                    if (taxWithoutSpendings < taxEarningsMinusSpendings) {
                        System.out.println("Мы советуем вам УСН доходы");
                        System.out.println("Ваш налог составит: " + taxWithoutSpendings + " рублей");
                        System.out.println("Налог на другой системе: " + taxEarningsMinusSpendings + " рублей");
                        System.out.println("Экономия: " + (taxEarningsMinusSpendings - taxWithoutSpendings) + " рублей");
                    } else if (taxWithoutSpendings > taxEarningsMinusSpendings) {
                        System.out.println("Мы советуем вам УСН доходы минус расходы");
                        System.out.println("Ваш налог составит: " + taxEarningsMinusSpendings + " рублей");
                        System.out.println("Налог на другой системе: " + taxWithoutSpendings + " рублей");
                        System.out.println("Экономия: " + (taxWithoutSpendings - taxEarningsMinusSpendings) + " рублей");
                    } else {
                        System.out.println("Вам подходят обе УСН");
                        System.out.println("Ваш налог составит: " + taxEarningsMinusSpendings + " рублей");
                    }

                    return;
                default:
                    System.out.println("Такой операции нет");
            }
        }

        System.out.println("Программа завершена!");
        scanner.close();
    }
}
