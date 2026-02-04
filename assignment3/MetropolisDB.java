import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MetropolisDB {
    private List<Metropolis> m;
    private Connection con;


    public MetropolisDB(Connection con) {
        m = new ArrayList<Metropolis>();
        this.con = con;
        try {

           // Class.forName("com.mysql.cj.jdbc.Driver");
            //con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Metropolisies", "root", "root");
            Statement statement = con.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT * FROM metropolises");
            while (resultSet.next()) {
                m.add(Conventer.toMetropolis(resultSet));
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public int size() {
        return m.size();
    }


    public Metropolis getMetropolis(int index) {
        return m.get(index);
    }

    public void add(String name, String continent, int pop) {
        try {
            PreparedStatement ps = con.prepareStatement("INSERT INTO metropolises (metropolis, continent, population) VALUES (?, ?, ?);");
            ps.setString(1, name);
            ps.setString(2, continent);
            ps.setInt(3, pop);
            ps.execute();
            m.clear();
            m.add(new Metropolis(name, continent, pop));

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void search(String name, String continent, int pop, String match, String greater) {
        try {
            List<String> values = new ArrayList<>();
            m.clear();
            StringBuilder sb = new StringBuilder("SELECT * FROM metropolises WHERE 1 = 1 ");
            if (pop > 0) {

                if (greater.equals(MetropolisView.Greater)) {
                    sb.append(" and population >= ? ");
                    values.add(Integer.toString(pop));
                }
                if (greater.equals(MetropolisView.Smaller)) {
                    sb.append(" and population <  ? ");
                    values.add(Integer.toString(pop));
                }

            }
            if (match.equals(MetropolisView.ExactMatch)) {
                if (!name.isEmpty()) {
                    sb.append(" and metropolis = ? ");
                    values.add(name);
                }
                if (!continent.isEmpty()) {
                    sb.append(" and continent = ? ");
                    values.add(continent);
                }
            } else {
                if (!name.isEmpty()) {
                    sb.append(" and metropolis like ? ");
                    values.add("%" + name + "%");
                }
                if (!continent.isEmpty()) {
                    sb.append(" and continent like  ? ");
                    values.add("%" + continent + "%");
                }

            }
            PreparedStatement ps = con.prepareStatement(sb.toString());
            for (int i = 0; i < values.size(); i++) {
                ps.setString(i + 1, values.get(i));
            }
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                m.add(Conventer.toMetropolis(rs));
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }


}
