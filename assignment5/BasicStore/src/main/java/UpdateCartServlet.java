import javas.Cart;
import javas.ProductsDAO;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;

@WebServlet("/updateCart")
public class UpdateCartServlet extends HttpServlet {

    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        Enumeration<String> l = req.getParameterNames();
        HashMap<String, Integer> products = new HashMap<String, Integer>();
        while (l.hasMoreElements()) {
            String name = l.nextElement();
            int value =0;
            try{
                 value = Integer.parseInt(req.getParameter(name));
            }catch(NumberFormatException e){}

            if(value>0) products.put(name, value);
        }
        Cart c = (Cart) req.getSession().getAttribute("cart");
        ProductsDAO pd = (ProductsDAO) getServletContext().getAttribute("products");
        if(c==null){
            c= new Cart();
            req.getSession().setAttribute("cart", c);
        }
        c.setProducts(products);
        RequestDispatcher rd = req.getRequestDispatcher("cart.jsp");
        req.setAttribute("cart", c);
        req.setAttribute("products", pd);
        rd.forward(req,res);



    }
}
