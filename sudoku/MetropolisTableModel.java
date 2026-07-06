import javax.swing.table.AbstractTableModel;
import java.sql.SQLException;
import java.util.ArrayList;

public class MetropolisTableModel extends AbstractTableModel {
    private static final String[] columns = {"Metropolis", "Continent", "Population"};
    private ArrayList<ArrayList<String>> data;
    private MetropolisData db;

    /**
     * constructor to create MetropolisData and data list
     * @throws SQLException if it can't connect to database
     * @throws ClassNotFoundException if mysql driver is missing
     */
    public MetropolisTableModel() throws SQLException, ClassNotFoundException{
        db = new MetropolisData("Metropolises", "MetropolisDAtabase");
        data = new ArrayList<>();
    }

    /**
     * gets number of rows currently in the table
     * @return number of rows
     */
    @Override
    public int getRowCount() {
        return data.size();
    }

    /**
     * gets number of columns in the table
     * @return number of columns
     */
    @Override
    public int getColumnCount() {
        return columns.length;
    }

    /**
     * gets the text at a specific row and column
     * @param row row index
     * @param col column index
     * @return the string value at that position
     */
    @Override
    public Object getValueAt(int row, int col) {
        return data.get(row).get(col);
    }

    /**
     * gets the name of the column header
     * @param ind column index
     * @return column name
     */
    @Override
    public String getColumnName(int ind) {
        return columns[ind];
    }

    /**
     * adds a new city and updates the table
     * @param metropolis city name
     * @param continent continent name
     * @param population population number
     * @throws SQLException if can't save to database
     */
    public void addMetropolis(String metropolis, String continent, String population) throws SQLException {
        if (!metropolis.equals("") && !continent.equals("")) {
            ArrayList<String> cur = new ArrayList<>();
            cur.add(metropolis);
            cur.add(continent);
            if (population.trim().isEmpty()) {
                population = "0";
            }
            cur.add(population);
            db.addMetropolis(metropolis, continent, population);
            data.clear();
            data.add(cur);
            fireTableDataChanged();
        }
    }

    /**
     * searches database and refreshes table
     * @param met city filter
     * @param cont continent filter
     * @param pop population filter
     * @param isGreater search for more than population
     * @param isExact search for exact name match
     * @throws SQLException if database search fails
     */
    public void searchMetropolis(String met, String cont, String pop, boolean isGreater, boolean isExact) throws SQLException {
        data = db.search(met, cont, pop, isGreater, isExact);
        fireTableDataChanged();
    }


}
