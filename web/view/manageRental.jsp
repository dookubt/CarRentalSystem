<%-- 
    Document   : MannageRental
    Created on : Nov 11, 2025, 8:35:58 AM
    Author     : phida
--%>

Java

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %> 

<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Rental Manager</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
        <script src="https://kit.fontawesome.com/48a04e355d.js" crossorigin="anonymous"></script>
        
        <script>
            // JavaScript để sắp xếp
            document.addEventListener("DOMContentLoaded", () => {
                const getCellValue = (tr, idx) => tr.children[idx].innerText || tr.children[idx].textContent;
                const comparer = (idx, asc) => (a, b) =>
                        ((v1, v2) =>
                            v1 !== '' && v2 !== '' && !isNaN(v1) && !isNaN(v2) ? v1 - v2 : v1.toString().localeCompare(v2)
                        )(getCellValue(asc ? a : b, idx), getCellValue(asc ? b : a, idx));
                document.querySelectorAll('th[data-sort]').forEach(th => th.addEventListener('click', function () {
                    const table = th.closest('table');
                    const indicator = this.querySelector(".sort-indicator");
                    document.querySelectorAll('.sort-indicator').forEach(ind => ind.textContent = '');
                    Array.from(table.querySelectorAll('tbody > tr'))
                            .sort(comparer(Array.from(th.parentNode.children).indexOf(th), this.asc = !this.asc))
                            .forEach(tr => table.querySelector('tbody').appendChild(tr));
                    indicator.textContent = this.asc ? '↑' : '↓';
                }));
            });
        </script>
        
        <style>
            /* CSS Giao diện (Đã làm đẹp) */
            body {
                display: flex;
                min-height: 100vh;
                flex-direction: column;
                background-color: #f8f9fa; 
            }
            .content {
                margin-left: 250px; 
                padding: 20px;
                width: calc(100% - 250px);
            }
            .table-container {
                background: #ffffff;
                border-radius: 8px;
                box-shadow: 0 4px 12px rgba(0,0,0,0.05);
                padding: 20px;
            }
            .table {
                border-collapse: collapse; 
            }
            .table th, .table td {
                vertical-align: middle;
                text-align: left; 
                padding: 1rem; 
                border: none; 
            }
            .table th.text-center, .table td.text-center {
                text-align: center;
            }
            .table thead th {
                background-color: #f8f9fa;
                color: #495057;
                font-weight: 600;
                border-bottom: 2px solid #dee2e6;
            }
            .table tbody tr {
                border-bottom: 1px solid #dee2e6;
            }
            .table tbody tr:last-child {
                border-bottom: none;
            }
            .car-cell {
                display: flex;
                align-items: center;
            }
            .car-cell img {
                margin-right: 15px;
                border-radius: 5px;
            }
            .no-data {
                text-align: center;
                font-size: 18px;
                color: #6c757d;
            }
            .sort-indicator {
                margin-left: 5px;
                font-size: 12px;
            }
            .actions-btn {
                display: flex;
                gap: 5px;
                justify-content: center;
            }
            /* CSS cho các nút (dùng chung cho <a> và <button>) */
            .actions-btn .btn-info { background-color: #e2f3ff; color: #0d6efd; border: none; }
            .actions-btn .btn-info:hover { background-color: #cbe7ff; }
            .actions-btn .btn-success { background-color: #d1e7dd; color: #0f5132; border: none; }
            .actions-btn .btn-success:hover { background-color: #b1dfc4; }
            .actions-btn .btn-danger { background-color: #f8d7da; color: #842029; border: none; }
            .actions-btn .btn-danger:hover { background-color: #f1b0b7; }
            
            /* Đảm bảo button trong form nhỏ giống link */
            .actions-btn form {
                display: inline;
            }
            .actions-btn button {
                width: 32px;
                height: 32px;
                display: inline-flex;
                align-items: center;
                justify-content: center;
                padding: 0;
            }
            
            .pagination {
                margin-top: 20px;
                justify-content: center; 
            }
            .pagination .btn {
                margin: 2px;
            }
        </style>
    </head>
    <body>
        <jsp:include page="template/owner_sidebar.jsp" />

        <div class="content">
            <h2>Rental Manager</h2>
            
            <%-- Hiển thị thông báo (nếu có) --%>
            <c:if test="${not empty sessionScope.message}">
                <div class="alert alert-info alert-dismissible fade show" role="alert">
                    ${sessionScope.message}
                    <button type-="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
                </div>
                <%-- Xóa message sau khi hiển thị --%>
                <c:remove var="message" scope="session" />
            </c:if>

            <div class="table-container"> 
                <table class="table table-hover" id="rentalTable"> 
                    
                    <thead> 
                        <tr>
                            <th>#</th>
                            <th>Car</th>
                            <th data-sort="customer">Customer <span class="sort-indicator"></span></th>
                            <th data-sort="startdate">Start Date <span class="sort-indicator"></span></th>
                            <th data-sort="enddate">End Date <span class="sort-indicator"></span></th>
                            <th data-sort="total">Total Amount <span class="sort-indicator"></span></th>
                            <th data-sort="status" class="text-center">Status <span class="sort-indicator"></span></th>
                            <th class="text-center">Action</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="r" items="${rentalList}" varStatus="status">
                            <tr>
                                <td>${status.index + 1}</td>
                                <td>
                                    <div class="car-cell"> 
                                        <img src="${r.car.image_url}" class="img-thumbnail" alt="${r.car.modelId.modelName}" style="width: 80px; height: 80px; object-fit: cover;">
                                        <div>
                                            <strong>${r.car.modelId.brand} ${r.car.modelId.modelName}</strong>
                                        </div>
                                    </div>
                                </td>
                                <td>${r.user.fullname}</td>
                                <td>${r.startDate}</td>
                                <td>${r.endDate}</td>
                                
                                <td>
                                    <fmt:formatNumber value="${r.totalAmount}" type="number" minFractionDigits="0" /> đ
                                </td>
                                
                                <td class="text-center"> 
                                    <c:choose>
                                        <c:when test="${r.status == 'Pending'}">
                                            <span class="badge bg-warning">Pending</span>
                                        </c:when>
                                        <c:when test="${r.status == 'Confirmed'}">
                                            <span class="badge bg-success">Confirmed</span>
                                        </c:when>
                                        <c:when test="${r.status == 'Rented'}">
                                            <span class="badge bg-primary">Rented</span>
                                        </c:when>
                                        <c:when test="${r.status == 'Completed'}">
                                            <span class="badge bg-secondary">Completed</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="badge bg-danger">${r.status}</span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                                
                                <td class="actions-btn text-center"> 
                                    <a href="rentalDetail?id=${r.bookingId}" class="btn btn-info btn-sm" title="View Details">
                                        <i class="fas fa-eye"></i>
                                    </a>

                                    <c:if test="${r.status == 'Pending'}">
                                        
                                        <%-- Action trỏ đến URL của Controller (ví dụ: /rentalForm) --%>
                                        <form action="${pageContext.request.contextPath}/RentalFormController" method="POST">
                                            <input type="hidden" name="action" value="updateStatus">
                                            <input type="hidden" name="bookingId" value="${r.bookingId}">
                                            <input type="hidden" name="status" value="Confirmed">
                                            <button type="submit" class="btn btn-success btn-sm" title="Confirm"
                                                    onclick="return confirm('Are you sure you want to confirm this rental?');">
                                                <i class="fas fa-check"></i>
                                            </button>
                                        </form>
                                        
                                        <form action="${pageContext.request.contextPath}/RentalFormController" method="POST">
                                            <input type="hidden" name="action" value="updateStatus">
                                            <input type="hidden" name="bookingId" value="${r.bookingId}">
                                            <input type="hidden" name="status" value="Cancelled">
                                            <button type="submit" class="btn btn-danger btn-sm" title="Cancel"
                                                    onclick="return confirm('Are you sure you want to cancel this rental?');">
                                                <i class="fas fa-times"></i>
                                            </button>
                                        </form>
                                        
                                    </c:if>
                                </td>
                            </tr>
                        </c:forEach>
                        <c:if test="${empty rentalList}">
                            <tr>
                                <td colspan="8" class="no-data">No rentals found.</td>
                            </tr>
                        </c:if>
                    </tbody>
                </table>
            </div> 

            <div class="pagination mt-4">
                <c:if test="${currentPage > 1}">
                    <%-- Link phân trang (action của Controller + ?page=...) --%>
                    <a href="${pageContext.request.contextPath}/RentalFormController?page=${currentPage - 1}" class="btn btn-secondary">Previous</a>
                </c:if>

                <c:forEach var="i" begin="1" end="${totalPages}">
                    <a href="${pageContext.request.contextPath}/RentalFormController?page=${i}" class="btn ${i == currentPage ? 'btn-primary' : 'btn-light'}">${i}</a>
                </c:forEach>

                <c:if test="${currentPage < totalPages}">
                    <a href="${pageContext.request.contextPath}/RentalFormController?page=${currentPage + 1}" class="btn btn-secondary">Next</a>
                </c:if>
            </div>
        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js" crossorigin="anonymous"></script>
    </body>
</html>
