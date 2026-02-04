import javas.Cart;
import javas.ProductsDAO;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/AddToCart")
public class AddToCartServlet extends HttpServlet {

    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        String id = (String) req.getParameter("productID");
        Cart c = (Cart) req.getSession().getAttribute("cart");
        ProductsDAO pd = (ProductsDAO) getServletContext().getAttribute("products");
        if(c==null){
            c= new Cart();
            req.getSession().setAttribute("cart", c);
        }
        c.addProduct(id);
        RequestDispatcher rd = req.getRequestDispatcher("cart.jsp");
        req.setAttribute("cart", c);
        req.setAttribute("products", pd);
        rd.forward(req,res);
    }

}
