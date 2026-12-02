package lab6;

import java.io.IOException;
import java.io.PrintStream;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class AdminUnitList {
    List<AdminUnit> units = new ArrayList<>();

    static String data_dir_path = "data/lab5/";

    // empty ???
    AdminUnitList(){};

    AdminUnitList(Collection<AdminUnit> list){
        units.addAll(list);
    }

    /**
     * Czyta rekordy pliku i dodaje do listy
     * @param filename nazwa pliku !!! w folderze data/lab6/ !!!
     */

    public void read(String filename) throws IOException {
        CSVReader reader = new CSVReader(data_dir_path + "admin_units_2026.csv", ",",true);

        while (reader.next()) {
            AdminUnit adminUnit = new AdminUnit();

// Index 0 - id
            try {
                adminUnit.idInDB = reader.getInt(0);
            } catch (Exception e) {
                adminUnit.idInDB = -1;
            }

// Index 1 - parent (only id for now)
            try {
                adminUnit.parentIdInDB = reader.getInt(1);
            } catch (Exception e) {
                adminUnit.parentIdInDB = -1;
            }

// Index 2 - name
            try {
                adminUnit.name = reader.get(2);
            } catch (Exception e) {
                adminUnit.name = "";
            }

// Index 3 - admin_level
            try {
                adminUnit.adminLevel = reader.getInt(3);
            } catch (Exception e) {
                adminUnit.adminLevel = -1;
            }

// Index 4 - population
            try {
                adminUnit.population = reader.getDouble(4);
            } catch (Exception e) {
                adminUnit.population = -1;
            }

// Index 5 - area
            try {
                adminUnit.area = reader.getDouble(5);
            } catch (Exception e) {
                adminUnit.area = -1;
            }

// Index 6 - density
            try {
                adminUnit.density = reader.getDouble(6);
            } catch (Exception e) {
                adminUnit.density = -1;
            }

// Index 7 - points !!! skipped for now !!!

            // int j = 0;
            //
            // while (j < 10) {
            //
            //     try {
            //         System.out.printf(Locale.US, "%s, ",  reader.getDouble(7 + j));
            //     } catch (Exception e) {
            //         System.out.print(", ");
            //     }
            //
            //     j++;
            // }

            units.add(adminUnit);
        }

        // after reading all units, match their parents
        // Step 1: Build a lookup map of (idInDB -> AdminUnit object)
        // This takes O(N) time.
        Map<Integer, AdminUnit> unitMap = new HashMap<>();
        for (AdminUnit unit : units) {
            unitMap.put(unit.idInDB, unit);
        }

        // Step 2: Iterate through the list once and link the parents
        // HashMap lookups are O(1) on average, making this loop O(N).
        for (AdminUnit unit : units) {
            // Assuming parentIdInDB == 0  means it's a top-level unit (like a country) with no parent
            // parentIdInDB == -1 means that value was not found
            if (unit.parentIdInDB > 0) {
                AdminUnit parentUnit = unitMap.get(unit.parentIdInDB);
                if (parentUnit != null) {
                    unit.parent = parentUnit;
                }
            }
        }
    }

    /**
     * Wypisuje zawartość korzystając z AdminUnit.toString()
     * @param out
     */
    void list(PrintStream out){
        for (AdminUnit adminUnit : units) {
            out.print(adminUnit.toString());
        }
    }
    /**
     * Wypisuje co najwyżej limit elementów począwszy od elementu o indeksie offset
     * @param out - strumień wyjsciowy
     * @param offset - od którego elementu rozpocząć wypisywanie
     * @param limit - ile (maksymalnie) elementów wypisać
     */
    void list(PrintStream out,int offset, int limit ){

        int index = offset;

        while (index < limit) {

            out.print(units.get(index).toString());

            index++;
        }
    }

    /**
     * Zwraca nową listę zawierającą te obiekty AdminUnit, których nazwa pasuje do wzorca
     * @param pattern - wzorzec dla nazwy
     * @param regex - jeśli regex=true, użyj finkcji String matches(); jeśli false użyj funkcji contains()
     * @return podzbiór elementów, których nazwy spełniają kryterium wyboru
     */
    List<AdminUnit> selectByName(String pattern, boolean regex){
        List<AdminUnit> ret = new ArrayList<>();

        // przeiteruj po zawartości units
        for (AdminUnit adminUnit : units) {

            boolean match = false;

            // this if is checked every iteration - kinda useless BUT prettier than writing 2 loops ???
            if (regex) {
                match = adminUnit.name.matches(pattern);
            }
            else {
                match = adminUnit.name.contains(pattern);
            }

            // jeżeli nazwa jednostki pasuje do wzorca dodaj do ret
            if (match) {
                ret.add(adminUnit);
            }
        }

        return ret;
    }

    /**
     * Zwraca listę jednostek sąsiadujących z jendostką unit na tym samym poziomie hierarchii admin_level.
     * Czyli sąsiadami wojweództw są województwa, powiatów - powiaty, gmin - gminy, miejscowości - inne miejscowości
     * @param unit - jednostka, której sąsiedzi mają być wyznaczeni
     * @param maxdistance - parametr stosowany wyłącznie dla miejscowości, maksymalny promień odległości od środka unit,
     *                    w którym mają sie znaleźć punkty środkowe BoundingBox sąsiadów
     * @return lista wypełniona sąsiadami
     */
    AdminUnitList getNeighbors(AdminUnit unit, double maxdistance){
        List<AdminUnit> neighbours = new ArrayList<>();

        for (AdminUnit current_unit : units) {
            if (current_unit == unit || current_unit.adminLevel != unit.adminLevel) {
                continue;
            }

            // check the dist (only for cities)
            if (unit.adminLevel == 8) {
                if (unit.bbox.distanceTo(current_unit.bbox) <= maxdistance){
                    neighbours.add(current_unit);
                }
            }
            // check if bbox'es intersect
            else {
                if (unit.bbox.intersects(current_unit.bbox)){
                    neighbours.add(current_unit);
                }
            }
        }

        return new AdminUnitList(neighbours);
    }

    /**
     * Sortuje daną listę jednostek (in place = w miejscu)
     * @return this
     */
    AdminUnitList sortInplaceByName() {

        class Sorter implements Comparator<AdminUnit> {
            @Override
            public int compare(AdminUnit o1, AdminUnit o2) {
                return o1.name.compareTo(o2.name);
            }

            // @Override
            // public boolean equals(Object obj) {
            //     return false;
            // }
        }

        Sorter sorter = new Sorter();
        units.sort(sorter);

        return this;

    }

    /**
     * Sortuje daną listę jednostek (in place = w miejscu)
     * @return this
     */
    AdminUnitList sortInplaceByArea(){

        Comparator<AdminUnit> comparator = new Comparator<AdminUnit>(){
            @Override
            public int compare(AdminUnit o1, AdminUnit o2) {
                if (o1.area > o2.area) {
                    return -1;
                }
                else if (o1.area == o2.area) {
                    return 0;
                }
                return 1;
            }
        };

        units.sort(comparator);

        return this;
    }

    /**
     * Sortuje daną listę jednostek (in place = w miejscu)
     * @return this
     */
    AdminUnitList sortInplaceByPopulation(){

        Comparator<AdminUnit> comparator = (o1, o2) -> {
            if (o1.population > o2.population) {
                return -1;
            } else if (o1.population == o2.population) {
                return 0;
            }
            return 1;
        };

        units.sort(comparator);

        return this;
    }

    AdminUnitList sortInplace(Comparator<AdminUnit> cmp){
        units.sort(cmp);
        return this;
    }

    AdminUnitList sort(Comparator<AdminUnit> cmp){
        // Tworzy wyjściową listę
        AdminUnitList result = new AdminUnitList(units);
        // Kopiuje wszystkie jednostki
        // woła sortInPlace
        result.sortInplace(cmp);

        return result;
    }

    /**
     *
     * @param pred referencja do interfejsu Predicate
     * @return nową listę, na której pozostawiono tylko te jednostki,
     * dla których metoda test() zwraca true
     */
    AdminUnitList filter(Predicate<AdminUnit> pred){
        AdminUnitList result = new AdminUnitList();

        units.forEach(adminUnit -> {
            if (pred.test(adminUnit)) {
                result.units.add(adminUnit);
            }
        });

        return result;
    }

    /**
     * Zwraca co najwyżej limit elementów spełniających pred
     * @param pred - predykat
     * @param limit - maksymalna liczba elementów
     * @return nową listę
     */
    AdminUnitList filter(Predicate<AdminUnit> pred, int limit) {
        AdminUnitList result = new AdminUnitList();
        if (limit <= 0) {
            return result;
        }

        int amount = 0;
        for (AdminUnit unit : units) {
            if (pred.test(unit)) {
                result.units.add(unit);
                amount++;
                if (amount >= limit) {
                    break;
                }
            }
        }
        return result;
    }

    /**
     * Zwraca co najwyżej limit elementów spełniających pred począwszy od offset
     * Offest jest obliczany po przefiltrowaniu
     * @param pred - predykat
     * @param - od którego elementu
     * @param limit - maksymalna liczba elementów
     * @return nową listę
     */
    AdminUnitList filter(Predicate<AdminUnit> pred, int offset, int limit){

        AdminUnitList result = new AdminUnitList();
        if (limit <= 0 || offset < 0) {
            return result;
        }

        result.units = units.stream()
                .filter(pred)
                .skip(offset)
                .limit(limit)
                .collect(Collectors.toCollection(ArrayList::new));


        return result;
    }
}