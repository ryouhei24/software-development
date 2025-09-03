<template>
  <div class="add">
    <p>{{ $t("message.label_knowledge_title") }}</p>
    <input v-model="title" type="text"/><br>
    <p>{{ $t("message.label_knowledge_content") }}</p>
    <textarea v-model="content" rows="5" cols="30"/><br>
    <router-link :to="{ name: 'List' }" @click="createKnowledge">
      <button>{{ $t("message.label_knowledge_register") }}</button>
    </router-link>
  </div>
</template>

<script setup lang="ts">
import {useStore} from "@/store";
import {ref} from "vue";
const {getBaseUrl, updateKnowledge} = useStore();
const title = ref("");
const content = ref("");
const createKnowledge = async () => {
  const jsonObj = {
    title: title.value,
    description: content.value,
    create_at: new Date(),
    update_at: "",
  };
  if (!title.value || !content.value) {
    alert("Creation failure");
    return;
  }
  fetch(getBaseUrl + "/kobo6/knowledge/", {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
      },
      body: JSON.stringify(jsonObj),
  })
      .then(response => {
      console.log(response);
      updateKnowledge();
  })
      .catch(error => {
        console.log('error: ' + error);
      });
};
</script>

<style scoped>
</style>
