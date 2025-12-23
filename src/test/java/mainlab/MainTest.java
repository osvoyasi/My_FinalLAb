package mainlab;

import injector.Injector;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


//Тесты для проверки корректности работы Dependency Injection.

public class MainTest {
    
    @Test
    public void testDependencyInjection() throws Exception {
        // Подготовка (Arrange)
        String propertiesPath = "src/main/resources/injector.properties";
        Injector injector = new Injector(propertiesPath);
        SomeBean bean = new SomeBean();
        
        // Действие (Act)
        SomeBean injectedBean = injector.inject(bean); // Создаем новую переменную
        
        // Проверка (Assert)
        // Метод foo() должен выполниться без NullPointerException
        assertDoesNotThrow(() -> injectedBean.foo());
    }
    
    @Test
    public void testPropertiesFileExists() throws Exception {
        // Проверяем, что файл конфигурации доступен и корректно загружается
        String propertiesPath = "src/main/resources/injector.properties";
        
        // Если конструктор не выбросил исключение - файл существует и валиден
        assertDoesNotThrow(() -> {
            Injector injector = new Injector(propertiesPath);
            // Создаем bean внутри лямбды
            SomeBean bean = new SomeBean();
            SomeBean injectedBean = injector.inject(bean);
            // Проверяем, что метод выполняется
            injectedBean.foo();
        }, "Файл конфигурации должен существовать и быть валидным");
    }
}