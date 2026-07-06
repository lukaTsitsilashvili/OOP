import static org.junit.Assert.*;
import org.junit.Test;
import java.sql.SQLException;
import java.util.ArrayList;

public class MetropolisDataTest {



    @Test
    public void test1() throws SQLException, ClassNotFoundException {
        MetropolisData db = new MetropolisData("Metropolises1", "MetropolisDatabase");
        db.addMetropolis("xashuri", "afrika", "20");
        ArrayList<ArrayList<String>> res = db.search("xashuri", "afrika", "20", false, true);
        assertFalse(res.isEmpty());
        assertEquals("xashuri", res.get(0).get(0));
        assertEquals("afrika", res.get(0).get(1));
        assertEquals("20", res.get(0).get(2));
    }

    @Test
    public void test2() throws SQLException, ClassNotFoundException {
        MetropolisData db = new MetropolisData("Metropolises2", "MetropolisDatabase");
        db.addMetropolis("Gori", "evropa", "75547457");
        ArrayList<ArrayList<String>> res = db.search("Gor", "", "", false, false);
        boolean goriAgmochenilia = false;
        for (ArrayList<String> row : res) {
            if (row.get(0).equals("Gori")) goriAgmochenilia = true;
        }
        assertTrue(goriAgmochenilia);
    }

    @Test
    public void test3() throws SQLException, ClassNotFoundException {
        MetropolisData db = new MetropolisData("Metropolises3", "MetropolisDatabase");
        db.addMetropolis("varketili", "antarqtida", "6879467846744967");
        ArrayList<ArrayList<String>> less = db.search("", "", "132534", false, false);
        boolean temp = true;
        for (ArrayList<String> row : less) {
            if (row.get(0).equals("vark")) {
                temp =  false;
            }
        }
        assertTrue(temp);
    }

    @Test
    public void test4() throws SQLException, ClassNotFoundException {
        MetropolisData db = new MetropolisData("Metropolises4", "Metropolisdatabase");
        db.addMetropolis("rustavi", "somxeti", "31513513251413");
        ArrayList<ArrayList<String>> res = db.search("rustavi", "somxeti", "4684", true, true);
        assertEquals(1, res.size());
        assertEquals("rustavi", res.get(0).get(0));
    }
}