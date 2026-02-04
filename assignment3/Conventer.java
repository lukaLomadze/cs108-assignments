import java.sql.ResultSet;
import java.sql.SQLException;

public class Conventer {

    public static Metropolis toMetropolis(ResultSet rs) throws SQLException {
        return new Metropolis(rs.getString("metropolis"),
                        rs.getString("continent"),
                        rs.getInt("population"));

    }
}
