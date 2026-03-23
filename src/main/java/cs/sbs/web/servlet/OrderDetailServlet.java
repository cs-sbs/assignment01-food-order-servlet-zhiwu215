package cs.sbs.web.servlet;

import cs.sbs.web.model.Order;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class OrderDetailServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        
        resp.setContentType("text/plain; charset=UTF-8");
        
        String pathInfo = req.getPathInfo();
        
        if (pathInfo == null || pathInfo.equals("/")) {
            resp.getWriter().println("Error: order ID is required in the path");
            return;
        }
        
        String orderIdStr = pathInfo.substring(1);
        
        int orderId;
        try {
            orderId = Integer.parseInt(orderIdStr);
        } catch (NumberFormatException e) {
            resp.getWriter().println("Error: invalid order ID format");
            return;
        }
        
        OrderCreateServlet orderCreateServlet = (OrderCreateServlet) getServletContext()
                .getAttribute("orderCreateServlet");
        
        if (orderCreateServlet == null) {
            resp.getWriter().println("Error: order system not initialized");
            return;
        }
        
        List<Order> orders = orderCreateServlet.getOrders();
        Order foundOrder = null;
        
        for (Order order : orders) {
            if (order.getId() == orderId) {
                foundOrder = order;
                break;
            }
        }
        
        if (foundOrder == null) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            resp.getWriter().println("Error: order not found");
            return;
        }
        
        resp.getWriter().println("Order Detail");
        resp.getWriter().println();
        resp.getWriter().println("Order ID: " + foundOrder.getId());
        resp.getWriter().println("Customer: " + foundOrder.getCustomer());
        resp.getWriter().println("Food: " + foundOrder.getFood());
        resp.getWriter().println("Quantity: " + foundOrder.getQuantity());
    }
}
