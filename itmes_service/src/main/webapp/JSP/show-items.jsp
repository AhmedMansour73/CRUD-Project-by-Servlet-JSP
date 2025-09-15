<%@page import="java.util.Map"%>
<%@page import="com.item.model.ItemModel"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<link rel="stylesheet" href="css/bootstrap.min.css">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="css/all.min.css">
	<title>Items Page</title>
</head>
<body>

<div class="container d-flex justify-content-center align-items-center" style="min-height: 100vh;">
    <div class="layer w-75">
        <% 
            List<ItemModel> items = (List<ItemModel>) request.getAttribute("itemsAttribute");
       		 Map<Long, Boolean> itemHasDetails = (Map<Long, Boolean>) request.getAttribute("itemHasDetails");

        %>

        <h1 class="text-center mb-4">Items</h1>

        <table class="table table-bordered table-striped text-center">
            <thead class="table-dark">
                <tr>
                    <th>ID</th>
                    <th>NAME</th>
                    <th>PRICE</th>
                    <th>TOTAL_NUMBER</th>
                    <th>Action</th>
                </tr>
            </thead>
            <tbody>
            <%
                if (items != null && !items.isEmpty()) {
                    for (ItemModel item : items) {
                    	 boolean hasDetails = false;
                    	    if (itemHasDetails != null && itemHasDetails.containsKey(item.getId())) {
                    	        hasDetails = itemHasDetails.get(item.getId());
                    	    }
            %>
                <tr>
                    <td><%= item.getId() %></td>
                    <td><%= item.getName() %></td>
                    <td><%= item.getPrice() %></td>
                    <td><%= item.getTotalNumber() %></td>
                    <td>
                        <a class="btn btn-sm btn-warning" href="ItemsController?action=getItem&id=<%= item.getId() %>">Update</a>
                        <a class="btn btn-sm btn-danger" href="ItemsController?action=deleteItem&id=<%= item.getId() %>">Delete</a>
                        
                        <%-- <a class="btn btn-sm btn-info" href="DetailsController?action=addItemDetails&itemId=<%= item.getId() %>">Add Details</a>
                        <a class="btn btn-sm btn-secondary" href="deleteItem?id=<%= item.getId() %>">Show Details</a>
                         --%>
                        <% if (hasDetails) { %>
				            <a class="btn btn-sm btn-secondary" href="DetailsController?action=getDetailsByItemId&itemId=<%= item.getId() %>">
				                Show Details
				            </a>
				        <% } else { %>
				            <a class="btn btn-sm btn-info" href="DetailsController?action=addItemDetails&itemId=<%= item.getId() %>">
				                Add Details
				            </a>
				        <% } %>
                    </td>
                </tr>
            <%
                    }
                } else {
            %>
                <tr>
                    <td colspan="5" class="text-center text-danger">⚠️ No items found.</td>
                </tr>
            <%
                }
            %>
            </tbody>
        </table>

        <div class="mt-3">
            <a class="btn btn-success w-100" href="index.html">Add Item</a>
        </div>
        
    </div>
</div>


<script src="js/bootstrap.bundle.min.js"></script>
</body>
</html>