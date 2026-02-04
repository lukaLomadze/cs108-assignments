import org.junit.jupiter.api.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.AfterAll;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MetropolisDbTest {
    private static Connection con;
    private MetropolisDB m;

    @BeforeAll
    static void setUpClass() throws Exception {
        Class.forName("org.h2.Driver");
        con = DriverManager.getConnection("jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1");
        Statement stmt = con.createStatement();
        stmt.execute(
                "CREATE TABLE metropolises (" +
                        "    metropolis CHAR(64)," +
                        "    continent CHAR(64)," +
                        "    population BIGINT" +
                        ");"
        );
    }

    @BeforeEach
    void setUp() {
        m = new MetropolisDB(con);
    }

    @AfterEach
    void cleanUp() throws SQLException {
        Statement stmt = con.createStatement();
        stmt.execute("DELETE FROM metropolises;");
    }

    @AfterAll
    static void tearDownClass() throws SQLException {
        con.close();
    }

    @Test
    void testEmpty() {
        assertEquals(0, m.size());
    }

    @Test
    void testAdd() {
        m.add("Tbilisi", "Europe", 1200000);
        assertEquals(1, m.size());
        assertEquals("Tbilisi", m.getMetropolis(0).getName());
    }
    @Test
    void testSearchExactMatch() {
        m.add("Berlin", "Europe", 5000000);
        m.search("Berlin", "Europe", 0, MetropolisView.ExactMatch, MetropolisView.Greater);
        assertEquals(1, m.size());
        assertEquals("Berlin", m.getMetropolis(0).getName());
    }

    @Test
    void testSearchPartialMatchGreaterPopulation() {
        m.add("Los Angeles", "North America", 12000000);
        m.search("Los", "North", 10000000, MetropolisView.PartialMatch, MetropolisView.Greater);
        assertEquals(1, m.size());
    }
    void testSearchIgn0red() {
        m.add("Berlin", "Europe", 5000000);
        m.search("Berlin", "Europe", 0, MetropolisView.Ignored, MetropolisView.Greater);
        assertEquals(1, m.size());
        assertEquals("Berlin", m.getMetropolis(0).getName());
    }

    @Test
    void testSearch() {
        m.add("Los Angeles", "North America", 12000000);
        m.search("Los", "North", 10000000, MetropolisView.PartialMatch, MetropolisView.Smaller);
        assertEquals(0, m.size());
    }
    @Test
    void testSearchWithoutName() {
        m.add("Los Angeles", "North America", 12000000);
        m.search("", "North", 10000000, MetropolisView.PartialMatch, MetropolisView.Smaller);
        assertEquals(0, m.size());
    }
    @Test
    void testSearchWithoutContinent() {
        m.add("Los Angeles", "North America", 12000000);
        m.search("Los", "", 10000000, MetropolisView.PartialMatch, MetropolisView.Smaller);
        assertEquals(0, m.size());
    }
    @Test
    void testSearchWithoutPopulation() {
        m.add("Los Angeles", "North America", 12000000);
        m.search("Los Angeles", "", 0, MetropolisView.ExactMatch, MetropolisView.Smaller);
        assertEquals(1, m.size());
        assertEquals("North America", m.getMetropolis(0).getContinent());
        assertEquals(12000000, m.getMetropolis(0).getPopulation());
    }





}
