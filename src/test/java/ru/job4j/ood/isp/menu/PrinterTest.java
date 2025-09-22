package ru.job4j.ood.isp.menu;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
class PrinterTest {

    private static final ActionDelegate STUB = () -> { };
    private final ByteArrayOutputStream out = new ByteArrayOutputStream();
    private PrintStream oldOut;

    @BeforeEach
    void setUp() {
        oldOut = System.out;
        System.setOut(new PrintStream(out));
    }

    @AfterEach
    void tearDown() {
        System.setOut(oldOut);
    }

    private Menu buildMenu() {
        Menu menu = new SimpleMenu();
        menu.add(Menu.ROOT, "Сходить в магазин", STUB);
        menu.add(Menu.ROOT, "Покормить собаку", STUB);
        menu.add("Сходить в магазин", "Купить продукты", STUB);
        menu.add("Купить продукты", "Купить хлеб", STUB);
        menu.add("Купить продукты", "Купить молоко", STUB);
        return menu;
    }

    @Test
    void whenPrintThenIndentedOutput() {
        Menu menu = buildMenu();
        MenuPrinter printer = new Printer();

        printer.print(menu);

        String expected = String.join(System.lineSeparator(),
                "1. Сходить в магазин",
                "----1.1. Купить продукты",
                "--------1.1.1. Купить хлеб",
                "--------1.1.2. Купить молоко",
                "2. Покормить собаку",
                ""
        );
        assertThat(out.toString()).isEqualTo(expected);


    }
}