<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<%@ include file="header.html" %>

<style>
    main {
        max-width: 600px;
        margin: 2em auto;
    }

    section {
        background: #fff;
        padding: 1.5em;
        border-radius: 10px;
        box-shadow: 0 4px 10px rgba(0,0,0,0.1);
    }

    /* Gộp toàn bộ style lặp lại vào đây */
    section article {
        border: 1px solid #ccc;
        padding: 0.8em 1em;
        border-radius: 6px;
        margin-bottom: 1em;
        background: #fafafa;
    }

    dt {
        font-weight: bold;
        color: #555;
    }
</style>

<main>

    <h1>Đăng ký thành công!</h1>
    <p style="text-align:center; color:#555;">
        Dưới đây là thông tin bạn đã gửi:
    </p>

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
            <dt>Nhận thông báo:</dt>
            <dd>
                <c:choose>
                    <c:when test="${user.interestedInEmailAnnouncements}">Có (✓)</c:when>
                    <c:otherwise>Không (✗)</c:otherwise>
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

    <footer style="text-align:center; margin-top:2em;">
        <form action="emailList" method="get">
            <input type="hidden" name="action" value="join">
            <button id="submit">← Quay lại</button>
        </form>
    </footer>

</main>

<%@ include file="footer.html" %>
