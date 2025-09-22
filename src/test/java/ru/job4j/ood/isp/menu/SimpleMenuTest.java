package ru.job4j.ood.isp.menu;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;

public class SimpleMenuTest {

    public static final ActionDelegate STUB = System.out::println;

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
    public void whenAddThenReturnSame() {
        Menu menu = buildMenu();
        assertThat(new Menu.MenuItemInfo("Сходить в магазин",
                List.of("Купить продукты"), STUB, "1."))
                .isEqualTo(menu.select("Сходить в магазин").get());
        assertThat(new Menu.MenuItemInfo(
                "Купить продукты",
                List.of("Купить хлеб", "Купить молоко"), STUB, "1.1."))
                .isEqualTo(menu.select("Купить продукты").get());
        assertThat(new Menu.MenuItemInfo(
                "Покормить собаку", List.of(), STUB, "2."))
                .isEqualTo(menu.select("Покормить собаку").get());
        menu.forEach(i -> System.out.println(i.getNumber() + i.getName()));
    }

    @Test
    void whenSelectNotExistThenReturnEmpty() {
        Menu menu = buildMenu();
        Optional<Menu.MenuItemInfo> expect = menu.select("Пункт которого нет");
        assertThat(expect).isEmpty();
    }


}