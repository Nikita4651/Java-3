public class Main {
    public static void main(String[] args) {
        // Переменные для хранения входных данных
        int currentBalance = 100;  // Начальная сумма на счету клиента (в рублях)
        int replenishmentAmount = 2357;  // Сумма пополнения счёта (в рублях)

        // Параметры программы
        int bonusThreshold = 1000;  // Порог для начисления бонусов (в рублях)
        int rublesPerBonus = 100;   // Количество рублей, за которые начисляется 1 бонусный рубль
        int bonusRate = 1;         // Размер бонуса за каждые полные 100 рублей (в рублях)

        // Переменные для результатов расчёта
        int bonusRubles = 0;       // Количество бонусных рублей
        int finalBalance = 0;      // Итоговая сумма на счету

        // Проверка, превысила ли сумма пополнения порог для начисления бонусов
        if (replenishmentAmount > bonusThreshold) {
            // Расчёт количества бонусных рублей: делим сумму пополнения на 100 и умножаем на ставку бонуса
            // Целочисленное деление автоматически учитывает только полные сотни
            bonusRubles = (replenishmentAmount / rublesPerBonus) * bonusRate;
        } else {
            // Если сумма пополнения не превышает порог, бонус равен 0
            bonusRubles = 0;
        }

        // Расчёт итоговой суммы на счету: начальный баланс + пополнение + бонус
        finalBalance = currentBalance + replenishmentAmount + bonusRubles;

        // Вывод результатов на экран
        System.out.println("Начальная сумма на счету: " + currentBalance + " руб.");
        System.out.println("Сумма пополнения: " + replenishmentAmount + " руб.");
        System.out.println("Начисленные бонусные рубли: " + bonusRubles + " руб.");
        System.out.println("Итоговая сумма на счету: " + finalBalance + " руб.");
    }
}
