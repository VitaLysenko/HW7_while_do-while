//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("task 1");

        int firstFriday = 2;
        for (int day = firstFriday; day <= 31; day += 7) {
            System.out.println("Сегодня пятница " + day + " число");
        }

        System.out.println("task 2.1");

        int distance = 42195;
        do {
            System.out.println("Держитесь! Осталось " + distance + " метров");
            distance = distance - 500;
        } while (distance > 0);

        System.out.println("task 2.2");

        distance = 42195;
        for (; distance > 0; distance = distance - 500) {
            System.out.println("Держитесь! Осталось " + distance + " метров");
        }

        System.out.println("task 3.1 скорее всего неправильное");

        int saveMoney = 5000;
        int day = 1;
        while (saveMoney > 0) {
            day++;
            if (day % 5 == 0) {
                continue;
            }
            saveMoney = saveMoney - 100;
        }
        System.out.println("Количество дней равно - " + day);

        System.out.println("task 3.2 - не работает, исправить");

        saveMoney = 5000;
        day = 1;
        for (; saveMoney > 0;) {
            if (day % 5 == 0)
                continue;
            day++;
            saveMoney = saveMoney - 100;
            System.out.println("Количество дней равно - " + day);
        }

        System.out.println("task 4");

        int month = 0;
        int total = 0;
        while (true) {
            total = total + 15000;
            month++;
            if (month % 6 == 0) {
                double percent = total * 0.007;
                total += percent;
            }
            System.out.println("Месяц " + month + ", сумма накоплений - " + total + " рублей");
            if (total >= 12000000) {
                System.out.println("Сдело делано");
                break;
            }
        }

        System.out.println("task 5");

        int charge = 20;
        int minute = 0;
        int overheats = 0;
        while (charge < 100 && overheats <= 3) {

            minute++;

            if (minute % 10 == 0 && minute > 0) {
                overheats++;
                System.out.println("Телефончик слишком горячий, ждем 2 минутки");
                minute += 2;
                continue;
            }
            charge += 2;
            if (charge == 100) {
                System.out.println("Время зарядки составило: " + minute + " минут");
            }
            if (overheats >= 3) {
                System.out.println("Зарядка прекращена. Текущий заряд: " + charge + "%. " + "Время зарядки составило " + minute + " минут");
                break;
            }
        }



    }
}