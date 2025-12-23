package implementations;

import interfaces.SomeInterface;

/**
 * Альтернативная реализация интерфейса SomeInterface.
 * Выводит символ "B" при вызове doSomething().
 */
public class OtherImpl implements SomeInterface {
    
    /**
     * Реализация метода из интерфейса SomeInterface.
     * Печатает "B" в консоль.
     */
    @Override
    public void doSomething() {
        System.out.println("B");
    }
}