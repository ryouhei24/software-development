<template>
  <div class="result">
    <p>{{ $t("message.title_result") }}</p>
    <h2>{{ $t("message.label_result_message") }}</h2>
    <p id="result-text">{{ this.$route.query.id }}</p>
    <router-link to="/select">
      <button>{{ $t("message.button_result") }}</button>
    </router-link>
  </div>
</template>
<script>
</script>
<style scoped>
</style>