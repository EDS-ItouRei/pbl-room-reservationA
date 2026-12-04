<!--アカウント登録用webページ-->
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<head>
    <meta charset="UTF-8">
    <title>アカウント登録</title>
</head>

<body>

    <h1>アカウント登録</h1>

    <form action="accountRegister" method="post">

        <!-- 氏名 -->
        <p>
            <label for="name">氏名：</label>
            <input type="text"
                   id="name"
                   name="name"
                   maxlength="20"
                   required>
        </p>

        <!-- メールアドレス -->
        <p>
            <label for="mail">メールアドレス：</label>
            <input type="email"
                   id="mail"
                   name="mail"
                   maxlength="100"
                   required>
        </p>

        <!-- パスワード -->
        <p>
            <label for="password">パスワード：</label>
            <input type="password"
                   id="password"
                   name="password"
                   maxlength="30"
                   required>
        </p>

        <!-- パスワード確認 -->
        <p>
            <label for="passwordConfirm">パスワード（確認）：</label>
            <input type="password"
                   id="passwordConfirm"
                   name="passwordConfirm"
                   maxlength="30"
                   required>
        </p>

        <!-- ロール -->
        <p>
            <label for="role">ロール：</label>
            <select id="role" name="role" required>
                <option value="1">総務</option>
                <option value="2" selected>一般</option>
                <option value="99">管理者</option>
            </select>
        </p>

        <!-- 登録ボタン -->
        <p>
            <button type="submit">登録</button>
        </p>

    </form>

</body>
</html>