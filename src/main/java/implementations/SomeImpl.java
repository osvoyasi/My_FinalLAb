package implementations;

import interfaces.SomeInterface;

/**
 * Первая реализация интерфейса SomeInterface.
 * Выводит символ "A" при вызове doSomething().
 */
public class SomeImpl implements SomeInterface {
    
    /**
     * Реализация метода из интерфейса SomeInterface.
     * Печатает "A" в консоль.
     */
    @Override
    public void doSomething() {
        System.out.println("A");
    }
}