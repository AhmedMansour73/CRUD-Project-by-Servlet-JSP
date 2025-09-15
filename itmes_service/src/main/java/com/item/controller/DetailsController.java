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
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

import javax.sql.DataSource;

import com.item.model.ItemDetails;
import com.item.model.ItemModel;
import com.item.service.DetailsItemService;
import com.item.service.ItemService;
import com.item.serviceImp.DetailsItemServiceImp;
import com.item.serviceImp.ItemServiceImp;


@WebServlet("/DetailsController")
public class DetailsController extends HttpServlet {
	
	@Resource(name = "jdbc/itemsConnection")
	private DataSource dataSource; 
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.setContentType("text/html; charset=UTF-8");  // response.setHeader("Content-Type", "text/html; charset=UTF-8");
        
		PrintWriter out = response.getWriter();
        String action = request.getParameter("action");
        
        if(Objects.isNull(action))
        {
        	action ="showAllItemsDetails";
        }

        switch (action) {
		case "getDetailsByItemId": 
			getDetailsByItemId(request,response);
			break;
		case "getDetailsById": 
			getItemDetailsToUpdate(request,response);
			break;
		case "showAllItemsDetails": 
			showAllItemsDetails(request,response);
			break;
		case "addItemDetails": 
			addItemDetails(request,response);
			break;
		case "updateItemDetails": 
			updateItemDetails(request,response);
			break;
		case "deleteItemDetails": 
			deleteItemDetails(request,response);
			break;
		default:
			showAllItemsDetails(request,response);
		}
	}

	

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
			
			doGet(request, response);
		}
	
	
	private void deleteItemDetails(HttpServletRequest request, HttpServletResponse response) {
		DetailsItemService detailsItemService = new DetailsItemServiceImp(dataSource);
	    
		detailsItemService.deleteItemDetails(Long.parseLong( request.getParameter("detailsId") ) );
	    
	    try {
	    	showAllItemsDetails(request,response);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}


	private void updateItemDetails(HttpServletRequest request, HttpServletResponse response) {
		DetailsItemService detailsItemService = new DetailsItemServiceImp(dataSource);
		ItemDetails itemDetails = new ItemDetails(Long.parseLong( request.getParameter("detailsId") ),
				request.getParameter("manufacturer"),
				LocalDate.parse(request.getParameter("productionDate")),
				LocalDate.parse(request.getParameter("expirationDate")) ,
	    		request.getParameter("description"));
	    
		detailsItemService.updateItemDatelis(itemDetails);
	    
	    try {
	    	showAllItemsDetails(request,response);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}


	private void addItemDetails(HttpServletRequest request, HttpServletResponse response) {
		DetailsItemService detailsItemService = new DetailsItemServiceImp(dataSource);
		 ItemDetails itemDetails = new ItemDetails();

		 
		 if((request.getParameter("manufacturer") == null || request.getParameter("manufacturer").isEmpty()) ||
				    (request.getParameter("productionDate") == null || request.getParameter("productionDate").isEmpty()) ||
				    (request.getParameter("expirationDate") == null || request.getParameter("expirationDate").isEmpty()) ||
				    (request.getParameter("description") == null || request.getParameter("description").isEmpty())){
			 try {
				request.getRequestDispatcher("JSP/add_details.jsp").forward(request, response);
				return;
			} catch (IOException | ServletException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} 
		 }
		 
		 itemDetails.setManufacturer(request.getParameter("manufacturer"));
		 itemDetails.setProductionDate(LocalDate.parse( request.getParameter("productionDate") ));
		 itemDetails.setExpirationDate(LocalDate.parse(request.getParameter("expirationDate")));
		 itemDetails.setDescription(request.getParameter("description"));
		 if(request.getParameter("itemId") == null || request.getParameter("itemId").isEmpty()) {
			    throw new IllegalArgumentException("Item ID is required");
			}
		 itemDetails.setItemId(Long.parseLong( request.getParameter("itemId")) );
		 
		 boolean addResult = detailsItemService.addItemDetails(itemDetails);
		 System.out.println(addResult);
		 if(addResult) {
			 try {
				 response.sendRedirect("ItemsController?action=viewAll");

			
			 } catch ( IOException e) {
		            e.printStackTrace();
		        }
		 }else {
			 response.setContentType("text/html;charset=UTF-8");
		        try {
		            response.getWriter().print("<h3 style='color:red;'>Can't save</h3>");
		        } catch (IOException e) {
		            e.printStackTrace();
		        }
		 }
	}


	private void showAllItemsDetails(HttpServletRequest request, HttpServletResponse response) throws IOException {
		DetailsItemService detailsItemService = new DetailsItemServiceImp(dataSource);
		 List<ItemDetails> itemDetails = detailsItemService.getItemsDetails() ;
		 System.out.println("DEBUG: Items Details size = " + (itemDetails != null ? itemDetails.size() : "null"));

			
			request.setAttribute("detailsAttribute", itemDetails);
			try {
				
				request.getRequestDispatcher("/JSP/show_details.jsp").forward(request, response);
			
			} catch (ServletException | IOException e) {
			
				response.getWriter().println("<h3>Error can't get page show-details.jsp </h3>"+ e.getMessage());
			}
		
	}


	private void getDetailsByItemId(HttpServletRequest request, HttpServletResponse response) {
		DetailsItemService detailsItemService = new DetailsItemServiceImp(dataSource);
		ItemDetails itemDetails = detailsItemService.getDetailsByItemId( Long.parseLong( request.getParameter("itemId") ) );
	    
	    request.setAttribute("details", itemDetails);
	    try {
            request.getRequestDispatcher("JSP/show_detailSForItem.jsp").forward(request, response);
        } catch (ServletException | IOException e) {
            e.printStackTrace();
        }
		
	}


	private void getItemDetailsToUpdate(HttpServletRequest request, HttpServletResponse response) {
		DetailsItemService detailsItemService = new DetailsItemServiceImp(dataSource);
		ItemDetails itemDetails = detailsItemService.getDetailsById( Long.parseLong( request.getParameter("details_id_fromView") ) );
	    
	    request.setAttribute("detailsToUpdate", itemDetails);
	    try {
            request.getRequestDispatcher("JSP/update_details.jsp").forward(request, response);
        } catch (ServletException | IOException e) {
            e.printStackTrace();
        }
		
	}

}
