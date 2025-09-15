<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
	<link rel="stylesheet" href="css/bootstrap.min.css">
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <!-- <link rel="stylesheet" href="css/all.min.css">
    <link rel="stylesheet" href="css/Style.css"> -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.min.css">
    <title> Item Details</title>
</head>
<body>
	
	<div class="container mt-3">
	<div class="start-template">
	
    <h2>You Can Add Item Details</h2>
    <form action="DetailsController" method="Get" >

        <!-- detailsId (auto-generated, so hidden) -->
        <input type="hidden" id="detailsId" name="detailsId">

        <!-- Manufacturer -->
        <label for="manufacturer">Manufacturer</label>
        <input type="text" class="form-control mb-3" id="manufacturer" name="manufacturer" 
               placeholder="Enter manufacturer name" required>
     
      	<div class="row">
			  <div class="col-md-6">
			    <!-- Production Date -->
			    <label for="productionDate">Production Date</label>
			    <input type="date" class="form-control mb-3" id="productionDate" name="productionDate" required>
			  </div>
			
			  <div class="col-md-6">
			    <!-- Expiration Date -->
			    <label for="expirationDate">Expiration Date</label>
			    <input type="date" class="form-control mb-3" id="expirationDate" name="expirationDate" required>
			  </div>
			</div>
			
			       
        <!-- Description -->
        <label for="description">Description</label>
        <textarea class="form-control mb-3" id="description" name="description" rows="3"
                  placeholder="Write details about the item" requerd></textarea>

        <!-- Item ID (foreign key) -->
        <label for="itemId">Item ID</label>
        <input type="number" class="form-control mb-3" id="itemId" name="itemId" value="${itemId != null ? itemId : param.itemId}" readonly>

        <!-- Hidden action -->
        <input type="hidden" name="action" value="addItemDetails">

        <!-- Submit button -->
        <button class="btn btn-success d-block w-100" id="addDetailsBtn">Add Item Details</button>
    </form>
</div>
</div>

<div class="container mt-3 mb-5">
    <div class="row">
        <div class="col-md-6">
            <a class="btn btn-secondary w-100" href="DetailsController?action=viewAll">View Item Details</a>
        </div>
        <div class="col-md-6">
            <a class="btn btn-info w-100" href="ItemsController?action=cancel">Not Add Details</a>
        </div>
        
        <!--  <div class="col-md-4">
           <button class="btn btn-primary w-100" onclick="window.location.replace('index.html')">
			    Not Add Details
		   </button>
        </div> -->
        
    </div>
</div>

<!--  <script src="js/bootstrap.bundle.min.js"></script> -->
<script src="${pageContext.request.contextPath}/js/bootstrap.bundle.min.js"></script>
</body>
</html>