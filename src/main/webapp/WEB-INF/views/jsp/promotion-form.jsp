<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><c:choose><c:when test="${promotion.id != null}">Sửa khuyến mãi</c:when><c:otherwise>Thêm mới khuyến mãi</c:otherwise></c:choose></title>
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
            max-width: 600px;
            margin: 0 auto;
            background-color: white;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
        }
        h1 {
            margin-bottom: 20px;
            color: #333;
        }
        .form-group {
            margin-bottom: 20px;
        }
        label {
            display: block;
            margin-bottom: 5px;
            font-weight: bold;
            color: #333;
        }
        input[type="text"],
        input[type="number"],
        input[type="date"],
        textarea {
            width: 100%;
            padding: 10px;
            border: 1px solid #ddd;
            border-radius: 4px;
            font-size: 14px;
        }
        .date-input-wrapper {
            position: relative;
        }
        .date-input-wrapper input[type="date"] {
            padding-right: 40px;
        }
        textarea {
            min-height: 100px;
            resize: vertical;
        }
        .error {
            color: #dc3545;
            font-size: 12px;
            margin-top: 5px;
        }
        .error-list {
            background-color: #f8d7da;
            color: #721c24;
            padding: 10px;
            border-radius: 4px;
            margin-bottom: 20px;
        }
        .error-list ul {
            margin-left: 20px;
        }
        .form-actions {
            display: flex;
            gap: 10px;
            margin-top: 20px;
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
        .btn-secondary {
            background-color: #6c757d;
            color: white;
        }
        .btn-secondary:hover {
            background-color: #5a6268;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1><c:choose><c:when test="${promotion.id != null}">Sửa khuyến mãi</c:when><c:otherwise>Thêm mới khuyến mãi</c:otherwise></c:choose></h1>
        
        <c:if test="${not empty errors}">
            <div class="error-list">
                <ul>
                    <c:forEach var="error" items="${errors}">
                        <li>${error}</li>
                    </c:forEach>
                </ul>
            </div>
        </c:if>
        
        <form action="${pageContext.request.contextPath}/promotions/save" method="post">
            <input type="hidden" name="id" value="${promotion.id != null ? promotion.id : ''}">
            
            <div class="form-group">
                <label for="title">Tiêu đề <span style="color: red;">*</span></label>
                <input type="text" id="title" name="title" 
                       value="${promotion.title != null ? promotion.title : ''}" required>
            </div>
            
            <div class="form-group">
                <label for="startDate">Thời gian bắt đầu <span style="color: red;">*</span></label>
                <div class="date-input-wrapper">
                    <input type="date" id="startDate" required>
                </div>
                <input type="hidden" id="startDateHidden" name="startDate">
            </div>
            
            <div class="form-group">
                <label for="endDate">Thời gian kết thúc <span style="color: red;">*</span></label>
                <div class="date-input-wrapper">
                    <input type="date" id="endDate" required>
                </div>
                <input type="hidden" id="endDateHidden" name="endDate">
            </div>
            
            <div class="form-group">
                <label>Loại khuyến mãi <span style="color: red;">*</span></label>
                <div style="display: flex; gap: 20px; margin: 10px 0;">
                    <label style="display: flex; align-items: center; gap: 5px; font-weight: normal; cursor: pointer;">
                        <input type="radio" name="discountType" value="AMOUNT" 
                               ${promotion.discountType == null || promotion.discountType == 'AMOUNT' ? 'checked' : ''}
                               onchange="toggleDiscountInput()" required>
                        <span>Giảm theo số tiền</span>
                    </label>
                    <label style="display: flex; align-items: center; gap: 5px; font-weight: normal; cursor: pointer;">
                        <input type="radio" name="discountType" value="PERCENT" 
                               ${promotion.discountType == 'PERCENT' ? 'checked' : ''}
                               onchange="toggleDiscountInput()" required>
                        <span>Giảm theo phần trăm</span>
                    </label>
                </div>
            </div>
            
            <div class="form-group" id="discountAmountGroup">
                <label for="discountAmount">Mức giảm giá (VNĐ) <span style="color: red;">*</span></label>
                <input type="number" id="discountAmount" name="discountAmount" 
                       value="${promotion.discountAmount != null ? promotion.discountAmount : ''}" 
                       min="10001" step="0.01">
                <div class="error">Mức giảm giá phải lớn hơn 10.000 VNĐ</div>
            </div>
            
            <div class="form-group" id="discountPercentGroup" style="display: none;">
                <label for="discountPercent">Mức giảm giá (%) <span style="color: red;">*</span></label>
                <input type="number" id="discountPercent" name="discountPercent" 
                       value="${promotion.discountPercent != null ? promotion.discountPercent : ''}" 
                       min="1" max="100" step="0.01">
                <div class="error">Mức giảm giá phần trăm phải từ 1% đến 100%</div>
            </div>
            
            <div class="form-group">
                <label for="details">Chi tiết <span style="color: red;">*</span></label>
                <textarea id="details" name="details" required>${promotion.details != null ? promotion.details : ''}</textarea>
            </div>
            
            <div class="form-actions">
                <button type="submit" class="btn btn-primary">
                    <c:choose>
                        <c:when test="${promotion.id != null}">Cập nhật</c:when>
                        <c:otherwise>Thêm mới</c:otherwise>
                    </c:choose>
                </button>
                <a href="${pageContext.request.contextPath}/promotions" class="btn btn-secondary">Quay lại</a>
            </div>
        </form>
    </div>
    
    <script>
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
        
        // Toggle discount input based on type
        function toggleDiscountInput() {
            const discountType = document.querySelector('input[name="discountType"]:checked').value;
            const amountGroup = document.getElementById('discountAmountGroup');
            const percentGroup = document.getElementById('discountPercentGroup');
            const amountInput = document.getElementById('discountAmount');
            const percentInput = document.getElementById('discountPercent');
            
            if (discountType === 'AMOUNT') {
                amountGroup.style.display = 'block';
                percentGroup.style.display = 'none';
                amountInput.required = true;
                percentInput.required = false;
                percentInput.value = '';
            } else {
                amountGroup.style.display = 'none';
                percentGroup.style.display = 'block';
                amountInput.required = false;
                percentInput.required = true;
                amountInput.value = '';
            }
        }
        
        // Khởi tạo giá trị cho date inputs
        document.addEventListener('DOMContentLoaded', function() {
            // Khởi tạo discount type
            toggleDiscountInput();
            
            const startDateInput = document.getElementById('startDate');
            const endDateInput = document.getElementById('endDate');
            const startDateHidden = document.getElementById('startDateHidden');
            const endDateHidden = document.getElementById('endDateHidden');
            
            // Nếu có giá trị từ server (format dd/MM/yyyy), chuyển sang yyyy-MM-dd
            <c:if test="${not empty promotion.formattedStartDate}">
                const startDateValue = '${promotion.formattedStartDate}';
                if (startDateValue) {
                    startDateInput.value = convertToDateInputFormat(startDateValue);
                }
            </c:if>
            
            <c:if test="${not empty promotion.formattedEndDate}">
                const endDateValue = '${promotion.formattedEndDate}';
                if (endDateValue) {
                    endDateInput.value = convertToDateInputFormat(endDateValue);
                }
            </c:if>
            
            // Khi form submit, chuyển đổi format từ yyyy-MM-dd sang dd/MM/yyyy
            document.querySelector('form').addEventListener('submit', function(e) {
                if (startDateInput.value) {
                    const dateParts = startDateInput.value.split('-');
                    if (dateParts.length === 3) {
                        startDateHidden.value = dateParts[2] + '/' + dateParts[1] + '/' + dateParts[0];
                    }
                }
                
                if (endDateInput.value) {
                    const dateParts = endDateInput.value.split('-');
                    if (dateParts.length === 3) {
                        endDateHidden.value = dateParts[2] + '/' + dateParts[1] + '/' + dateParts[0];
                    }
                }
            });
        });
    </script>
</body>
</html>

