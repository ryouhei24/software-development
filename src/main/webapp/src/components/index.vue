<template>
  <div class="hello">
    <p>{{ $t("message.title_top") }}</p>
    <h1>{{ $t("message.label_index_message") }}</h1>

    <br>
    <div class="chat-buttons">
      <router-link to="/chat大人">
        <button class="chat-btn">{{$t("message.button_go_chat大人")}}</button>
      </router-link>
      <router-link to="/chatこども">
        <button class="chat-btn">{{$t("message.button_go_chatこども")}}</button>
      </router-link>
    </div>

    <router-link to="/結果発表">
      <button>{{$t("message.button_go_結果発表")}}</button>
    </router-link>
    <router-link to="/chat">
      <button>chat画面に遷移</button>
    </router-link>
  </div>
</template>

<script setup lang="ts">
</script>

<style scoped>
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
