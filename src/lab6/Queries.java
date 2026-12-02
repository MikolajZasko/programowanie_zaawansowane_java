package lab6;

import java.text.Collator;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Queries {
    static AdminUnitList _list;

    static AdminUnitList getList() {
        if (_list == null) {
            _list = new AdminUnitList();
            try {
                _list.read("admin_units_2026.csv");
            } catch (Exception e) {
                throw new RuntimeException(e);
            }

        }
        return _list;
    }

    /**
     * Wyszukuje i wypisuje jednostki administracyjne nieposiadające jednostki nadrzędnej ({@code parent == null}).
     * Wyniki są sortowane rosnąco najpierw według powierzchni ({@code area}), a w przypadku remisu — alfabetycznie po nazwie.
     * Demonstruje użycie {@code filter} oraz leksykograficznego komparatora w {@code sorted}.
     */

    static void unitsWithoutParent() {
        System.out.println("============= unitsWithoutParent() =============");

        AdminUnitList adminUnitList = getList();

        Predicate<AdminUnit> pred = new Predicate<AdminUnit>() {
            @Override
            public boolean test(AdminUnit a) {
                return a != null
                        && a.parent == null;
            }
        };

        // ponownie logika sortowania ???
        adminUnitList.filter(pred)
                .units.stream()
                .sorted(Comparator.comparingDouble((AdminUnit a) -> a.area)
                        .thenComparing(a -> a.name, Comparator.nullsLast(String::compareTo)))
                .forEach(System.out::println);
    }

    /**
     * Wypisuje gminy ({@code adminLevel == 7}), które nie posiadają żadnych jednostek podrzędnych ({@code children.size() == 0}).
     * Wyniki są posortowane alfabetycznie według nazwy jednostki.
     */
    static void childlessMunicipality() {
        System.out.println("============= childlessMunicipality() =============");

        AdminUnitList adminUnitList = getList();

        Predicate<AdminUnit> pred = new Predicate<AdminUnit>() {
            @Override
            public boolean test(AdminUnit a) {
                return a != null && a.adminLevel == 7;
            }
        };

        adminUnitList.filter(pred)
                .units.stream()
                .sorted(Comparator.comparingDouble((AdminUnit a) -> a.area)
                        .thenComparing(a -> a.name, Comparator.nullsLast(String::compareTo)))
                .forEach(System.out::println);
    }

    /**
     * Wyszukuje powiaty ({@code adminLevel == 6}), których właściwa nazwa (drugi człon po słowie "powiat")
     * zaczyna się na literę 'k' lub 'K', a następnie sortuje je z uwzględnieniem polskiego alfabetu ({@link Collator}).
     */
    static void countyNameStartingWithK() {
        System.out.println("============= countyNameStartingWithK() =============");
        // Collator plCollator = Collator.getInstance(Locale.of("pl", "PL"));
        Collator plCollator = Collator.getInstance(Locale.forLanguageTag("pl-PL"));

        AdminUnitList adminUnitList = getList();

        Predicate<AdminUnit> pred = new Predicate<AdminUnit>() {
            @Override
            public boolean test(AdminUnit a) {
                return a != null && a.name != null && (a.name.contains("powiat k") || a.name.contains("powiat K"));
            }
        };

        adminUnitList.filter(pred)
                .units.stream()
                .sorted(plCollator)
                .forEach(System.out::println);
    }

    /**
     * Oblicza i wypisuje średnią powierzchnię powiatów ({@code adminLevel == 6}) w kraju.
     * Zastosuj przetwarzanie równoległe ({@code parallelStream}) oraz konwersję do strumienia typów prostych ({@code mapToDouble}).
     */
    static void averageArea() {
        AdminUnitList adminUnitList = getList();

        Predicate<AdminUnit> pred = new Predicate<AdminUnit>() {
            @Override
            public boolean test(AdminUnit a) {
                return a != null && a.adminLevel == 6;
            }
        };

        OptionalDouble avg = adminUnitList.filter(pred)
                .units.parallelStream()
                .mapToDouble(a -> a.area)
                .average();

        if (avg.isPresent()) {
            System.out.println(avg.getAsDouble());
        } else {
            System.out.println("No units with adminLevel == 6 found.");
        }
    }

    /**
     * Tworzy mapę przypisującą nazwie każdego województwa ({@code adminLevel == 4}) liczbę jego
     * bezpośrednich jednostek podrzędnych (powiatów) i wypisuje wyniki w konsoli.
     * Używa Collectors.toMap
     */
    static void countChildrenOfVoivodeships() {
        System.out.println("============= countChildrenOfVoivodeships() =============");
        AdminUnitList adminUnitList = getList();

        Map<String, Long> childrenCount = adminUnitList.units.stream()
                .filter(a -> a != null
                        && a.adminLevel == 6
                        && a.parent != null
                        && a.parent.adminLevel == 4
                        && a.parent.name != null)
                .collect(Collectors.toMap(
                        a -> a.parent.name,
                        a -> 1L,
                        Long::sum
                ));

        childrenCount.forEach((voivodeship, count) ->
                System.out.println(voivodeship + " -> " + count));
    }
}