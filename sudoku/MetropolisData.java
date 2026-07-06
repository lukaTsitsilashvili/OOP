import java.sql.*;
import java.util.*;

public class MetropolisData {

        private Connection con;
        private String tableName, databaseName;


        /**
         * constructor that sets the table and database names
         * @param tableName name of the table
         * @param databaseName name of the database
         */

        public MetropolisData(String tableName, String databaseName) throws SQLException, ClassNotFoundException {
            this.tableName = tableName;
            this.databaseName = databaseName;
            connect();
        }

        private void connect() throws SQLException, ClassNotFoundException {
            createDatabase();
            createTable();
        }

        private void createDatabase() throws SQLException, ClassNotFoundException {
            try (Connection tempCon = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/", "root", "...");
                 Statement st = tempCon.createStatement()) {
                st.execute("CREATE DATABASE IF NOT EXISTS " + databaseName);
            }
            this.con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/" + databaseName, "root", "...");

        }
        private void createTable() throws SQLException{
            try (Statement st = con.createStatement()) {
                st.execute("CREATE TABLE IF NOT EXISTS " + tableName + " (" + "metropolis VARCHAR(64), " + "continent VARCHAR(64), " + "population BIGINT)");
            }
        }

    /**
     * adds new city to the database table
     * @param metropolis city name
     * @param continent continent name
     * @param population number of people
     */
    public void addMetropolis(String metropolis, String continent, String population) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement("INSERT INTO " + tableName + " VALUES (?, ?, ?)")) {
            ps.setString(1, metropolis);
            ps.setString(2, continent);
            ps.setString(3, population);
            ps.executeUpdate();
            ps.close();
        }
    }

    /**
     * searches for cities based on user filters
     * @param met city name
     * @param cont continent name
     * @param pop population number
     * @param isGreater check if population should be more than input
     * @param isExact check if names must match exact
     * @return list of rows found
     */
    public ArrayList<ArrayList<String>> search(String met, String cont, String pop, boolean isGreater, boolean isExact) throws SQLException {
        ArrayList<Object> queryValues = new ArrayList<>();
        return executeSearch(buildQuery(met, cont, pop, isGreater, isExact, queryValues), queryValues);
    }

    /**
     * builds the sql command string for searching
     * @param metr city name
     * @param cont continent name
     * @param pop population
     * @param greater true for > and false for <=
     * @param exactMatch true for = and false for LIKE
     * @param queryValues list to store values for the prepared statement
     * @return the sql query string
     */
    private String buildQuery(String metr, String cont, String pop, boolean greater, boolean exactMatch, ArrayList<Object> queryValues) {

        StringBuilder st = new StringBuilder("SELECT * FROM " + tableName + " WHERE 0=0");

        if (!metr.equals("")) {
            if (exactMatch) {
                st.append(" AND metropolis = ?");
                queryValues.add(metr);
            } else {
                st.append(" AND metropolis LIKE ?");
                queryValues.add("%" + metr + "%");
            }
        }
        if (!cont.equals("")) {
            if (exactMatch) {
                st.append(" AND continent = ?");
                queryValues.add(cont);
            } else {
                st.append(" AND continent LIKE ?");
                queryValues.add("%" + cont + "%");
            }
        }
        if (!pop.equals("")) {
            if (greater) {
                st.append(" AND population > ?");
            } else {
                st.append(" AND population <= ?");
            }
            queryValues.add(Long.parseLong(pop));
        }
        return st.toString();
    }

    /**
     * runs the sql command on the database
     * @param str query
     * @param params the values to plug into the query
     * @return list of the results from the database
     */
    private ArrayList<ArrayList<String>> executeSearch(String str, ArrayList<Object> params) throws SQLException {
        ArrayList<ArrayList<String>> res = new ArrayList<>();
        try (PreparedStatement ps = con.prepareStatement(str)) {


            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }

                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                    ArrayList<String> row = new ArrayList<>();
                    row.add(rs.getString(1));
                    row.add(rs.getString(2));
                    row.add(rs.getString(3));
                    res.add(row);
                    }

              }
        }
        return res;
    }


}
