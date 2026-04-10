public class Main {
    public static void main(String[] args) {
//Task1
        System.out.println("Задание 1");
        for (int firstFriday = 7; firstFriday <= 31; firstFriday++) {
            if (firstFriday % 7 == 0) {
                System.out.println("Сегодня пятница, " + firstFriday + "-е число. Необходимо подготовить отчет");
            }
        }
        //Task2
        System.out.println("Задание 2.1");
        int start = 0;
        int distance = 42195;
        do {
            System.out.println("Держитесь! Осталось " + (distance - start) + " метров");
            start = start + 500;
        }
        while (start <= 42195);
        System.out.println("Задание 2.2");
        int distance2 = 42195;
        for (int i = 0; i <= 42195; i = i + 500) {
            System.out.println("Держитесь! Осталось " + (distance2 - i) + " метров");
        }
        //Task3
        System.out.println("Задание 3.1");
        int day = 0;
        int amount = 1000;
        while (amount > 0) {
            day++;
            System.out.println("Оплаченных дней - " + day);
            if (day % 5 == 0) {
                continue;
            }
            amount = amount - 100;
        }
        System.out.println("Задание 3.2");
        int day2 = 1;
        int amount2 = 1000;
        for (; amount2 > 0; day2++) {
            System.out.println("Оплаченных дней - " + day2);
            if (day2 % 5 == 0) {
                continue;
            }
            amount2 = amount2 - 100;
        }
        //Task4
        System.out.println("Задание 4");
        int month = 0;
        double total = 0;
        while (true) {
            month++;
            total = total + 15000;
            if (month % 6 == 0) {
                total = total + (total / 100) * 7;
            }
            System.out.println(String.format("%.2f", total) + " накоплено за " + month);
            if (total >= 12_000_000) {
                break;
            }
        }
        //Task5
        System.out.println("Задание 5");
        int charge = 20;
        int minute = 0;
        int overheats = 0;
        while (charge < 100 & overheats <= 3) {
            minute++;
            if (minute % 10 == 0) {
                overheats++;
                System.out.println("Перегрев! Текущий заряд " + charge + "%");
                minute++;
                continue;
            }
            charge = charge + 2;
            if (overheats == 3) {
                System.out.println("Зарядка прекращена. Текущий заряд: " + charge + "%");
                break;
            }

        }
        System.out.println("Время зарядки составило " + minute + " минуту");
    }
}