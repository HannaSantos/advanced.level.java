package org.example;

public class Main {
    static void main() {

        Thread thread = new Thread(new Runnable() {
            @Override
            public void run(){
                System.out.println("Hello thread Um!");

                //a excecoes pode ser lancada, porem nao impede de ser imprimido
                throw new RuntimeException("Excecao da thread");
            }
        });

        Thread thread2 = new Thread(new Runnable() {
            @Override
            public void run(){
                System.out.println("Hello thread Dois!");

                //a excecoes pode ser lancada, porem nao impede de ser imprimido
                throw new RuntimeException("Excecao da thread");
            }
        });

        // Setar com prioridade, porem nao temos controle com o SO
        thread.setPriority(Thread.MAX_PRIORITY);

        thread.start();
        thread2.start();

        //Toda vez que uma exceção não capturada, unchecked exception, é lançada no Java, ela para a interrompe a execução da thread onde ela foi lançada
        thread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler(){
            @Override
            public void uncaughtException(Thread t, Throwable e) {
                System.out.println("critical error occurred");
            }
        });

        System.out.println("Hello world!");
    }
}
