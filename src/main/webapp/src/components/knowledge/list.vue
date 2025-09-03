<template>
  <div class=“list”>
    <p>{{ $t("message.title_knowledge_list") }}</p>
    <router-link to="/list/add">
    <button>{{ $t("message.label_knowledge_add") }}</button>
    </router-link>
    <table border=“1px” align=“center”>
      <thead>
      <tr>
        <th>{{ $t("message.label_knowledge_title") }}</th>
        <th>{{ $t("message.label_knowledge_content") }}</th>
        <th>{{ $t("message.label_knowledge_createAt") }}</th>
        <th>{{ $t("message.label_knowledge_updateAt") }}</th>
        <th>{{ $t("message.label_knowledge_edit") }}</th>
        <th>{{ $t("message.label_knowledge_delete") }}</th>
      </tr>
      </thead>
      <tbody>
      <tr v-for="k in knowledgeList" :key="k.id">
        <td>{{ k.title }}</td>
        <td>{{k.description}}</td>
        <td>{{ k.create_at ? formatMoment(k.create_at,"YYYY/MM/DD HH:mm:ss") : null
          }}</td>
        <td>{{ k.update_at ? formatMoment(k.update_at,"YYYY/MM/DD HH:mm:ss") : null
          }}</td>
        <td width=“5%”>
          <router-link :to="{ name: 'Edit', query:{id:k.id}}">
            <button>{{ $t("message.label_knowledge_edit") }}</button>
          </router-link>
        </td>
        <td width="5%">
          <router-link :to="{ name: ''}" @click="deleteKnowledge(k)">
            <button>{{ $t("message.label_knowledge_delete") }}</button>
          </router-link>
        </td>
      </tr>
      </tbody>
    </table>
  </div>
</template>

<script setup lang="ts">
import {Knowledge, useStore} from '@/store';
import { computed, onMounted } from 'vue';
import moment from 'moment';
const store = useStore();
const knowledgeList = computed(() =>
    store.getKnowledge);
const formatMoment = (date: string, format: string) =>
{
  return moment(date).format(format);
};
onMounted(async () => {
  await store.updateKnowledge();
  console.log(store.getKnowledge);
});
const { getBaseUrl, updateKnowledge } = useStore();
const deleteKnowledge = (knowledge: Knowledge) => {
  fetch(`${getBaseUrl}/kobo6/knowledge/${knowledge.id}`, {
    method: 'DELETE',
    headers: {
      'Content-Type': 'application/json',
    },
  })
      .then(response => response.json())
      .then(data => {
        console.log(data);
        updateKnowledge();
      })
      .catch(error => {
        console.log('error: ' + error);
        updateKnowledge();
      });
};
</script>

<style scoped>
</style>
