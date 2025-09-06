<html>
<head>
<%@ include file="./base.jsp"%>
</head>
<body>
	<div class="container mt-4">
		<h3 class="mb-3">Product List</h3>
		<table class="table table-bordered table-striped text-center">
			<thead class="table-dark">
				<tr>
					<th>Product ID</th>
					<th>Product Name</th>
					<th>Product Description</th>
					<th>Price</th>
					<th>Action</th>
				</tr>
			</thead>
			<tbody>
				<c:forEach items="${products}" var="p">
					<tr>
						<td>${p.id}</td>
						<td>${p.name}</td>
						<td>${p.description }</td>
						<td>${p.price}</td>
						<td>
						<a href="update/${p.id}"
							class="btn btn-sm btn-primary me-2"> <i
								class="fa-solid fa-wrench"></i>
						</a> 
						<a href="delete/${p.id}" class="btn btn-sm btn-danger"> <i
								class="fa-solid fa-trash"></i>
						</a></td>
					</tr>
				</c:forEach>
			</tbody>
		</table>

		<!-- Add Product Button -->
		<div class="text-end text-center">
			<button class="btn btn-success">
				<a href="add-product" class="text-white text-decoration-none">Add
					Product</a>
			</button>
		</div>
	</div>


</body>
</html>
