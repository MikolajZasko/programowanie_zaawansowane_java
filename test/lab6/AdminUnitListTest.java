package lab6;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

class AdminUnitListTest {

    static String data_dir_path = "data/lab6/";

    @Test
    void mapDataFileReadMk1() throws IOException {

        // String file_path = data_dir_path + "admin_units_2026.csv";
        String file_path = "admin_units_2026.csv";

        AdminUnitList adminUnitList = new AdminUnitList();

        adminUnitList.read(file_path);

        adminUnitList.list(System.out);
    }

    //
    // left to do - from "Brakujące wartości"
    //
}