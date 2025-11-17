<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Danh sách khuyến mãi</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }
        body {
            font-family: Arial, sans-serif;
            padding: 20px;
            background-color: #f5f5f5;
        }
        .container {
            max-width: 1200px;
            margin: 0 auto;
            background-color: white;
            padding: 20px;
            border-radius: 8px;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
        }
        h1 {
            margin-bottom: 20px;
            color: #333;
        }
        .header-actions {
            display: flex;
            justify-content: space-between;
            align-items: flex-end;
            margin-bottom: 20px;
            gap: 10px;
            flex-wrap: wrap;
        }
        .btn {
            padding: 10px 20px;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            text-decoration: none;
            display: inline-block;
            font-size: 14px;
        }
        .btn-primary {
            background-color: #007bff;
            color: white;
        }
        .btn-primary:hover {
            background-color: #0056b3;
        }
        .btn-edit {
            background-color: #28a745;
            color: white;
            padding: 5px 10px;
            font-size: 12px;
        }
        .btn-delete {
            background-color: #dc3545;
            color: white;
            padding: 5px 10px;
            font-size: 12px;
        }
        .search-form {
            display: flex;
            gap: 10px;
            align-items: flex-end;
            flex-wrap: wrap;
        }
        .search-form-group {
            display: flex;
            flex-direction: column;
            gap: 5px;
        }
        .search-form-group label {
            font-size: 12px;
            font-weight: bold;
            color: #333;
        }
        .search-form input {
            padding: 8px;
            border: 1px solid #ddd;
            border-radius: 4px;
        }
        .date-input-wrapper {
            position: relative;
        }
        .date-input-wrapper input[type="date"] {
            padding-right: 35px;
        }
        .search-form button {
            padding: 8px 15px;
            background-color: #007bff;
            color: white;
            border: none;
            border-radius: 4px;
            cursor: pointer;
        }
        .search-form button:hover {
            background-color: #0056b3;
        }
        .btn-clear-search {
            background-color: #dc3545 !important;
            color: white !important;
        }
        .btn-clear-search:hover {
            background-color: #c82333 !important;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }
        th, td {
            padding: 12px;
            border-left: 1px solid #ddd;
        }
        th:first-child, td:first-child {
            border-left: none;
        }
        th {
            background-color: #007bff;
            color: white;
            font-weight: bold;
            text-align: center;
        }
        td {
            text-align: left;
        }
        tbody tr:nth-child(odd) {
            background-color: white;
        }
        tbody tr:nth-child(even) {
            background-color: #f5f5f5;
        }
        tbody tr:hover {
            background-color: #e3f2fd;
        }
        .message {
            padding: 10px;
            margin-bottom: 20px;
            border-radius: 4px;
            background-color: #d4edda;
            color: #155724;
        }
        .modal {
            display: none;
            position: fixed;
            z-index: 1000;
            left: 0;
            top: 0;
            width: 100%;
            height: 100%;
            background-color: rgba(0,0,0,0.5);
        }
        .modal-content {
            background-color: white;
            margin: 15% auto;
            padding: 20px;
            border-radius: 8px;
            width: 400px;
            text-align: center;
        }
        .modal-buttons {
            margin-top: 20px;
            display: flex;
            gap: 10px;
            justify-content: center;
        }
        .btn-yes {
            background-color: #dc3545;
            color: white;
        }
        .btn-no {
            background-color: #6c757d;
            color: white;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>Danh sách khuyến mãi</h1>
        
        <c:if test="${param.message == 'success'}">
            <div class="message">Thao tác thành công!</div>
        </c:if>
        
        <c:if test="${not empty errors}">
            <div style="background-color: #f8d7da; color: #721c24; padding: 10px; border-radius: 4px; margin-bottom: 20px;">
                <strong>Lỗi:</strong>
                <ul style="margin: 5px 0 0 20px;">
                    <c:forEach var="error" items="${errors}">
                        <li>${error}</li>
                    </c:forEach>
                </ul>
            </div>
        </c:if>
        
        <div class="header-actions">
            <a href="${pageContext.request.contextPath}/promotions/form" class="btn btn-primary">Thêm khuyến mãi</a>
            
            <form action="${pageContext.request.contextPath}/promotions/search" method="get" class="search-form" id="searchForm">
                <div class="search-form-group">
                    <label for="searchDiscountAmount">Mức giảm giá (VNĐ)</label>
                    <input type="number" id="searchDiscountAmount" name="discountAmount" placeholder="Số tiền" 
                           value="${searchDiscountAmount}" step="0.01" min="0">
                </div>
                <div class="search-form-group">
                    <label for="searchDiscountPercent">Mức giảm giá (%)</label>
                    <input type="number" id="searchDiscountPercent" name="discountPercent" placeholder="Phần trăm" 
                           value="${searchDiscountPercent}" step="0.01" min="0" max="100">
                </div>
                <div class="search-form-group">
                    <label for="searchStartDate">Thời gian bắt đầu</label>
                    <div class="date-input-wrapper">
                        <input type="date" id="searchStartDate" value="">
                    </div>
                    <input type="hidden" id="searchStartDateHidden" name="startDate">
                </div>
                <div class="search-form-group">
                    <label for="searchEndDate">Thời gian kết thúc</label>
                    <div class="date-input-wrapper">
                        <input type="date" id="searchEndDate" value="">
                    </div>
                    <input type="hidden" id="searchEndDateHidden" name="endDate">
                </div>
                <div class="search-form-group">
                    <label>&nbsp;</label>
                    <button type="submit">Tìm kiếm</button>
                </div>
                <div class="search-form-group">
                    <label>&nbsp;</label>
                    <a href="${pageContext.request.contextPath}/promotions" class="btn btn-clear-search">Xóa tìm kiếm</a>
                </div>
            </form>
        </div>
        
        <table>
            <thead>
                <tr>
                    <th>Tiêu đề</th>
                    <th>Thời gian bắt đầu</th>
                    <th>Thời gian kết thúc</th>
                    <th>Mức giảm giá</th>
                    <th>Chi Tiết</th>
                    <th>Sửa</th>
                    <th>Xóa</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="promotion" items="${promotions}">
                    <tr>
                        <td>${promotion.title}</td>
                        <td>${promotion.formattedStartDate}</td>
                        <td>${promotion.formattedEndDate}</td>
                        <td>${promotion.formattedDiscount}</td>
                        <td>${promotion.details}</td>
                        <td>
                            <a href="${pageContext.request.contextPath}/promotions/form?id=${promotion.id}" class="btn btn-edit">Sửa</a>
                        </td>
                        <td>
                            <button onclick="confirmDelete(${promotion.id}, '<c:out value="${promotion.title}" escapeXml="true" />')" class="btn btn-delete">Xóa</button>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty promotions}">
                    <tr>
                        <td colspan="7" style="text-align: center;">Không có dữ liệu</td>
                    </tr>
                </c:if>
            </tbody>
        </table>
    </div>
    
    <!-- Modal xác nhận xóa -->
    <div id="deleteModal" class="modal">
        <div class="modal-content">
            <h3>Xác nhận xóa</h3>
            <p id="deleteMessage"></p>
            <div class="modal-buttons">
                <form id="deleteForm" method="post" style="display: inline;">
                    <input type="hidden" name="id" id="deleteId">
                    <button type="submit" class="btn btn-yes">Yes</button>
                </form>
                <button onclick="closeModal()" class="btn btn-no">No</button>
            </div>
        </div>
    </div>
    
    <script>
        function confirmDelete(id, title) {
            document.getElementById('deleteId').value = id;
            // Escape single quotes trong title
            const escapedTitle = title.replace(/'/g, "\\'");
            document.getElementById('deleteMessage').textContent = 'Bạn có muốn xóa Chương trình khuyến mãi ' + escapedTitle + '?';
            document.getElementById('deleteForm').action = '${pageContext.request.contextPath}/promotions/delete';
            document.getElementById('deleteModal').style.display = 'block';
        }
        
        function closeModal() {
            document.getElementById('deleteModal').style.display = 'none';
        }
        
        window.onclick = function(event) {
            const modal = document.getElementById('deleteModal');
            if (event.target == modal) {
                closeModal();
            }
        }
        
        // Chuyển đổi format từ dd/MM/yyyy sang yyyy-MM-dd cho date input
        function convertToDateInputFormat(dateStr) {
            if (!dateStr) return '';
            const parts = dateStr.split('/');
            if (parts.length === 3) {
                const day = parts[0].padStart(2, '0');
                const month = parts[1].padStart(2, '0');
                const year = parts[2];
                return year + '-' + month + '-' + day;
            }
            return dateStr;
        }
        
        // Khởi tạo giá trị cho date picker khi load trang
        document.addEventListener('DOMContentLoaded', function() {
            const searchStartDateInput = document.getElementById('searchStartDate');
            const searchEndDateInput = document.getElementById('searchEndDate');
            const searchStartDateHidden = document.getElementById('searchStartDateHidden');
            const searchEndDateHidden = document.getElementById('searchEndDateHidden');
            
            // Nếu có giá trị từ server (format dd/MM/yyyy), chuyển sang yyyy-MM-dd
            <c:if test="${not empty searchStartDate}">
                const startDateValue = '${searchStartDate}';
                if (startDateValue) {
                    searchStartDateInput.value = convertToDateInputFormat(startDateValue);
                }
            </c:if>
            
            <c:if test="${not empty searchEndDate}">
                const endDateValue = '${searchEndDate}';
                if (endDateValue) {
                    searchEndDateInput.value = convertToDateInputFormat(endDateValue);
                }
            </c:if>
            
            // Khi form submit, chuyển đổi format từ yyyy-MM-dd sang dd/MM/yyyy
            document.getElementById('searchForm').addEventListener('submit', function(e) {
                if (searchStartDateInput.value) {
                    const dateParts = searchStartDateInput.value.split('-');
                    if (dateParts.length === 3) {
                        searchStartDateHidden.value = dateParts[2] + '/' + dateParts[1] + '/' + dateParts[0];
                    }
                }
                
                if (searchEndDateInput.value) {
                    const dateParts = searchEndDateInput.value.split('-');
                    if (dateParts.length === 3) {
                        searchEndDateHidden.value = dateParts[2] + '/' + dateParts[1] + '/' + dateParts[0];
                    }
                }
            });
        });
    </script>
</body>
</html>

