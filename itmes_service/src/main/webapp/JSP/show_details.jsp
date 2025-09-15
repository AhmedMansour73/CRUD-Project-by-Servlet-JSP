<%@page import="com.item.model.ItemDetails"%>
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
	<title>Item Details</title>
</head>
<body>

<div class="container d-flex justify-content-center align-items-center" style="min-height: 100vh;">
    <div class="layer w-75">
        <% 
            List<ItemDetails> detailsList = (List) request.getAttribute("detailsAttribute");
        %>

        <h1 class="text-center mb-4">Item Details</h1>

        <table class="table table-bordered table-striped text-center">
            <thead class="table-dark">
                <tr>
                    <th>ID</th>
                    <th>Manufacturer</th>
                    <th>Production Date</th>
                    <th>Expiration Date</th>
                    <th>Description</th>
                    <th>Item ID (FK)</th>
                    <th>Action</th>
                </tr>
            </thead>
            <tbody>
            <%
                if (detailsList != null && !detailsList.isEmpty()) {
                    for (ItemDetails detail : detailsList) {
            %>
                <tr>
                    <td><%= detail.getDetailsId() %></td>
                    <td><%= detail.getManufacturer() %></td>
                    <td><%= detail.getProductionDate() %></td>
                    <td><%= detail.getExpirationDate() %></td>
                    <td><%= detail.getDescription() %></td>
                    <td><%= detail.getItemId() %></td>
                    <td>
                        <a class="btn btn-sm btn-warning" href="DetailsController?action=getDetailsById&details_id_fromView=<%= detail.getDetailsId() %>">Update</a>
                        <a class="btn btn-sm btn-danger" href="DetailsController?action=deleteItemDetails&detailsId=<%= detail.getDetailsId() %>">Delete</a>
                    </td>
                </tr>
            <%
                    }
                } else {
            %>
                <tr>
                    <td colspan="7" class="text-center text-danger">⚠️ No details found.</td>
                </tr>
            <%
                }
            %>
            </tbody>
        </table>

       <!--  <div class="mt-3">
            <a class="btn btn-success w-100" href="JSP/add_details.jsp">Add Item Details</a>
        </div> -->
    </div>
</div>

<script src="js/bootstrap.bundle.min.js"></script>
</body>
</html>
