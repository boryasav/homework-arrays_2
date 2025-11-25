public class Main {
    public static void main(String[] args) {
        // Task 1
        System.out.println("Task 1");

        int[] amountCosts = {5500, 78923, 2001, 67390, 10100};
        int sum = 0;
        for (int cost : amountCosts) {
            sum += cost;
        }
        System.out.printf("Сумма затрат за месяц составила %d рублей", sum);


        // Task 2
        System.out.println("\nTask 2");

        int[] weekCost = {5500, 7892, 2001, 6739, 1010};
        int minWeekCost = weekCost[0], maxWeekCost = weekCost[0];
        for (int cost : weekCost) {
            if (cost < minWeekCost) {
                minWeekCost = cost;
            }
            else if (cost > maxWeekCost) {
                maxWeekCost = cost;
            }
        }
        System.out.printf("Минимальная сумма трат за неделю составила %d рублей. Максимальная сумма трат за неделю составила %d рублей", minWeekCost, maxWeekCost);


        // Task 3
        System.out.println("\nTask 3");

        int[] monthlyExpenses = {12345, 9038, 2740, 3861, 5300};
        int sumMonthlyExpenses = 0;
        for (int expense : monthlyExpenses) {
            sumMonthlyExpenses += expense;
        }
        double averageMonthlyExpenses = (double) sumMonthlyExpenses / monthlyExpenses.length;
        System.out.printf("Средняя сумма трат за месяц составила %f рублей", averageMonthlyExpenses);


        // Task 4
        System.out.println("\nTask 4");

        char[] reverseFullName = { 'n', 'a', 'v', 'I', ' ', 'v', 'o', 'n', 'a', 'v', 'I'};

        for (int i = 0; i < (reverseFullName.length / 2); i++) {
            char temp = reverseFullName[i];
            reverseFullName[i] = reverseFullName[reverseFullName.length - 1 - i];
            reverseFullName[reverseFullName.length - 1 - i] = temp;
        }
        System.out.println(reverseFullName);
    }
}