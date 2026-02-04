import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/createAccount")
public class CreateAccountServlet extends HttpServlet {

    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        AccountManager am = (AccountManager) getServletContext().getAttribute("manager");
        boolean success = am.addAccount(username, password);
        RequestDispatcher rd ;
        if (success) {
            req.setAttribute("userName", username);
            rd =req.getRequestDispatcher("welcome.jsp");
        }else{
            req.setAttribute("headerText", "The Name " + username + " is Already in Use.");
            req.setAttribute("pText", "Please enter another name and password.");
            rd =req.getRequestDispatcher("createAccount.jsp");

        }
        rd.forward(req,res);

    }

}
