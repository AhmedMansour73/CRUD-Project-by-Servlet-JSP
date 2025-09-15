<%@page import="com.item.model.ItemDetails"%>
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
            ItemDetails itemdetalis = (ItemDetails) request.getAttribute("detailsToUpdate");
		    out.print(itemdetalis.getDetailsId());
        %>
<div class="container mt-3">
	<div class="start-template">
	
    <h2>You Can Add Item Details</h2>
    <form action="DetailsController" method="Get" >

		<!-- item ID -->
        <label for="itemId">Item ID (for item not details)</label>
        <input type="text" class="form-control mb-3" id="itemId" name="itemId"  value="${detailsToUpdate.itemId }" readonly>
        
        <!-- Detalis ID -->
        <label for="detailsId">Item ID (for item not details)</label>
        <input type="hidden" class="form-control mb-3" id="detailsId" name="detailsId"  value="${detailsToUpdate.detailsId }" >

        <!-- Manufacturer -->
        <label for="manufacturer">Manufacturer</label>
        <input type="text" class="form-control mb-3" id="manufacturer" name="manufacturer"  value="${detailsToUpdate.manufacturer }" required>
     
      	<div class="row">
			  <div class="col-md-6">
			    <!-- Production Date -->
			    <label for="productionDate">Production Date</label>
			    <input type="date" class="form-control mb-3" id="productionDate" name="productionDate" value="${detailsToUpdate.productionDate }" required>
			  </div>
			
			  <div class="col-md-6">
			    <!-- Expiration Date -->
			    <label for="expirationDate">Expiration Date</label>
			    <input type="date" class="form-control mb-3" id="expirationDate" name="expirationDate"  value="${detailsToUpdate.expirationDate }" required>
			  </div>
			</div>
			
			       
        <!-- Description -->
        <label for="description">Description</label>
        <textarea class="form-control mb-3" id="description" name="description" rows="3" required>${detailsToUpdate.description}</textarea>


        <!-- Hidden action -->
        <input type="hidden" name="action" value="updateItemDetails">

        <!-- Submit button -->
        <button class="btn btn-success d-block w-100" id="addDetailsBtn">Update Item Details</button>
    </form>
</div>
</div>

<script src="js/bootstrap.bundle.min.js"></script>

</body>
</html>