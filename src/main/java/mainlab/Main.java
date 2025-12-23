package mainlab;

import injector.Injector;

/**
 * Главный класс для демонстрации работы Dependency Injection.
 */
public class Main {
    /**
     * Точка входа в программу.
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        try {
            System.out.println("=== Лабораторная работа: Dependency Injection через рефлексию ===\n");
            
            // Путь к файлу конфигурации зависимостей
            String propertiesPath = "src/main/resources/injector.properties";
            
            // Создаем инжектор с загрузкой конфигурации
            Injector injector = new Injector(propertiesPath);
            
            // Создаем экземпляр SomeBean
            SomeBean someBean = new SomeBean();
            
            System.out.println("--- Внедрение зависимостей ---");
            // Внедряем зависимости в объект
            someBean = injector.inject(someBean);
            
            System.out.println("\n--- Выполнение метода foo() ---");
            // Вызываем метод, который использует зависимости
            someBean.foo(); // Ожидаемый вывод: "A" и "C" на отдельных строках
            
            System.out.println("\n=== Программа успешно завершена ===");
            
        } catch (Exception e) {
            System.err.println("Ошибка во время выполнения программы:");
            e.printStackTrace();
        }
    }
}