import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

public class MetropolisTableModel extends AbstractTableModel {
    private final String[] header = {"Metropolis", "Continent", "Population"};
    private final MetropolisDB db;

    public MetropolisTableModel( MetropolisDB db) {
        this.db = db;
    }
    /**

     *
     * @return int size of db
     */
    @Override
    public int getRowCount() {
        return db.size();
    }
    /**

     * @return int number of columns
     */
    @Override
    public int getColumnCount() {
        return header.length;
    }
    /**
        return names on the header
     * @param column number of colum
     * @return String name of header
     */
    @Override
    public String getColumnName(int column) {
        return header[column];
    }
    /**
     ets rowIndex and columnIndex returns the value of the cell
     * @param rowIndex,columnIndex indexes of table
     * @return Object value in the table
     */
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Metropolis m = db.getMetropolis(rowIndex);
        switch (columnIndex) {
            case 0:
                return m.getName();
            case 1:
                return m.getContinent();
            case 2:
                return m.getPopulation();
        }
        throw new RuntimeException("Couldn't get value");
    }
    /**
        gets rowIndex and columnIndex returns if the cell is editable
     * @param rowIndex,columnIndex indexes of table
     * @return Boolean , true if the cell is editable
     */
    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false;
    }
}
