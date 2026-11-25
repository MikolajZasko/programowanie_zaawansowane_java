package lab6;

import java.util.ArrayList;
import java.util.List;

public class AdminUnit {
    String name;
    int adminLevel;
    double population;
    double area;
    double density;
    int idInDB;
    int parentIdInDB;
    BoundingBox bbox = new BoundingBox();
    AdminUnit parent;

    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("Name: ");
        sb.append(name);
        sb.append("\n");

        sb.append("Admin Level: ");
        sb.append(adminLevel);
        sb.append("\n");

        sb.append("Population: ");
        sb.append(population);
        sb.append("\n");

        sb.append("Area: ");
        sb.append(area);
        sb.append("\n");

        sb.append("Density: ");
        sb.append(density);
        sb.append("\n");

        sb.append("Id in DB: ");
        sb.append(idInDB);
        sb.append("\n");

        sb.append("Id in DB: ");
        sb.append(parentIdInDB);
        sb.append("\n");
        sb.append("\n");

        return sb.toString();
    }
}