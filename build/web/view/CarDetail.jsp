<%-- 
    Document   : CarDetail
    Created on : Nov 8, 2025, 6:13:21 AM
    Author     : admin
--%>



<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %> 
<%@ page import="java.util.Date" %>

<%-- Lấy ngày hôm nay để chặn ngày trong quá khứ --%>
<c:set var="today" value="<%= new java.util.Date() %>" />
<c:set var="todayISO">
    <fmt:formatDate value="${today}" pattern="yyyy-MM-dd" />
</c:set>

<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Chi tiết xe</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/view/style-mioto.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
</head>
<body>

    <%-- ===== HEADER (Thanh điều hướng) ===== --%>
    <header class="navbar">
        <div class="navbar-brand">
            <a href="${pageContext.request.contextPath}/home">CarRental</a> 
        </div>
        <div class="navbar-actions">
            <a href="${pageContext.request.contextPath}/view/login.jsp" class="btn-login">Đăng nhập</a>
        </div>
    </header>

    <div class="detail-container">

        <%-- ==== CỘT BÊN TRÁI (Ảnh và Thông tin) ==== --%>
        <div class="detail-gallery-info">
            <img src="${n.image_url}" alt="${n.modelId.modelName}" class="main-car-image"/>
            <h2>${n.modelId.brand} ${n.modelId.modelName} (${n.modelId.year})</h2>
            
            <div class="car-info-group">
                <p><strong>Loại xe:</strong> ${n.modelId.type}</p>
                <p><strong>Biển số xe:</strong> ${n.licensePlate}</p>
                <p><strong>Trạng thái:</strong> 
                    <span class="status-tag ${n.status}">${n.status}</span>
                </p>
                
                <c:if test="${n.endDate != null}">
                    <p><strong>Ngày kết thúc thuê:</strong> ${n.endDate}</p>
                </c:if>
            </div>

            <div class="car-extra-details">
                <h3>Mô tả</h3>
                <p>Xe cho thuê tối đa ${n.description} ngày.</p>
            </div>
        </div> 

        <%-- ==== CỘT BÊN PHẢI (Hộp Đặt xe) ==== --%>
        <div class="detail-booking-box">
            
            <div class="booking-price">
                <span class="price-amount"><fmt:formatNumber value="${n.dailyRate / 1000}" type="number" maxFractionDigits="0" />K</span>
                <span class="price-unit">/ ngày</span>
            </div>
            <hr>

            <c:choose>
                <%-- Trường hợp 1: Xe KHÔNG SẴN SÀNG (Rented hoặc Pending) --%>
                <c:when test="${n.status != 'Available'}">
                    <div class="message error">
                        Xe này hiện không sẵn sàng để thuê (Đang ở trạng thái: ${n.status}).
                    </div>
                    <c:if test="${n.endDate != null}">
                         <p style="text-align: center; font-weight: bold; margin-top: 15px;">
                             Ngày trả xe dự kiến: ${n.endDate}
                         </p>
                    </c:if>
                </c:when>
                
                <%-- Trường hợp 2: Xe SẴN SÀNG (Available) --%>
                <c:otherwise>
                    <%-- Hiển thị Form đặt xe --%>
                    <form action="${pageContext.request.contextPath}/BookingController" method="post" class="booking-form">
                        
                        <input type="hidden" value="${n.carId}" name="carId">
                        
                        <div class="form-group">
                            <label for="startDate">Ngày nhận xe:</label>
                            <input type="date" id="startDate" name="startDate" required min="${todayISO}">
                        </div>
                        
                        <div class="form-group">
                            <label for="endDate">Ngày trả xe:</label>
                            <input type="date" id="endDate" name="endDate" required min="${todayISO}">
                        </div>

                        <%-- =============================================== --%>
                        <%-- === PHẦN MỚI THÊM (Địa chỉ nhận xe) === --%>
                        <%-- =============================================== --%>
                        <div class="form-group">
                            <label for="deliveryAddress">Địa chỉ nhận xe:</label>
                            <input type="text" id="deliveryAddress" name="deliveryAddress" required 
                                   placeholder="Nhập địa chỉ của bạn...">
                        </div>
                        <%-- === KẾT THÚC PHẦN MỚI THÊM === --%>

                        <button type="submit" class="btn-book-now">Thuê ngay</button>
                    </form>
                    
                    <%-- Hiển thị thông báo (Lỗi hoặc Thành công) --%>
                    <div class="message-container">
                        <c:if test="${error != null}">
                            <div class="message error">${error}</div>
                        </c:if>
                        <c:if test="${success != null}">
                            <div class="message success">${success}</div>
                        </c:if>
                    </div>
                </c:otherwise>
            </c:choose>
            
            <hr style="margin-top: 20px;"> 
            
            <%-- Hộp Chính sách (Nội dung tĩnh) --%>
            <div class="static-policy-box">
                <h4>Chính sách thuê xe</h4>
                <ul>
                    <li><i class="fas fa-check"></i> Phải có Bằng lái xe (còn hạn).</li>
                    <li><i class="fas fa-check"></i> Cấm hút thuốc trên xe.</li>
                    <li><i class="fas fa-check"></i> Hoàn trả xe với bình xăng đầy.</li>
                    <li><i class="fas fa-check"></i> Không sử dụng xe vào mục đích vi phạm pháp luật.</li>
                </ul>
            </div>
            
        </div> 
    </div> 
</body>
</html>
