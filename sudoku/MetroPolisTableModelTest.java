import static org.junit.Assert.*;
import org.junit.Test;
import java.sql.SQLException;

public class MetroPolisTableModelTest {

    @Test
    public void test1() throws SQLException, ClassNotFoundException {
        MetropolisTableModel model = new MetropolisTableModel();
        assertEquals(0, model.getRowCount());
        assertEquals(3, model.getColumnCount());
        assertEquals("Metropolis", model.getColumnName(0));
        assertEquals("Continent", model.getColumnName(1));
        assertEquals("Population", model.getColumnName(2));
    }

    @Test
    public void test2() throws SQLException, ClassNotFoundException {
        MetropolisTableModel model = new MetropolisTableModel();
        model.addMetropolis("gldani", "brazilia", "11512154");
        assertEquals("gldani", model.getValueAt(0, 0));
        model.addMetropolis("saburtalo", "evropa", "  ");
        assertEquals("0", model.getValueAt(0, 2));
        model.addMetropolis("", "evropa", "5507");
        assertEquals("saburtalo", model.getValueAt(0, 0));
    }

    @Test
    public void test3() throws SQLException, ClassNotFoundException {
        MetropolisTableModel model = new MetropolisTableModel();
        model.addMetropolis("cxentaro", "amerika", "525");
        model.addMetropolis("zestafoni", "avstralia", "7980678");
        model.searchMetropolis("cxentaro", "amerika", "", false, true);
        assertEquals("cxentaro", model.getValueAt(0, 0));
        assertEquals("amerika", model.getValueAt(0, 1));
    }
}
