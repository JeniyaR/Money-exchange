import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


// 1. Ввод суммы
// 2. Выбор варианта доллар/евро
// 3. Посчитать итоговое значение (Суммы + курс доллар/евро)
// 4. Сохранить где-то в приложении курс доллара и евро

        start();
    }

    // 1) Ввод суммы

        static void start () {
            System.out.println("Введите вашу сумму ");
            Scanner scanner = new Scanner(System.in);
            int valueSum = scanner.nextInt();


    // 2) Выбор варианта доллар/евро
            System.out.println("Выберите нужную валюту");
            System.out.println("1. USD");
            System.out.println("2. EUR");
            int choiceType = scanner.nextByte();

            String result = convertCurrency(valueSum, choiceType);
            int dotIndex = result.indexOf(".");
            String finalyResult = result.substring(0, dotIndex + 2);
            System.out.println("По текущему курсу сумма составит: " + finalyResult);

            start();

        }

    // 3. Посчитать итоговое значение (сумма с клавиатуры * курс доллар/евро)
            static String convertCurrency (int valueSum, int choiceType) {
            double rubToUsd = 0.12 ;
            double rubToEur = 0.11;

            switch (choiceType) {
                case 1:
                  double usdResult = valueSum * rubToUsd;
                  return String.valueOf(usdResult);

                case 2:
                  double eurResult = valueSum * rubToEur;
                return String.valueOf(eurResult);


            }
            return "0";  // Для того чтобы приложение не отработало неправильно при вводе некорректных значений (-1)

            }

}
