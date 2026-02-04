import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;


@WebServlet("/loginServlet")
public class LoginServlet extends HttpServlet {
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        AccountManager am = (AccountManager) getServletContext().getAttribute("manager");
        Account acc = am.getAccount(username, password);
        RequestDispatcher rd ;
        if (acc == null) {
            req.setAttribute("title", "incorrect Information");
            req.setAttribute("headerText", "Please Try Again");
            req.setAttribute("pText", "Either your username or password is incorrect. Please try again.");
            rd =req.getRequestDispatcher("index.jsp");
        }else{
          req.setAttribute("userName", username);
          rd =req.getRequestDispatcher("welcome.jsp");

        }
        rd.forward(req,res);
    }
}
