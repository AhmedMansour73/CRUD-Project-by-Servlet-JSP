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
	<title>Items Page</title>
</head>
<body>

<div class="container d-flex justify-content-center align-items-center" style="min-height: 100vh;">
    <div class="layer w-75">
        <% 
        ItemDetails detalis = (ItemDetails) request.getAttribute("details");
       		
        %>

        <h1 class="text-center mb-4">Item Details</h1>

        <table class="table table-bordered table-striped text-center">
            <thead class="table-dark">
                <tr>
                    <th>DETAILS_ID</th>
                    <th>MANUFACTURER</th>
                    <th>PRODUCTION_DATE</th>
                    <th>EXPIRATION_DATE</th>
                    <th>Description</th>
                    <th>Item ID (FK)</th>
                    
                </tr>
            </thead>
            <tbody>
           
                <tr>
                    <td><%= detalis.getDetailsId() %></td>
                    <td><%= detalis.getManufacturer() %></td>
                    <td><%= detalis.getProductionDate() %></td>
                    <td><%= detalis.getExpirationDate() %></td>
                    <td><%= detalis.getDescription() %></td>
                    <td><%= detalis.getItemId() %></td>
                    
                </tr>
                    
            </tbody>
        </table>
        <div class="container mt-3 mb-5">
		    	<div class="row">
				        <div class="col-md-6">
				            <a class="btn btn-warning w-100" href="DetailsController?action=viewAll">Update Item Details</a>
				        </div>
				        <div class="col-md-6">
				            <a class="btn btn-danger w-100" href="ItemsController?action=cancel">Delete Item Details</a>
				        </div>
		         
		   		 </div>
		</div>
    </div>
</div>




<script src="js/bootstrap.bundle.min.js"></script>
</body>
</html>