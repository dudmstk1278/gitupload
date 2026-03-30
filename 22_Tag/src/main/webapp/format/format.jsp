
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>


<html>
<head>
    <title>Title</title>
</head>
<body>
<h1>format jsp 영역~~~</h1>
${a}
<hr>
<fmt:formatNumber value="${a}"></fmt:formatNumber>
<hr>
<fmt:formatNumber value="${a}" type="currency" currencySymbol="$"></fmt:formatNumber>
<hr>
<fmt:formatNumber value="${b}" />
<hr>
<fmt:formatNumber value="${b}" type="percent" />
<hr>
<fmt:formatNumber value="${b}" pattern="0.00000" />
<hr>
<fmt:formatNumber value="${b}" pattern="#.#####" />
<hr>
<fmt:formatNumber value="${b}" pattern="0,00.000" />
<hr>
<fmt:formatNumber value="${b}" pattern="#,##.###" />
<hr>
<fmt:formatNumber value="${c}" pattern="#,##.00" />
<hr>
${d}
<hr>
<fmt:formatDate value="${d}" />
<hr>
<fmt:formatDate value="${d}" type="date" dateStyle="short" />
<hr>
<fmt:formatDate value="${d}" type="date" dateStyle="long" />
<hr>
<fmt:formatDate value="${d}" type="time" timeStyle="short"  />
<hr>
<fmt:formatDate value="${d}" type="time" timeStyle="long" />
<hr>
<fmt:formatDate value="${d}" type="both" dateStyle="long" timeStyle="short" />
<hr>
<fmt:formatDate value="${d}" pattern="yyyy-MM-dd / hh:mm" />

<div>
    <hr>

    <c:forEach items="${menus}" var="menu" varStatus="st">
        <div  style="display: flex; gap: 15px; margin-bottom: 5px;">
            <div>${st.count}</div>

            <div>${menu.name}</div>

            <div>
                <fmt:formatNumber value="${menu.price}" pattern="₩ #,###.00" />
            </div>

            <div>
                <fmt:formatDate value="${d}" pattern="yyyy-MM-dd" />
            </div>
        </div>
    </c:forEach>

<%--    위의 코드는 JSTL(JSP Standard Tag Library)을 활용하여--%>
<%--    리스트 데이터를 반복 출력하고, 숫자와 날짜의 형식을 예쁘게 가공하는 패턴--%>

<%--    items="${menus}": Java(Controller나 Model)에서 전달받은 menus라는 이름의--%>
<%--    리스트(ArrayList 등)를 가져와서 반복문을 돌리겠다는 뜻--%>

<%--    var="menu": 반복문이 한 바퀴 돌 때마다 리스트 안의 요소(Menu 객체)를--%>
<%--    하나씩 꺼내어 menu라는 변수명으로 부르겠다는 의미--%>

<%--    varStatus="st": 현재 반복문의 상태 정보(몇 번째 반복인지 등)를 담은 객체를--%>
<%--    st라는 이름으로 사용하겠다는 선언--%>

<%--    HTML 요소들을 가로로 나란히 배치하기 위해 CSS display: flex;를 사용--%>

<%--    st.count는 1부터 시작하여 1씩 증가하는 숫자를 출력--%>
<%--    참고로 st.index를 쓰면 0부터 시작(0, 1, 2...)하므로, 보통 화면에 번호를 매길 때는 count를 많이 씁니다.--%>
<%--    리스트에서 꺼낸 객체 menu의 name 속성을 화면에 출력--%>

<%--    숫자를 원하는 형식의 문자로 바꿔주는 fmt 태그--%>
<%--    value="${menu.price}": 포맷을 적용할 원본 숫자입니다. (예: 1000)--%>

<%--    pattern="₩ #,##0.00":--%>
<%--    ₩  : 원화 기호와 공백을 앞에 붙입니다.--%>

<%--    #,##0 : 세 자리마다 콤마(,)를 찍어줍니다.--%>

<%--    .00 : 소수점 아래 두 자리까지 무조건 표시합니다. 값이 딱 떨어져도 .00이 붙습니다.--%>

<%--    결과 예시: 1000 ➔ ₩ 1,000.00--%>

<%--    날짜 포맷팅: <fmt:formatDate>--%>
<%--    value="${d}": 포맷을 적용할 원본 날짜 데이터--%>
<%--    ${menu.d}가 아니라 ${d}입니다. 즉, 이 날짜는 반복되는 메뉴 객체 안에 있는 데이터가 아니라,--%>
<%--    Java 쪽에서 request.setAttribute("d", date);로 따로 넘겨준 공통 날짜 데이터를 가져와서--%>
<%--    모든 줄에 동일하게 출력하고 있다는 것을 의미--%>

<%--    pattern="yyyy-MM-dd": 연도 4자리(yyyy), 월 2자리(MM), 일 2자리(dd) 형식으로 출력합니다. --%>
<%--    (예: 2026-03-17)--%>

</div>

</body>
</html>
