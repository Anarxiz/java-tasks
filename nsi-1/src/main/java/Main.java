import java.util.Scanner;

public class Main {
    private static final int MAX_SIZE = 100;
    private static final Task[] tasks = new Task[MAX_SIZE];
    private static int taskCount = 0;


    static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            initTestData();

            while (true) {
                showMenu();
                int choice = readInt(sc);

                switch (choice) {
                    case 0 -> {
                        System.out.println("Выход из программы.");
                        return;
                    }
                    case 1 -> addTask(sc);
                    case 2 -> showTasks();
                    case 3 -> deleteTask(sc);
                    case 4 -> completeTask(sc);
                    default -> System.out.println("Неверный ввод");
                }
                System.out.println();
            }
        }
    }

    private static void initTestData() {
        tasks[taskCount++] = new Task("Купить молоко");
        tasks[taskCount++] = new Task("Сделать домашку по Java");
        tasks[taskCount++] = new Task("Прочитать книгу");
        tasks[taskCount++] = new Task("Сходить в спортзал");
        tasks[taskCount++] = new Task("Погулять с собакой");

        tasks[1].complete();
        tasks[3].complete();
    }

    private static void showMenu() {
        System.out.println("Меню");
        System.out.println("1. Добавить задачу");
        System.out.println("2. Показать все задачи");
        System.out.println("3. Удалить задачу (по номеру)");
        System.out.println("4. Отметить задачу как выполненную");
        System.out.println("0. Выход\n");
        System.out.print("Выберите пункт меню: ");
    }

    private static void addTask(Scanner sc) {
        if (taskCount >= tasks.length) {
            System.out.println("Список задач переполнен");
            return;
        }

        System.out.println("Введите описание задачи:");
        String description = sc.nextLine();
        if (description.isBlank()){
            System.out.println("Некорректное описание");
            return;
        }

        tasks[taskCount] = new Task(description);
        taskCount++;

        System.out.println("Задача добавлена!");
    }

    private static void showTasks() {
        if (taskCount == 0) {
            System.out.println("Список задач пуст.");
            return;
        }

        for (int i = 0; i < taskCount; i++) {
            System.out.println((i + 1) + ". " + tasks[i]);
        }
    }

    private static void deleteTask(Scanner sc) {
        if (taskCount == 0) {
            System.out.println("Список задач пуст, удалять нечего.");
            return;
        }

        System.out.println("Введите номер удаляемой задачи");
        int id = readInt(sc);

        if (!isValidId(id)) {
            System.out.println("Задачи с таким номером не существует.");
            return;
        }

        // Без list сдвигаю все элементы влево сам
        int index = id - 1;
        Task removed = tasks[index];

        for (int i = index; i < taskCount - 1; i++) {
            tasks[i] = tasks[i + 1];
        }

        taskCount--;
        tasks[taskCount] = null;

        System.out.println("Удалена задача: " + removed.getDescription());
    }

    private static void completeTask(Scanner sc) {
        if (taskCount == 0) {
            System.out.println("Список задач пуст.");
            return;
        }

        System.out.println("Введите номер выполненной задачи:");
        int id = readInt(sc);

        if (!isValidId(id)) {
            System.out.println("Задачи с таким номером не существует.");
            return;
        }

        Task task = tasks[id - 1];
        try {
            task.complete();
            System.out.println("Задача выполнена: " + task.getDescription());
        } catch (IllegalStateException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }


    private static boolean isValidId(int id) {
        return id >= 1 && id <= taskCount;
    }

    private static int readInt(Scanner sc) {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
