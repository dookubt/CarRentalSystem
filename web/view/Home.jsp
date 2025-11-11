<%-- 
    Document   : Home
    Created on : Nov 8, 2025, 3:58:39 AM
    Author     : admin
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %> 

<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Tìm xe</title>
    <%-- 
      1. Link đến file CSS mới (bạn sẽ tạo ở Bước 2)
         (Giả sử bạn đặt file CSS này trong thư mục /view)
    --%>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/view/style-mioto.css">
</head>
<body>

    <%-- ===== HEADER (Thanh điều hướng) ===== --%>
    <header class="navbar">
        <div class="navbar-brand">
            <%-- Dẫn về trang chủ (servlet /home hoặc /carlist) --%>
            <a href="${pageContext.request.contextPath}/HomeC">CarRental</a> 
        </div>
        <div class="navbar-actions">
            <a href="${pageContext.request.contextPath}/view/login.jsp" class="btn-login">Đăng nhập</a>
        </div>
    </header>

    <%-- ===== BỐ CỤC 2 CỘT ===== --%>
    <div class="main-container">
        
        <%-- ==== 1. CỘT BỘ LỌC (BÊN TRÁI) ==== --%>
        <aside class="filter-sidebar">
            <h3>Bộ lọc</h3>
            
            <div class="filter-group">
                <h4>Giá thuê (theo ngày)</h4>
                <%-- Đây là các mục giữ chỗ (placeholder), bạn có thể làm chức năng sau --%>
                <input type="range" min="300000" max="2000000" class="price-slider">
                <p>Giá: 300.000đ - 2.000.000đ</p>
            </div>
            
            <div class="filter-group">
                <h4>Hãng xe</h4>
                <ul>
                    <li><label><input type="checkbox"> Toyota</label></li>
                    <li><label><input type="checkbox"> Mazda</label></li>
                    <li><label><input type="checkbox"> Honda</label></li>
                </ul>
            </div>
            
            <div class="filter-group">
                <h4>Loại xe</h4>
                <ul>
                    <li><label><input type="checkbox"> Sedan (4-5 chỗ)</label></li>
                    <li><label><input type="checkbox"> SUV (5-7 chỗ)</label></li>
                </ul>
            </div>
        </aside>
        
        <%-- ==== 2. CỘT DANH SÁCH XE (BÊN PHẢI) ==== --%>
        <main class="car-listing">
            
            <%-- Hiển thị tổng số xe tìm thấy --%>
            <h2>Tìm thấy ${carList.size()} xe</h2>
            
            <%-- Bắt đầu lưới (Grid) chứa các xe --%>
            <div class="car-grid">
                
                <%-- Bắt đầu vòng lặp JSTL (biến 'n' giống như của bạn) --%>
                <c:forEach var="n" items="${carList}">
                
                    <%-- Đây là 1 thẻ (card) xe --%>
                    <div class="car-card-mioto">
                        <%-- Link đến trang chi tiết (CarDetail) --%>
                        <a href="CarDetail?id=${n.carId}" class="card-link">
                            
                            <div class="card-image">
                                <img src="${n.image_url}" alt="${n.modelId.modelName}">
                                
                                <%-- 
                                  Hiển thị trạng thái (Available, Rented, Pending)
                                  Đây là phần Mioto không có, nhưng bạn có
                                --%>
                                <c:if test="${n.status != 'Available'}">
                                    <span class="status-badge">${n.status}</span>
                                </c:if>
                            </div>
                            
                            <div class="card-content">
                                <%-- Tên xe (ví dụ: Toyota Vios) --%>
                                <h4 class="car-name">${n.modelId.brand} ${n.modelId.modelName}</h4>
                                
                                <%-- Các thẻ tag (Loại xe và Năm) --%>
                                <div class="car-tags">
                                    <span>${n.modelId.type}</span>
                                    <span>${n.modelId.year}</span>
                                </div>
                                
                                <%-- Địa chỉ (dữ liệu này bạn chưa có trong 'Car', tôi để tạm) --%>
                                <p class="car-location">Hà Nội</p> 
                                
                                <%-- Giá xe (định dạng 700K giống Mioto) --%>
                                <div class="card-price">
                                    <span class="price-amount">
                                        <%-- Chia cho 1000 để thành 'K' --%>
                                        <fmt:formatNumber value="${n.dailyRate / 1000}" type="number" maxFractionDigits="0" />K
                                    </span>
                                    <span class="price-unit">/ ngày</span>
                                </div>
                            </div>
                        </a>
                    </div>
                </c:forEach>
                <%-- Kết thúc vòng lặp --%>
                
            </div>
        </main>
    </div>

</body>
</html>
