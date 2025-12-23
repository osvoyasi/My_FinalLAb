package injector;

import annotation.AutoInjectable;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Properties;

/**
 * Класс для автоматического внедрения зависимостей.
 * Использует рефлексию для поиска полей с аннотацией @AutoInjectable
 * и файл properties для определения реализаций интерфейсов.
 */
public class Injector {
    
    /**
     * Коллекция для хранения соответствий интерфейс -> реализация.
     * Загружается из файла свойств.
     */
    private final Properties properties;
    
    /**
     * Конструктор инжектора.
     * @param propertiesFilePath путь к файлу конфигурации зависимостей
     * @throws IOException если файл не найден или недоступен
     */
    public Injector(String propertiesFilePath) throws IOException {
        properties = new Properties();
        try (FileInputStream fis = new FileInputStream(propertiesFilePath)) {
            properties.load(fis);
        }
    }
    
    /**
     * Метод для внедрения зависимостей в любой объект.
     * @param <T> тип объекта
     * @param object объект для инъекции зависимостей
     * @return тот же объект с заполненными зависимостями
     * @throws Exception если произошла ошибка при создании или внедрении
     */
    public <T> T inject(T object) throws Exception {
        Class<?> clazz = object.getClass();
        Field[] fields = clazz.getDeclaredFields();
        
        // Проходим по всем полям класса
        for (Field field : fields) {
            // Проверяем, есть ли у поля аннотация @AutoInjectable
            if (field.isAnnotationPresent(AutoInjectable.class)) {
                // Получаем тип поля (интерфейс)
                Class<?> fieldType = field.getType();
                String implementationClassName = properties.getProperty(fieldType.getName());
                
                // Проверяем, есть ли реализация в файле свойств
                if (implementationClassName == null || implementationClassName.isEmpty()) {
                    throw new RuntimeException(
                        "Реализация для интерфейса " + fieldType.getName() + 
                        " не найдена в файле конфигурации."
                    );
                }
                
                // Загружаем класс реализации и создаем его экземпляр
                Class<?> implementationClass = Class.forName(implementationClassName.trim());
                Object implementationInstance = implementationClass.getDeclaredConstructor().newInstance();
                
                // Делаем поле доступным для записи (даже если оно private)
                field.setAccessible(true);
                // Устанавливаем значение поля
                field.set(object, implementationInstance);
                
                // Информационное сообщение (можно закомментировать)
                System.out.println("[Injector] Внедрена зависимость: " + 
                    implementationClass.getSimpleName() + " в поле " + field.getName());
            }
        }
        
        System.out.println("[Injector] Все зависимости успешно внедрены в " + clazz.getSimpleName());
        return object;
    }
}