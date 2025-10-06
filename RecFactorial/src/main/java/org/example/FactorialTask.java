package org.example;

import java.util.concurrent.RecursiveTask;

public class FactorialTask extends RecursiveTask<Long> {
    private final long n;

    public FactorialTask(long n) {
        this.n = n;
    }

    @Override
    protected Long compute() {
        if (n <= 1) {
            return n;
        } else {
            FactorialTask leftTask = new FactorialTask(n - 1);
            leftTask.fork();
            long rightResult = n;
            long leftResult = leftTask.join();
            return leftResult * rightResult;
        }
    }
}
/**
 * Реализуйте класс FactorialTask, который расширяет RecursiveTask. Этот класс будет выполнять рекурсивное вычисление факториала числа.
 * В конструкторе FactorialTask передайте число n, факториал которого нужно вычислить.
 * В методе compute() разбейте задачу на подзадачи и используйте fork() для их асинхронного выполнения.
 * Используйте join() для получения результатов подзадач и комбинирования их для получения общего результата.
 * В основном методе создайте экземпляр FactorialTask с числом, для которого нужно вычислить факториал, и запустите его в ForkJoinPool.
 * Выведите результат вычисления факториала.
 */