<template>
  <div class="hello">
    <p>{{ $t("message.title_top") }}</p>
    <h1 class="title">
      nigiw<span class="highlight">AI</span></h1>
    <br>
    <div class="chat-buttons">
      <router-link to="/chat/大人">
        <button class="chat-btn">{{$t("message.button_go_chat大人")}}</button>
      </router-link>
      <router-link to="/chat/子供">
        <button class="chat-btn">{{$t("message.button_go_chatこども")}}</button>
      </router-link>
  </div>
    </div>
</template>

<script setup lang="ts">
</script>

<style scoped>
.title {
  font-size: 100px;                /* 文字を大きく */
  font-weight: bold;
  color: white;                     /* 背景に映える色 */
  text-shadow: 3px 3px 10px rgba(0,0,0,0.7); /* 見やすく */
  margin-top: 50px;                 /* 上に余白 */
}
.highlight {
  color: #FFD700; /* 好きな色に変更可能（例：ゴールド） */
}
.hello {
  background-image: url('/images/hakubutukan.jpeg'); /* public内の画像を指定 */
  background-size: cover;
  background-repeat: no-repeat;
  background-position: center;
  height: 100vh; /* ページ全体の高さ */
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  text-align: center;
}
.chat-buttons {
  display: flex;
  justify-content: center; /* 中央揃え */
  gap: 20px;              /* ボタン間のスペース */
  margin: 20px 0;
}

.chat-btn {
  padding: 20px 40px;
  font-size: 18px;
  border-radius: 10px;
  background-color: #4CAF50; /* 緑色 */
  color: white;
  border: none;
  cursor: pointer;
}
h3 {
  margin: 40px 0 0;
}
ul {
  list-style-type: none;
  padding: 0;
}
li {
  display: inline-block;
  margin: 0 10px;
}
a {
  color: #42b983;
}
</style>
