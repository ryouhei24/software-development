<template>
  <div class="hello">
    <p>{{ $t("message.title_top") }}</p>
    <h1>{{ $t("message.label_index_message") }}</h1>
    <router-link to="/select">
      <button>{{ $t("message.button_go_jyanken") }}</button>
    </router-link>
    <br>
    <router-link to="/list">
      <button>{{$t("message.label_knowledge_list")}}</button>
    </router-link>
    <router-link to="/Quiz">
      <button>クイズ画面に遷移</button>
    </router-link>

  </div>
</template>

<script setup lang="ts">
</script>

<style scoped>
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
