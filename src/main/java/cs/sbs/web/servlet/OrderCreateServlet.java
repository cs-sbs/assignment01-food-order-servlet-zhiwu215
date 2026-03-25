package cs.sbs.web.servlet;

import cs.sbs.web.model.Order;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class OrderCreateServlet extends HttpServlet {

    private List<Order> orders;
    private AtomicInteger orderIdCounter;

    @Override
    public void init() throws ServletException {
        orders = new ArrayList<>();
        orderIdCounter = new AtomicInteger(1001);
        getServletContext().setAttribute("orderCreateServlet", this);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        
        resp.setContentType("text/plain; charset=UTF-8");
        
        String customer = req.getParameter("customer");
        String food = req.getParameter("food");
        String quantityStr = req.getParameter("quantity");
        
        if (customer == null || customer.trim().isEmpty()) {
            resp.getWriter().println("Error: customer name is required");
            return;
        }
        
        if (food == null || food.trim().isEmpty()) {
            resp.getWriter().println("Error: food name is required");
            return;
        }
        
        if (quantityStr == null || quantityStr.trim().isEmpty()) {
            resp.getWriter().println("Error: quantity is required");
            return;
        }
        
        int quantity;
        try {
            quantity = Integer.parseInt(quantityStr);
            if (quantity <= 0) {
                resp.getWriter().println("Error: quantity must be a positive number");
                return;
            }
        } catch (NumberFormatException e) {
            resp.getWriter().println("Error: quantity must be a valid number");
            return;
        }
        
        int orderId = orderIdCounter.getAndIncrement();
        Order newOrder = new Order(orderId, customer.trim(), food.trim(), quantity);
        orders.add(newOrder);
        
        resp.getWriter().println("Order Created: " + orderId);
    }
    
    public List<Order> getOrders() {
        return orders;
    }
}
