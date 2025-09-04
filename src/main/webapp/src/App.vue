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
  padding-top: 10px;
  padding-left: 10px;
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
  right: 30px;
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

</style>
