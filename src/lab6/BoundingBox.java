package lab6;

import java.util.Collections;
import java.util.List;

public class BoundingBox {
    double xmin;
    double ymin;
    double xmax;
    double ymax;
    boolean empty;

    public BoundingBox(double xmin, double ymin, double xmax, double ymax) {
        this.xmin = xmin;
        this.ymin = ymin;
        this.xmax = xmax;
        this.ymax = ymax;

        empty = isAllNaN();
    }

    public BoundingBox() {
        this(Double.NaN, Double.NaN, Double.NaN, Double.NaN);
    }

    // helper
    // checks if all coords are NaN's
    public boolean isAllNaN() {
        return Double.isNaN(xmin)
                && Double.isNaN(ymin)
                && Double.isNaN(xmax)
                && Double.isNaN(ymax);
    }

    /**
     * Powiększa BB tak, aby zawierał punkt (x,y)
     * Jeżeli był wcześniej pusty - wówczas ma zawierać wyłącznie ten punkt
     * @param x - współrzędna x
     * @param y - współrzędna y
     */
    void addPoint(double x, double y){
        if (empty) {
            empty = false;

            xmax = xmin = x;
            ymax = ymin = y;
        }
        else {
            // check if bounding box grows with x or y
            if (xmin > x) {
                xmin = x;
            }
            if (xmax < x) {
                xmax = x;
            }
            if (ymin > y) {
                ymin = y;
            }
            if (ymax < y) {
                ymax = y;
            }
        }
    }

    /**
     * Sprawdza, czy BB zawiera punkt (x,y)
     * @param x
     * @param y
     * @return
     */
    boolean contains(double x, double y){
        if (empty) {
            return false;
        }
        return x < xmax && x > xmin && y < ymax && y > ymin;
    }

    /**
     * Sprawdza czy dany BB zawiera bb
     * @param bb
     * @return
     */
    boolean contains(BoundingBox bb){
        if (empty || bb.empty) {
            return false;
        }

        return bb.xmax < xmax && bb.ymax < ymax && bb.xmin > xmin && bb.ymin > ymin;
    }

    /**
     * Sprawdza, czy dany BB przecina się z bb
     * @param bb
     * @return
     */
    boolean intersects(BoundingBox bb){

        if (empty || bb.empty) {
            return false;
        }

        // this is a standard check, checking only corners is wrong
        return this.xmin <= bb.xmax
                && this.xmax >= bb.xmin
                && this.ymin <= bb.ymax
                && this.ymax >= bb.ymin;
    }
    /**
     * Powiększa rozmiary tak, aby zawierał bb oraz poprzednią wersję this
     * Jeżeli był pusty - po wykonaniu operacji ma być równy bb
     * @param bb
     * @return
     */
    BoundingBox add(BoundingBox bb){

        if (bb == null || bb.empty) {
            return this;
        }

        if (empty) {
            this.xmin = bb.xmin;
            this.ymin = bb.ymin;
            this.xmax = bb.xmax;
            this.ymax = bb.ymax;
            this.empty = false;
        } else {
            this.xmin = Math.min(xmin, bb.xmin);
            this.ymin = Math.min(ymin, bb.ymin);
            this.xmax = Math.max(xmax, bb.xmax);
            this.ymax = Math.max(ymax, bb.ymax);
        }

        return this;
    }
    /**
     * Sprawdza czy BB jest pusty
     * @return
     */
    boolean isEmpty(){
        return empty;
    }

    /**
     * Sprawdza czy
     * 1) typem o jest BoundingBox
     * 2) this jest równy bb
     * @return
     */
    @Override
    public boolean equals(Object o){
        if (this == o) {
            return true;
        }
        if (o instanceof BoundingBox other){
            return other.xmax == xmax && other.ymax == ymax && other.xmin == xmin && other.ymin == ymin;
        }
        else {
            return false;
        }
    }

    /**
     * Oblicza i zwraca współrzędną x środka
     * @return if !isEmpty() współrzędna x środka else wyrzuca wyjątek
     * (sam dobierz typ)
     */
    double getCenterX(){
        if (empty) {
            throw new RuntimeException("The box is empty");
        }

        return (xmax + xmin) / 2;
    }
    /**
     * Oblicza i zwraca współrzędną y środka
     * @return if !isEmpty() współrzędna y środka else wyrzuca wyjątek
     * (sam dobierz typ)
     */
    double getCenterY(){
        if (empty) {
            throw new RuntimeException("The box is empty");
        }

        return (ymax + ymin) / 2;
    }

    /**
     * Oblicza odległość pomiędzy środkami this bounding box oraz bbx
     * @param bbx prostokąt, do którego liczona jest odległość
     * @return if !isEmpty odległość, else wyrzuca wyjątek lub zwraca maksymalną możliwą wartość double
     * Ze względu na to, że są to współrzędne geograficzne, zamiast odległości użyj wzoru haversine
     * (ang. haversine formula)
     *
     * Gotowy kod można znaleźć w Internecie...
     */
    double distanceTo(BoundingBox bbx){
        if (empty || bbx.empty) {
            throw new RuntimeException("The box is empty");
        }

        double xmid = getCenterX();
        double ymid = getCenterY();
        double xmid_other = bbx.getCenterX();
        double ymid_other = bbx.getCenterY();

        // distance between latitudes and longitudes
        double dLat = Math.toRadians(ymid_other - ymid);
        double dLon = Math.toRadians(xmid_other - xmid);

        // convert to radians
        ymid = Math.toRadians(ymid);
        ymid_other = Math.toRadians(ymid_other);

        // apply formulae
        double a = Math.pow(Math.sin(dLat / 2), 2) +
                Math.pow(Math.sin(dLon / 2), 2) *
                        Math.cos(ymid) *
                        Math.cos(ymid_other);
        double rad = 6371;
        double c = 2 * Math.asin(Math.sqrt(a));
        return rad * c;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("BoundingBox ");
        sb.append("\n");

        sb.append("xmax: ");
        sb.append(xmax);
        sb.append("\n");

        sb.append("ymax: ");
        sb.append(ymax);
        sb.append("\n");

        sb.append("xmin: ");
        sb.append(xmin);
        sb.append("\n");

        sb.append("ymin: ");
        sb.append(ymin);
        sb.append("\n");
        sb.append("\n");

        return sb.toString();
    }
}
