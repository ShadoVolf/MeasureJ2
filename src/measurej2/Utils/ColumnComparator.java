/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package measurej2.Utils;

/**
 *
 * @author dima
 */
import java.util.Comparator;

public class ColumnComparator implements Comparator<String[]> {
    private int column;

    public ColumnComparator(int column) {
        this.column = column;
    }

    @Override
    public int compare(String[] o1, String[] o2) {
        return o1[column].compareTo(o2[column]);
    }
}
