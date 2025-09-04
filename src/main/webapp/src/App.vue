<template>
  <div id="app">
    <header>
      <p>
        <router-link to="/">
          <a>kobo6Intro</a>
        </router-link>
        <button id="button-lang" @click="lang()">{{ $t("message.button_language") }}</button>
      </p>
    </header>
    <div id="header"></div>
    <router-view id="main"/>
  </div>
</template>

<script setup lang="ts">
import { useI18n } from "vue-i18n";
const { locale } = useI18n();
const lang = () => {
  if (locale.value === 'en') {
    locale.value = 'ja';
  } else if (locale.value === 'ja') {
    locale.value = 'en';
  }
};
</script>

<style>
#app {
  font-family: Avenir, Helvetica, Arial, sans-serif;
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
  text-align: center;
  color: #2c3e50;
  margin-top: 60px;
}

header {
  background-color: lightgray;
  color: #00b4b4;
  height: 60px;
  padding: 0 25px; /* 上下のpaddingをなくし、左右の余白に変更 */
  display: flex;
  align-items: center; /* 要素を垂直方向に中央揃え */
  justify-content: space-between; /* 要素を両端に配置 */
}

body , html {
  height: 100%;
}
#header {
  background-color: #3c9c9c;
  text-align: center;
  width: 100%;
  height: 10px;
}
#main {
  margin-top: 30px;
  text-align: center;
}
.header-link {
  color: inherit; /* 親要素(header)の文字色を継承 */
  text-decoration: none; /* 下線を削除 */
  font-size: 1.5rem;
  font-weight: bold;
}
/* 各ボタン */
button {
  background-color: #04848c;
  color: #fff;
  margin-top: 10px;
  margin-bottom: 10px;
}

button:hover {
  background-color: #ecf4f4;
  color: #04848c;
}
#button-lang {
  position: absolute;
}
/* ジャンケンセレクトボックス */
select {
  margin-top: 30px;
  width: 20%;
}
/* 勝敗結果テキスト */

#result-text {
  font-size: xx-large;
  font-weight: bold;
  color: #364e96;
}

.lang-btn {
  padding: 15px 30px;
  font-size: 1.2rem;
  cursor: pointer;
  background-color: #28a745;
  color: white;
  border: none;
  border-radius: 5px;
  /* Flexboxで中央揃えになったため、margin-topは不要 */
  margin: 0;
  transition: background-color 0.3s ease;
}
.lang-btn:hover {
  background-color: #218838;
}
</style>
