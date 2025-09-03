<template>
  <div class="edit">
    <p>{{ $t("message.label_knowledge_title") }}</p>
    <input type="text" id="title" v-model="title"/><br>
    <p>{{ $t("message.label_knowledge_content") }}</p>
    <textarea id="content" rows="5" cols="30" v-model="content"/><br>
    <router-link :to="{name: 'List'}" @click="editKnowledge">
      <button>{{ $t("message.label_knowledge_register") }}</button>
    </router-link>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue';
import { useStore } from '@/store';
import { useRoute, useRouter } from 'vue-router';
const store = useStore();
const router = useRouter();
const route = useRoute();
const knowledgeId = parseInt(route.query.id as string, 10);
const title = ref('');
const content = ref('');
onMounted(async () => {
  await store.updateKnowledge();
  const knowledge = store.getKnowledgeById(knowledgeId);
  if (!knowledge) {
    console.log('Knowledge not found for ID:', knowledgeId);
    alert("Knowledge item not found");
    await router.push({ name: 'List' });
    return;
  }
  title.value = knowledge.title;
  content.value = knowledge.description;
});
const editKnowledge = async () => {
      if
      (title.value === '' || content.value === '') {
        alert
        ("Modification failure"
        )
        ;
        return;
      }
      const jsonObj = {
            id: knowledgeId
            ,
            title: title.value
            ,
            description: content.value
            ,
            update_at: new Date()
            ,
          }
      ;
      try
      {
        const response = await fetch
        (store.getBaseUrl + "/kobo6/knowledge/" + knowledgeId,
            {
              method: 'PUT'
              ,
              headers: {'Content-Type': 'application/json'
              ,
            }
            ,
            body: JSON.stringify
      (jsonObj
      )
          ,
      })
        ;
        if (!response.ok) {
          throw new Error
          ('Failed to update knowledge item'
          )
              ;
        }
        const data = await response.json()
        ;
        console.log(data)
        ;
        await store.updateKnowledge()
        ;
        await router.push({ name: 'List' })
        ;
      } catch (error) {
        console.log
        ('error: ' + error)
        ;
      }
    }
;
</script>

<style scoped>
</style>
