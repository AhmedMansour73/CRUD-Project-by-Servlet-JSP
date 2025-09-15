package com.item.controller;

import jakarta.annotation.Resource;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import javax.sql.DataSource;

import com.item.model.ItemModel;
import com.item.service.DetailsItemService;
import com.item.service.ItemService;
import com.item.serviceImp.DetailsItemServiceImp;
import com.item.serviceImp.ItemServiceImp;


@WebServlet("/ItemsController")
public class ItemsController extends HttpServlet {
	
	@Resource(name = "jdbc/itemsConnection")
	private DataSource dataSource; 
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.setContentType("text/html; charset=UTF-8");  // response.setHeader("Content-Type", "text/html; charset=UTF-8");
        
		PrintWriter out = response.getWriter();
        String action = request.getParameter("action");
        
        if(Objects.isNull(action))
        {
        	action ="showAllItems";
        }
	   
        switch (action) {
		case "getItem": 
			getItemToUpdate(request,response);
			break;
		case "showAllItems": 
			showAllItems(request,response);
			break;
		case "addItem": 
			addItem(request,response);
			break;
		case "updateItem": 
			updateItem(request,response);
			break;
		case "deleteItem": 
			deleteItem(request,response);
			break;
		default:
			showAllItems(request,response);
		}
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
			
			doGet(request, response);
		}
	
	
	private void deleteItem(HttpServletRequest request, HttpServletResponse response) {
		ItemService itemService = new ItemServiceImp(dataSource);
		Long id =Long.parseLong( request.getParameter("id") );
		itemService.deleteItem(id);
	
	    try {
			showAllItems(request,response);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}


	private void updateItem(HttpServletRequest request, HttpServletResponse response) {
		ItemService itemService = new ItemServiceImp(dataSource);
	    ItemModel item = new ItemModel(Long.parseLong( request.getParameter("itemID") ) ,
	    		request.getParameter("name"),
	    		Double.parseDouble(request.getParameter("price")),
	    		Integer.parseInt(request.getParameter("totalNumber"))  );
	    
	    itemService.updateItem(item);
	    try {
			showAllItems(request,response);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}


	private void addItem(HttpServletRequest request, HttpServletResponse response) {
		
	    ItemService itemService = new ItemServiceImp(dataSource);
	    ItemModel item = new ItemModel();

	    item.setName(request.getParameter("name"));
	    item.setPrice(Double.parseDouble(request.getParameter("price")));
	    item.setTotalNumber(Integer.parseInt(request.getParameter("totalNumber")));

	    Long newItemId = itemService.addItem(item);

	    if (newItemId != null) {
	        System.out.println("New Item ID = " + newItemId);
	        try {
	            request.setAttribute("itemId", newItemId);
//	            response.getWriter("<h1>ITem Saved Successfully</h1>");
	            request.getRequestDispatcher("JSP/add_details.jsp").include(request, response);
	        } catch (ServletException | IOException e) {
	            e.printStackTrace();
	        }
	    } else {
	        
	        response.setContentType("text/html;charset=UTF-8");
	        try {
	            response.getWriter().print("<h3 style='color:red;'>Can't save</h3>");
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }
	}


	private void showAllItems(HttpServletRequest request, HttpServletResponse response) throws IOException {
		
		ItemService itemService = new ItemServiceImp(dataSource);
		DetailsItemService detailsItemService = new DetailsItemServiceImp(dataSource);
		List<ItemModel> items = itemService.getItems();

		System.out.println("DEBUG: Items size = " + (items != null ? items.size() : "null"));

		Map<Long, Boolean> itemHasDetails = new HashMap();
		for (ItemModel item : items) {
		    boolean hasDetails = detailsItemService.existsByItemId(item.getId());
		    itemHasDetails.put(item.getId(), hasDetails);
		}

		System.out.println("DEBUG: Items map asdfgh= " + itemHasDetails );
		request.setAttribute("itemsAttribute", items);
		request.setAttribute("itemHasDetails", itemHasDetails);
		
		try {
			
			request.getRequestDispatcher("/JSP/show-items.jsp").forward(request, response);
		
		} catch (ServletException | IOException e) {
		
			response.getWriter().println("<h3>Error can't get page show-items.jsp </h3>"+ e.getMessage());
		}
		
		
	}


	private void getItemToUpdate(HttpServletRequest request, HttpServletResponse response) {
		
		ItemService itemService = new ItemServiceImp(dataSource);
	    ItemModel item = itemService.getItemById(Long.parseLong( request.getParameter("id") ));
	    
	    request.setAttribute("itemToUpdate", item);
	    try {
            request.getRequestDispatcher("JSP/update_item.jsp").forward(request, response);
        } catch (ServletException | IOException e) {
            e.printStackTrace();
        }
		
	}


	

}
