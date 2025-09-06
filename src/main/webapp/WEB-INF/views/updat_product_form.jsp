<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<%@ include file="./base.jsp"%>
</head>
<body>
	<div class="d-flex justify-content-center align-items-center mt-5">
		<div class="card p-4 shadow-sm" style="width: 450px;">
			<h4 class="text-center mb-3">Update Product</h4>

			<!-- Form starts -->
			<form action="${pageContext.request.contextPath}/saveProduct"
				method="post">
				<input type="hidden" name="id" value="${product.id}">

				<div class="mb-2">
					<input type="text" class="form-control" name="name"
						placeholder="Product Name" value="${product.name }" required>
				</div>
				<div class="mb-2">
					<textarea class="form-control" name="description" rows="4"
						placeholder="Description" required>${product.description} </textarea>
				</div>
				<div class="mb-3">
					<input type="number" class="form-control" name="price"
						placeholder="Price" value="${product.price}" required>
				</div>
				<div class="text-center">
					<button type="button" class="btn btn-danger me-2">
						<a href="${pageContext.request.contextPath}/"
							class="text-white text-decoration-none">Back</a>
					</button>
					<button type="submit" class="btn btn-primary">Save</button>
				</div>

			</form>
			<!-- Form ends -->

		</div>
	</div>

</body>
</html>