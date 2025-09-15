<%@page import="com.item.model.ItemModel"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
	<link rel="stylesheet" href="css/bootstrap.min.css">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="css/all.min.css">
<title>Insert title here</title>
</head>
<body>
		<% 
            ItemModel item = (ItemModel) request.getAttribute("itemToUpdate");
		    out.print(item.getId());
        %>
        
      <div class="container mt-3">
		<div class="start-templat">
		<h1>Update  Item</h1>
		<form action="ItemsController" method="GET" >
		
		<!--Item ID  as text in name -->
		<label for="ID">Item ID </label>
        <input type="number" class="form-control mb-3" id="ID" name="itemID" value="${itemToUpdate.id}" readonly>
		
		<!-- Update  Item Name  as text in name -->
		<label for="Name">Name </label>
        <input type="text" class="form-control mb-3" id="Name" name="name" value="${itemToUpdate.name }" required>	
		
		<label for="Price">Price</label>
        <input type="number" class="form-control mb-3" id="Price" name="price" value="${itemToUpdate.price }" required >  
        
        <!-- get  total_number  -->
      
		<label for="TotalNumber">Total Number</label>
		<input type="number" class="form-control mb-3"  id="TotalNumber" name="totalNumber" value="${itemToUpdate.totalNumber}" required>
		
			 <!-- Hidden field to tell servlet the action -->
    	<input type="hidden" name="action" value="updateItem">
        
        <button  class="btn btn-success d-block w-100" id="addBtn">Update Item</button>
        
		</form>		
	</div>
</div>

<script src="js/bootstrap.bundle.min.js"></script>
</body>
</html>