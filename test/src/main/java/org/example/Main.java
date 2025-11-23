package org.example;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main {
    private ArrayList soveti;
    private Random random;
    private Scanner scanner;

    public Main() {
        soveti = new ArrayList();
        random = new Random();
        scanner = new Scanner(System.in);
        dobavitStartovyeSoveti();
    }

    // Функция 1: Добавление начальных советов
    public void dobavitStartovyeSoveti() {
        soveti.add("Выпейте стакан воды");
        soveti.add("Сделайте перерыв 10 минут");
        soveti.add("Позвоните близкому человеку");
        soveti.add("Прогуляйтесь на свежем воздухе");
        soveti.add("Прочитайте несколько страниц книги");
    }

    // Функция 2: Получение случайного совета
    public String poluchitSluchainiySovet() {
        if (soveti.isEmpty()) {
            return "Список советов пуст!";
        }
        int index = random.nextInt(soveti.size());
        return (String)soveti.get(index);
    }

    // Функция 3: Добавление нового совета
    public boolean dobavitNoviySovet(String noviySovet) {
        if (noviySovet != null && !noviySovet.trim().isEmpty()) {
            soveti.add(noviySovet.trim());
            return true;
        }
        return false;
    }

    // Функция 4: Показать все советы
    public void pokazatVseSoveti() {
        if (soveti.isEmpty()) {
            System.out.println("Список советов пуст!");
            return;
        }

        System.out.println("Все советы (" + soveti.size() + "):");
        for (int i = 0; i < soveti.size(); i++) {
            System.out.println((i + 1) + ". " + soveti.get(i));
        }
    }

    // Функция 5: Удаление совета по номеру
    public boolean udalitSovet(int nomerSoveta) {
        if (nomerSoveta >= 1 && nomerSoveta <= soveti.size()) {
            soveti.remove(nomerSoveta - 1);
            return true;
        }
        return false;
    }

    // Функция 6: Получение количества советов
    public int poluchitKolichestvoSovetov() {
        return soveti.size();
    }

    // Функция 7: Поиск советов по слову
    public void naitiSovetiPoSlovu(String slovo) {
        if (slovo == null || slovo.trim().isEmpty()) {
            System.out.println("Введите слово для поиска!");
            return;
        }

        ArrayList naydennyeSoveti = new ArrayList();
        String slovoDlyaPoiska = slovo.toLowerCase();

        for (int i = 0; i < soveti.size(); i++) {
            String sovet = (String)soveti.get(i);
            if (sovet.toLowerCase().contains(slovoDlyaPoiska)) {
                naydennyeSoveti.add(sovet);
            }
        }

        if (naydennyeSoveti.isEmpty()) {
            System.out.println("Советы по запросу '" + slovo + "' не найдены!");
        } else {
            System.out.println("Найдено советов: " + naydennyeSoveti.size());
            for (int i = 0; i < naydennyeSoveti.size(); i++) {
                System.out.println((i + 1) + ". " + naydennyeSoveti.get(i));
            }
        }
    }

    // Функция 8: Очистка всех советов
    public void ochistitVseSoveti() {
        soveti.clear();
    }

    // Запуск консольного интерфейса
    public void zapustitPrilozhenie() {
        System.out.println("ПРИЛОЖЕНИЕ 'СОВЕТ НА ДЕНЬ'");

        while (true) {
            pokazatMenu();
            String vibor = scanner.nextLine();

            if (vibor.equals("1")) {
                System.out.println("Ваш совет: " + poluchitSluchainiySovet());
            } else if (vibor.equals("2")) {
                System.out.print("Введите новый совет: ");
                String noviySovet = scanner.nextLine();
                if (dobavitNoviySovet(noviySovet)) {
                    System.out.println("Совет добавлен!");
                } else {
                    System.out.println("Ошибка: совет не может быть пустым!");
                }
            } else if (vibor.equals("3")) {
                pokazatVseSoveti();
            } else if (vibor.equals("4")) {
                System.out.print("Введите номер совета для удаления: ");
                try {
                    int nomer = Integer.parseInt(scanner.nextLine());
                    if (udalitSovet(nomer)) {
                        System.out.println("Совет удален!");
                    } else {
                        System.out.println("Неверный номер совета!");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Ошибка: введите число!");
                }
            } else if (vibor.equals("5")) {
                System.out.print("Введите слово для поиска: ");
                String slovo = scanner.nextLine();
                naitiSovetiPoSlovu(slovo);
            } else if (vibor.equals("6")) {
                System.out.println("Количество советов: " + poluchitKolichestvoSovetov());
            } else if (vibor.equals("7")) {
                ochistitVseSoveti();
                System.out.println("Все советы удалены!"); // Оставили только в интерфейсе
            } else if (vibor.equals("0")) {
                System.out.println("До свидания!");
                scanner.close();
                break;
            } else {
                System.out.println("Неверный выбор! Попробуйте снова.");
            }
            System.out.println();
        }
    }

    // Показать меню
    private void pokazatMenu() {
        System.out.println("МЕНЮ:");
        System.out.println("1. Получить случайный совет");
        System.out.println("2. Добавить новый совет");
        System.out.println("3. Показать все советы");
        System.out.println("4. Удалить совет");
        System.out.println("5. Найти совет по ключевому слову");
        System.out.println("6. Показать количество советов");
        System.out.println("7. Очистить все советы");
        System.out.println("0. Выход");
        System.out.print("Выберите действие: ");
    }

    // Главный метод
    public static void main(String[] args) {
        Main prilozhenie = new Main();
        prilozhenie.zapustitPrilozhenie();
    }
}