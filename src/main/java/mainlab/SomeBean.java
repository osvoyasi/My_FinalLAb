package mainlab;

import annotation.AutoInjectable;
import interfaces.SomeInterface;
import interfaces.SomeOtherInterface;

/**
 * Тестовый класс, который использует внедренные зависимости.
 * Содержит два поля, помеченных аннотацией @AutoInjectable.
 */
public class SomeBean {
    
    /**
     * Первая зависимость - реализация SomeInterface.
     * Будет автоматически заполнена инжектором.
     */
    @AutoInjectable
    private SomeInterface field1;
    
    /**
     * Вторая зависимость - реализация SomeOtherInterface.
     * Будет автоматически заполнена инжектором.
     */
    @AutoInjectable
    private SomeOtherInterface field2;
    
    /**
     * Метод, который использует внедренные зависимости.
     * Вызывает методы field1 и field2.
     * Без инъекции зависимостей вызовет NullPointerException.
     */
    public void foo() {
        field1.doSomething();
        field2.doSomeOther();
    }
}