package implementations;

import interfaces.SomeOtherInterface;

/**
 * Реализация интерфейса SomeOtherInterface.
 * Выводит символ "C" при вызове doSomeOther().
 */
public class SODoer implements SomeOtherInterface {
    
    /**
     * Реализация метода из интерфейса SomeOtherInterface.
     * Печатает "C" в консоль.
     */
    @Override
    public void doSomeOther() {
        System.out.println("C");
    }
}