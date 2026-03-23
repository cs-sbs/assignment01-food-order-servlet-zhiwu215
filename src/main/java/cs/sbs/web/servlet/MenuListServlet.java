package cs.sbs.web.servlet;

import cs.sbs.web.model.MenuItem;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MenuListServlet extends HttpServlet {

    private List<MenuItem> menuItems;

    @Override
    public void init() throws ServletException {
        menuItems = new ArrayList<>();
        menuItems.add(new MenuItem("Fried Rice", 8));
        menuItems.add(new MenuItem("Fried Noodles", 9));
        menuItems.add(new MenuItem("Burger", 10));
        menuItems.add(new MenuItem("Pizza", 12));
        menuItems.add(new MenuItem("Salad", 7));
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        
        resp.setContentType("text/plain; charset=UTF-8");
        
        String searchName = req.getParameter("name");
        
        List<MenuItem> filteredItems = new ArrayList<>();
        
        if (searchName != null && !searchName.trim().isEmpty()) {
            for (MenuItem item : menuItems) {
                if (item.getName().toLowerCase().contains(searchName.toLowerCase())) {
                    filteredItems.add(item);
                }
            }
        } else {
            filteredItems.addAll(menuItems);
        }
        
        if (filteredItems.isEmpty()) {
            resp.getWriter().println("No menu items found");
            return;
        }
        
        resp.getWriter().println("Menu List:");
        resp.getWriter().println();
        
        for (int i = 0; i < filteredItems.size(); i++) {
            resp.getWriter().println((i + 1) + ". " + filteredItems.get(i).toString());
        }
    }
}
