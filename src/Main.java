import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Создаём инвентарь
        Map<String, Integer> inventory = new LinkedHashMap<>();

        // Создаём объект для ввода данных
        Scanner scanner = new Scanner(System.in);

        System.out.println("Добро пожаловать в Инвентарь приключенца!");

        // Главное меню
        while (true) {
            System.out.println("\nВыберите действие:");
            System.out.println("1 - Добавить новый предмет");
            System.out.println("2 - Изменить количество предметов");
            System.out.println("3 - Удалить предмет");
            System.out.println("4 - Найти предмет по названию");
            System.out.println("5 - Показать весь инвентарь");
            System.out.println("6 - Выход");

            System.out.print("Ваш выбор: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1":
                    System.out.print("Введите название предмета: ");
                    String itemName = scanner.nextLine().trim();

                    // Проверяем название
                    if (itemName.isEmpty()) {
                        System.out.println("Название предмета не может быть пустым!");
                        break;
                    }

                    System.out.print("Введите количество: ");
                    Integer quantity = readNumber(scanner);

                    // Проверяем количество
                    if (quantity == null || quantity <= 0) {
                        System.out.println("Количество должно быть положительным числом!");
                        break;
                    }

                    // Проверяем, существует ли предмет
                    if (inventory.containsKey(itemName)) {

                        System.out.println("Такой предмет уже есть в инвентаре!"); // отнять или прибавить
                        System.out.println("1 - Увеличить количество");
                        System.out.println("2 - Уменьшить количество");

                        System.out.print("Ваш выбор: ");
                        String action = scanner.nextLine().trim();

                        int currentQuantity = inventory.get(itemName);

                        if (action.equals("1")) {

                            inventory.put(itemName, currentQuantity + quantity);
                            System.out.println("Количество предмета увеличено.");

                        } else if (action.equals("2")) {

                            if (quantity > currentQuantity) {
                                System.out.println("Нельзя уменьшить количество больше имеющегося!");
                            } else if (quantity == currentQuantity) {
                                inventory.remove(itemName);
                                System.out.println("Количество стало равно нулю. Предмет удалён.");
                            } else {
                                inventory.put(itemName, currentQuantity - quantity);
                                System.out.println("Количество предмета уменьшено.");
                            }

                        } else {
                            System.out.println("Неверный выбор!");
                        }

                    } else {

                        // Добавляем новый предмет
                        inventory.put(itemName, quantity);
                        System.out.println("Предмет \"" + itemName + "\" успешно добавлен.");

                    }
                    break;

                case "2":
                    System.out.print("Введите название предмета: ");
                    String itemToChange = scanner.nextLine().trim();

                    if (itemToChange.isEmpty()) {
                        System.out.println("Название предмета не может быть пустым!");
                        break;
                    }

                    if (!inventory.containsKey(itemToChange)) {
                        System.out.println("Предмет не найден!");
                        break;
                    }

                    System.out.print("Введите новое количество: ");
                    Integer newQuantity = readNumber(scanner);

                    if (newQuantity == null || newQuantity < 0) {
                        System.out.println("Количество должно быть неотрицательным числом!");
                        break;
                    }

                    // Удаляем предмет, если количество равно нулю
                    if (newQuantity == 0) {
                        inventory.remove(itemToChange);
                        System.out.println("Предмет удалён из инвентаря.");
                    } else {
                        inventory.put(itemToChange, newQuantity);
                        System.out.println("Количество для \"" + itemToChange + "\" обновлено.");
                    }
                    break;

                case "3":
                    System.out.print("Введите название предмета для удаления: ");
                    String itemToRemove = scanner.nextLine().trim();

                    if (itemToRemove.isEmpty()) {
                        System.out.println("Название предмета не может быть пустым!");
                    } else if (inventory.remove(itemToRemove) != null) {
                        System.out.println("Предмет \"" + itemToRemove + "\" успешно удалён.");
                    } else {
                        System.out.println("Предмет не найден!");
                    }
                    break;

                case "4":
                    System.out.print("Введите название предмета: ");
                    String itemToFind = scanner.nextLine().trim();

                    if (itemToFind.isEmpty()) {
                        System.out.println("Название предмета не может быть пустым!");
                    } else if (inventory.containsKey(itemToFind)) {
                        System.out.println("Количество \"" + itemToFind + "\": "
                                + inventory.get(itemToFind));
                    } else {
                        System.out.println("Предмет не найден!");
                    }
                    break;

                case "5":
                    if (inventory.isEmpty()) {
                        System.out.println("Инвентарь пуст!");
                    } else {
                        System.out.println("Текущий инвентарь:");

                        // Выводим предметы в порядке добавления
                        for (Map.Entry<String, Integer> item : inventory.entrySet()) {
                            System.out.println(item.getKey() + " - " + item.getValue());
                        }
                    }
                    break;

                case "6":
                    System.out.println("Инвентарь приключенца закрыт.");
                    scanner.close();
                    return;

                default:
                    System.out.println("Неверный пункт меню! Выберите число от 1 до 6.");
                    break;
            }
        }
    }

    // Метод для безопасного считывания числа
    private static Integer readNumber(Scanner scanner) {
        String input = scanner.nextLine().trim();

        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}