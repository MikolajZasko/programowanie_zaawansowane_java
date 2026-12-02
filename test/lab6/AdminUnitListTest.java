package lab6;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Locale;

import static java.lang.System.out;
import static org.junit.jupiter.api.Assertions.*;

class AdminUnitListTest {

    static String data_dir_path = "data/lab6/";

    @Test
    void mapDataFileReadMk1() throws IOException {

        // String file_path = data_dir_path + "admin_units_2026.csv";
        String file_path = "admin_units_2026.csv";

        AdminUnitList adminUnitList = new AdminUnitList();

        adminUnitList.read(file_path);

        adminUnitList.list(out);
    }

    @Test
    void filterMethod_1() {

        // String file_path = data_dir_path + "admin_units_2026.csv";
        String file_path = "admin_units_2026.csv";

        AdminUnitList adminUnitList = new AdminUnitList();

        try {
            adminUnitList.read(file_path);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        adminUnitList.filter(a->a.name.startsWith("Ż")).sortInplaceByArea().list(out);
    }

    @Test
    void filterMethod_2() {

        // String file_path = data_dir_path + "admin_units_2026.csv";
        String file_path = "admin_units_2026.csv";

        AdminUnitList adminUnitList = new AdminUnitList();

        try {
            adminUnitList.read(file_path);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        adminUnitList.filter(a->a.name.startsWith("K")).sortInplaceByName().list(out);
    }

    @Test
    void filterMethod_3() {

        // String file_path = data_dir_path + "admin_units_2026.csv";
        String file_path = "admin_units_2026.csv";

        AdminUnitList adminUnitList = new AdminUnitList();

        try {
            adminUnitList.read(file_path);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        adminUnitList.filter(a -> {
                    return a != null && a.parent != null && a.parent.name != null && a.parent.name.startsWith("województwo małopolskie");
                }
                ).sortInplaceByName().list(out);
    }

    @Test
    void filterMethod_4() {

        // String file_path = data_dir_path + "admin_units_2026.csv";
        String file_path = "admin_units_2026.csv";

        AdminUnitList adminUnitList = new AdminUnitList();

        try {
            adminUnitList.read(file_path);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        adminUnitList.filter(a -> {
                    return a != null && a.parent != null && a.parent.name != null && a.parent.name.startsWith("województwo małopolskie");
                }, 2
        ).sortInplaceByName().list(out);
    }

    @Test
    void filterMethod_5() {

        // String file_path = data_dir_path + "admin_units_2026.csv";
        String file_path = "admin_units_2026.csv";

        AdminUnitList adminUnitList = new AdminUnitList();

        try {
            adminUnitList.read(file_path);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        adminUnitList.filter(a -> {
                    return a != null && a.parent != null && a.parent.name != null && a.parent.name.startsWith("województwo małopolskie");
                }, 1, 2
        ).sortInplaceByName().list(out);
    }

    //
    // left to do - from "Brakujące wartości"
    //
}