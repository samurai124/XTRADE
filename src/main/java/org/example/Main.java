package org.example;

import org.jline.reader.LineReader;
import org.jline.reader.LineReaderBuilder;
import org.jline.terminal.Terminal;
import org.jline.terminal.TerminalBuilder;
import services.TradingPlatform;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Main {

    private static volatile int a = 0;
    private static LineReader reader;

    public static void main(String[] args) throws Exception {
         TradingPlatform t = new TradingPlatform();
         t.appInterface();


//        Terminal terminal = TerminalBuilder.builder()
//                .system(true)
//                .build();
//
//        reader = LineReaderBuilder.builder()
//                .terminal(terminal)
//                .build();
//
//        startUpdater();
//        communicateWithUser();
//    }
//
//    public static void startUpdater() {
//        ScheduledExecutorService scheduler =
//                Executors.newSingleThreadScheduledExecutor();
//
//        scheduler.scheduleAtFixedRate(() -> {
//            reader.printAbove("Updated a: " + ++a);
//        }, 0, 5, TimeUnit.SECONDS);
//    }
//
//    public static void communicateWithUser() {
//        while (true) {
//            String input = reader.readLine("Enter something (or 'exit' to quit): ");
//
//            if (input.equalsIgnoreCase("exit")) {
//                System.exit(0);
//            }
//
//            reader.printAbove("You entered: " + input + " (a = " + a + ")");
//        }
    }
}
