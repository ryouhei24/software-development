<template>
  <div class="result-container">
    <h2>クイズ終了！</h2>
    <p class="score-text">あなたのスコアは {{ score }} / {{ totalQuestions }} です。</p>
    <p v-if="score === totalQuestions" class="perfect-score">
      満点です！すごい！🎉
    </p>

      <button @click="$router.back()" class="submit-button">戻る</button>

  </div>

</template>

<script lang="ts">
import { defineComponent } from 'vue';

export default defineComponent({
  name: 'QuizResult',
  props: {
    score: {
      type: Number,
      required: true,
    },
    totalQuestions: {
      type: Number,
      required: true,
    },
  },
});
</script>

<style scoped>
.result-container {
  padding: 20px;
  background-color: #e9ecef;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  text-align: center;
}
.score-text {
  font-size: 1.5rem;
  margin: 15px 0;
}
.perfect-score {
  font-size: 1.8rem;
  color: #ffc107;
  animation: pulse 1.5s infinite;
}
@keyframes pulse {
  0% { transform: scale(1); }
  50% { transform: scale(1.05); }
  100% { transform: scale(1); }
}

.submit-button {
  padding: 15px 30px;
  font-size: 1.2rem;
  cursor: pointer;
  background-color: #28a745;
  color: white;
  border: none;
  border-radius: 5px;
  margin-top: 20px;
  transition: background-color 0.3s ease;
}
</style>