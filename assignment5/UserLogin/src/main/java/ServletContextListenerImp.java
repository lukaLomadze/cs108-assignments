import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

@WebListener
public class ServletContextListenerImp implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        AccountManager am = new AccountManager();
        ServletContext sc =  sce.getServletContext();
        sc.setAttribute("manager", am);
    }
    @Override
    public void contextDestroyed(ServletContextEvent sce) {}
}
