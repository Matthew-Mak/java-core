package lessons.lesson02.homework;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int choice;

        System.out.println("|| КВЕСТ ИГРА «ТЕНЬ НАД ОЗЕРОМ» ||");
        System.out.println();

        System.out.println("Сцена 1: Пробуждение");
        System.out.println("------------------------------------------------------");
        System.out.println("Ты приходишь в себя на холодном песке у берега озера.");
        System.out.println("Вокруг — туман, ночь, ни души. Телефон в кармане почти разряжен (1%).");
        System.out.println("В другом кармане — спичка и клочок бумаги с надписью:");
        System.out.println("\"Не доверяй голосам. Иди к северу.\"");
        System.out.println();
        System.out.println("Что ты будешь делать?");
        System.out.println("1. Пойти на восток, туда, где в тумане мерцает свет.");
        System.out.println("2. Пойти на север, как советует записка.");
        System.out.println("3. Остаться у озера, может, кто-то придёт.");
        System.out.print("\nВаш выбор (1-3): ");

        choice = scanner.nextInt();
        System.out.println();

        // Первая сцена
        if (choice == 1) {
            // Сцена 2A: Восточный свет
            System.out.println("Сцена 2A: Восточный свет");
            System.out.println("------------------------------------------------------");
            System.out.println("Ты идёшь на свет и находишь старую электростанцию.");
            System.out.println("Внезапно загорается прожектор.");
            System.out.println("Голос в громкоговорителе: «Стоять. Идентификация...»");
            System.out.println("Ты ничего не понимаешь.");
            System.out.println();
            System.out.println("Что ты будешь делать?");
            System.out.println("1. Ответить: «Я человек, я потерялся!»");
            System.out.println("2. Убежать назад в лес.");
            System.out.print("\nВаш выбор (1-2): ");

            choice = scanner.nextInt();
            System.out.println();

            if (choice == 1) {
                // Сцена 3A: Попытка общения
                System.out.println("Сцена 3A: Попытка общения");
                System.out.println("------------------------------------------------------");
                System.out.println("Ты кричишь, но свет слепит тебя.");
                System.out.println("Из темноты появляется фигура в противогазе.");
                System.out.println("Вас усыпляют. Очнулся ты уже в лаборатории.");
                System.out.println("Ты стал частью эксперимента.");
                System.out.println();
                System.out.println("|| КОНЦОВКА: НЕУДАЧА ||");
            } else if (choice == 2) {
                // Сцена 3B: Побег
                System.out.println("Сцена 3B: Побег");
                System.out.println("------------------------------------------------------");
                System.out.println("Ты бежишь, но спотыкаешься. Прожектор гаснет.");
                System.out.println("Что-то двигается в кустах.");
                System.out.println("Ты исчез без следа.");
                System.out.println();
                System.out.println("|| КОНЦОВКА: НЕУДАЧА ||");
            } else {
                System.out.println("Неверный выбор. Игра окончена.");
            }

        } else if (choice == 2) {
            // Сцена 2B: Северный путь
            System.out.println("Сцена 2B: Северный путь");
            System.out.println("------------------------------------------------------");
            System.out.println("Ты следуешь на север и находишь заброшенную деревню.");
            System.out.println("Дома пусты, но в одном — следы костра и дневник.");
            System.out.println("\"Озеро просыпается в полнолуние. Не верь голосам.");
            System.out.println("Прячься до рассвета.\"");
            System.out.println();
            System.out.println("Что ты будешь делать?");
            System.out.println("1. Остаться в доме до рассвета.");
            System.out.println("2. Выйти и идти дальше в туман.");
            System.out.print("\nВаш выбор (1-2): ");

            choice = scanner.nextInt();
            System.out.println();

            if (choice == 1) {
                // Сцена 3C: Ожидание
                System.out.println("Сцена 3C: Ожидание");
                System.out.println("------------------------------------------------------");
                System.out.println("Ты сидишь у костра. Проходят часы.");
                System.out.println("На рассвете из тумана выходит группа людей — выжившие.");
                System.out.println("Они помогают тебе выбраться.");
                System.out.println();
                System.out.println("|| КОНЦОВКА: ПОБЕДА ||");
                System.out.println("Спасение, эвакуация");
            } else if (choice == 2) {
                // Сцена 3D: Поиски
                System.out.println("Сцена 3D: Поиски");
                System.out.println("------------------------------------------------------");
                System.out.println("Ты блуждаешь в тумане и выходишь к маяку.");
                System.out.println("Там — старая рация. Связь удаётся установить.");
                System.out.println("На следующий день — эвакуация.");
                System.out.println();
                System.out.println("|| КОНЦОВКА: ПОБЕДА ||");
                System.out.println("Спасение, эвакуация");
            } else {
                System.out.println("Неверный выбор. Игра окончена.");
            }

        } else if (choice == 3) {
            // Сцена 2C: Ожидание у озера
            System.out.println("Сцена 2C: Ожидание у озера");
            System.out.println("------------------------------------------------------");
            System.out.println("Ты остаёшься на месте. Из тумана слышишь детский голос:");
            System.out.println("«Помоги мне… пожалуйста…»");
            System.out.println("Тебя охватывает страх.");
            System.out.println();
            System.out.println("Что ты будешь делать?");
            System.out.println("1. Пойти на голос.");
            System.out.println("2. Убежать прочь в лес.");
            System.out.print("\nВаш выбор(1-2): ");

            choice = scanner.nextInt();
            System.out.println();

            if (choice == 1) {
                // Сцена 3E: Девочка
                System.out.println("Сцена 3E: Девочка");
                System.out.println("------------------------------------------------------");
                System.out.println("Ты идёшь на голос и видишь девочку в белом.");
                System.out.println("Она улыбается и исчезает в воде.");
                System.out.println("Вокруг тебя — тени. Ты не можешь двигаться.");
                System.out.println();
                System.out.println("|| КОНЦОВКА: ПРОКЛЯТИЕ ОЗЕРА ||");
                System.out.println("Попал под влияние озера");
            } else if (choice == 2) {
                // Сцена 3F: Побег в лес
                System.out.println("Сцена 3F: Побег в лес");
                System.out.println("------------------------------------------------------");
                System.out.println("Ты бежишь прочь. Натыкаешься на подземный люк.");
                System.out.println("Внутри — бункер. Там — доказательства эксперимента:");
                System.out.println("мониторы, карты, журналы.");
                System.out.println();
                System.out.println("Что ты будешь делать?");
                System.out.println("1. Разрушить центр управления.");
                System.out.println("2. Присоединиться к проекту.");
                System.out.print("\nВаш выбор(1-2): ");

                choice = scanner.nextInt();
                System.out.println();

                if (choice == 1) {
                    // Сцена 4A: Разрушение
                    System.out.println("Сцена 4A: Разрушение");
                    System.out.println("------------------------------------------------------");
                    System.out.println("Ты активируешь самоуничтожение.");
                    System.out.println("Озеро начинает светиться. Тьма уходит.");
                    System.out.println("Ты спас мир… но погиб.");
                    System.out.println();
                    System.out.println("|| КОНЦОВКА: ГЕРОЙ ||");
                    System.out.println("Спас мир, но погиб");
                } else if (choice == 2) {
                    // Сцена 4B: Присоединение
                    System.out.println("Сцена 4B: Присоединение");
                    System.out.println("------------------------------------------------------");
                    System.out.println("Ты входишь в проект. Тебе дают новое имя.");
                    System.out.println("Ты становишься частью того, что раньше преследовало тебя.");
                    System.out.println();
                    System.out.println("|| КОНЦОВКА: ТАЙНЫЙ УЧАСТНИК ||");
                    System.out.println("Стал частью эксперимента");
                } else {
                    System.out.println("Неверный выбор. Игра окончена.");
                }
            } else {
                System.out.println("Неверный выбор. Игра окончена.");
            }

        } else {
            // В случае если выбор цифры неверный.
            System.out.println("Неверный выбор. Игра окончена.");
        }

        scanner.close();

        System.out.println();
        System.out.println("Спасибо за игру!");
    }
}