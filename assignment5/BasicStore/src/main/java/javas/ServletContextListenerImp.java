package javas;
import org.apache.commons.dbcp2.BasicDataSource;
import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import java.sql.SQLException;

@WebListener
public class ServletContextListenerImp implements ServletContextListener {
    private BasicDataSource bds;
    public void contextInitialized(ServletContextEvent sce) {
        bds = new BasicDataSource();
        bds.setUrl("jdbc:mysql://localhost:3306/store_db");
        bds.setDriverClassName("com.mysql.cj.jdbc.Driver");
        bds.setUsername("root");
        bds.setPassword("root");
        ProductsDAO pd = new ProductsDAO(bds);
        ServletContext sc =  sce.getServletContext();
        sc.setAttribute("products", pd);
    }
    public void contextDestroyed(ServletContextEvent sce) {
        try {
            bds.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
