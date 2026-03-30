<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSP - Hello World</title>
    <link rel="stylesheet" href="index.css">
</head>
<body>

<div class="add-res">
    <form action="" method="post" enctype="multipart/form-data">
        <input type="text" name="name" placeholder="name"> <br>
        <input type="text" name="place" placeholder="place"> <br>
        <input type="file" name="img"> <br>
        <button>Add</button>
    </form>

</div>



<hr>

<div class="res-wrap">
<c:forEach items="${restaurants}" var="r">
    <div class="res-card">
        <div style="position: relative">
            <img src="upload/${r.img}"><button onclick="delRes('${r.no}')" style="position: absolute; top: 0;right: 0">x</button></div>
        <div>${r.name} <button onclick="upResName('${r.no}', '${r.name}')">edit</button> </div>
        <div>${r.place}</div>
    </div>
</c:forEach>
</div>

<script>
    function upResName(nn, nameee){
        let name = prompt('edit name?', nameee);

        if(name != "" && name != null){
            location.href = 'up?pk=' + nn + '&n=' + name;
            //요청을 날리자, 목적지는 up
        }
    }

    function delRes(nooo){
        let ok = confirm('Are you sure you want to delete?');
        if(ok){
            location.href = 'del?no=' + nooo;
            //확인했을때만 요청을 날린다.
        }
    }

</script>
</body>
</html>