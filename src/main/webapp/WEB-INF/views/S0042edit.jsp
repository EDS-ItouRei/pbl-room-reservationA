<<<<<<< HEAD
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <!DOCTYPE html>
    <html>

    <head>
        <meta charset="UTF-8">
        <title>アカウント詳細編集</title>
    </head>

    <body>

        <h1>アカウント詳細編集</h1>
        <p>アカウント情報を編集します。パスワードは入力した場合のみ変更されます。</p>

        <form action="editConfirm" method="post">

            <label for="name">氏名</label><br>
            <input type="text" id="name" name="name" required><br>

            <label for="email">メールアドレス</label><br>
            <input type="email" id="email" name="email" required><br>

            <label for="password">パスワード（変更する場合のみ）</label><br>
            <input type="password" id="password" name="password"><br>

            <label for="passwordConfirm">パスワード（確認）</label><br>
            <input type="passwordConfirm" id="passwordConfirm" name="passwordConfirm" placeholder="空欄の場合は変更なし"><br>

            <label for="role">ロール</label><br>
            <select name="role" id="role" required>
                <option value="2">一般</option>
                <option value="1">総務</option>
                <option value="99">管理者</option>
            </select>
            <br>
            <p>総務が総務・一般のアカウントを編集する場合、選択肢は「総務」「一般」だけになる（管理者への昇格はできない）。変更前が管理者のアカウントでは現在値として「管理者」も表示され、総務・一般への降格を選べる。管理者が0人になる変更はできない。
            </p>
            <br>
            <button>更新</button>
            <a href="/accounts?action=search">キャンセル</a>

        </form>


    </body>

    </html>
