<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Murach - Cảm ơn bạn</title>
    <link rel="stylesheet" href="main.css" type="text/css">
    <style>
        main {
            max-width: 600px;
            margin: 30px auto;
            background: #fff;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
        }

        main h1 {
            color: #008080;
            text-align: center;
            margin-bottom: 20px;
        }

        .success-message {
            background-color: #e8f5e9;
            border: 1px solid #c8e6c9;
            color: #388e3c;
            padding: 15px;
            border-radius: 4px;
            margin-bottom: 20px;
            font-weight: bold;
            text-align: center;
        }

        .icon-check {
            color: #4caf50;
            font-size: 24px;
            margin-right: 10px;
        }

        section {
            background-color: #fafafa;
            border: 1px solid #ddd;
            border-radius: 5px;
            padding: 20px;
            margin: 20px 0;
        }

        article {
            display: flex;
            justify-content: space-between;
            margin: 10px 0;
            border-bottom: 1px solid #eee;
            padding-bottom: 10px;
        }

        article:last-child {
            border-bottom: none;
        }

        article dt {
            font-weight: bold;
            color: #555;
            width: 40%;
            margin: 0;
        }

        article dd {
            color: #333;
            word-break: break-all;
            width: 60%;
            text-align: right;
            margin: 0;
        }

        .button-group {
            text-align: center;
            margin-top: 30px;
        }

        .return-btn {
            display: inline-block;
            padding: 10px 30px;
            background-color: #008080;
            color: #fff;
            text-decoration: none;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            font-weight: bold;
            transition: background-color 0.3s;
            margin: 5px;
        }

        .return-btn:hover {
            background-color: #006666;
        }

        .info-intro {
            text-align: center;
            color: #666;
            margin: 15px 0;
        }

        .status-yes {
            color: #4caf50;
        }

        .status-no {
            color: #d32f2f;
        }
    </style>
</head>

<body>
<header>
    <img src="image/Murach_image.jpg" alt="Murach Logo">
</header>

<main>
    <article class="success-message">
        <span class="icon-check">✓</span>Cảm ơn bạn đã đăng ký!
    </article>

    <h1>Thông tin của bạn đã được lưu</h1>

    <p class="info-intro">Dưới đây là thông tin bạn vừa cung cấp:</p>

    <section>
        <article>
            <dt>Tên:</dt>
            <dd>${user.firstName} ${user.lastName}</dd>
        </article>

        <article>
            <dt>Email:</dt>
            <dd>${user.email}</dd>
        </article>

        <c:if test="${not empty user.dateOfBirth}">
            <article>
                <dt>Ngày sinh:</dt>
                <dd>${user.dateOfBirth}</dd>
            </article>
        </c:if>

        <c:if test="${not empty user.source}">
            <article>
                <dt>Bạn biết về chúng tôi từ:</dt>
                <dd>${user.source}</dd>
            </article>
        </c:if>

        <article>
            <dt>Quan tâm nhận thông báo:</dt>
            <dd>
                <c:choose>
                    <c:when test="${user.interestedInAnnouncements}">
                        <span class="status-yes">✓ Có</span>
                    </c:when>
                    <c:otherwise>
                        <span class="status-no">✗ Không</span>
                    </c:otherwise>
                </c:choose>
            </dd>
        </article>

        <article>
            <dt>Nhận email thông báo:</dt>
            <dd>
                <c:choose>
                    <c:when test="${user.interestedInEmailAnnouncements}">
                        <span class="status-yes">✓ Có</span>
                    </c:when>
                    <c:otherwise>
                        <span class="status-no">✗ Không</span>
                    </c:otherwise>
                </c:choose>
            </dd>
        </article>

        <c:if test="${not empty user.preferredContact}">
            <article>
                <dt>Liên hệ qua:</dt>
                <dd>
                    <c:choose>
                        <c:when test="${user.preferredContact == 'email'}">Email hoặc thư</c:when>
                        <c:when test="${user.preferredContact == 'emailonly'}">Chỉ email</c:when>
                        <c:when test="${user.preferredContact == 'post'}">Thư</c:when>
                        <c:otherwise>${user.preferredContact}</c:otherwise>
                    </c:choose>
                </dd>
            </article>
        </c:if>
    </section>

    <p style="text-align: center; margin: 20px 0; color: #666;">
        Để đăng ký một email khác, vui lòng nhấn nút "Quay lại" hoặc sử dụng nút Back trong trình duyệt.
    </p>

    <div class="button-group">
        <form action="emailList" method="get" style="display: inline;">
            <input type="hidden" name="action" value="join">
            <input type="submit" value="← Quay lại" class="return-btn">
        </form>
    </div>
</main>

<footer>
    &copy; 2025 Murach Publishing. All rights reserved.
</footer>

</body>
</html>