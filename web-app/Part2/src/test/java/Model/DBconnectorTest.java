package Model;

import java.sql.Connection;
import java.sql.SQLException;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class DBconnectorTest {
    @Test
    public void test1()throws SQLException, ClassNotFoundException {
        Connection conn = DBconnector.getConnection();
        assertNotNull(conn);
        conn.close();
    }
    @Test
    public void test2()throws SQLException, ClassNotFoundException {
        Connection conn = DBconnector.getConnection();
        assertTrue(conn.isValid(1));
        conn.close();

    }

}
