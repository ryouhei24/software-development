<template>
  <div class="result-container">
    <h2>クイズ終了！</h2>
    <p class="score-text">あなたのスコアは {{ score }}点です!!</p>
    <div v-if="score === 100" class="result-score">
      満点!! 景品ゲットおめでとう!
      この画面を写真で撮って受付に見せよう<br>
      景品を手に入れよう!!
    </div>
    <div v-else class="result-score">
      この画面を写真で撮って受付に見せて<br>
      景品を手に入れよう!!
    </div>
    <div class="answers-review">
      <h3>解答と解説</h3>
      <div v-for="(question, index) in questions" :key="index" class="answer-block">
        <p class="question-text"><strong>問題 {{ index + 1 }}:</strong> {{ question.question }}</p>
        <div class="answer-details">
          <p>あなたの回答:
            <span :class="{'correct': isCorrect(index), 'incorrect': !isCorrect(index)}">
              {{ getUserAnswer(index) }}
            </span>
          </p>
          <p>正解:
            <span class="correct">{{ getCorrectAnswer(index) }}</span>
          </p>
        </div>
      </div>
    </div>

      <button @click="$router.back()" class="submit-button">戻る</button>

  </div>

</template>

<script lang="ts">
import { defineComponent ,PropType } from 'vue';
interface Answer {
  text: string;
  isCorrect: boolean;
}

interface Question {
  id: number;
  question: string;
  answers: Answer[];
}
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
    questions: {
      type: Array as PropType<Question[]>,
      required: true,
    },
    userAnswers: {
      type: Array as PropType<number[]>,
      required: true,
    },
  },

  methods: {
    getUserAnswer(questionIndex: number): string {
      const selectedIndex = this.userAnswers[questionIndex];
      if (selectedIndex === -1) {
        return "未回答";
      }
      return this.questions[questionIndex].answers[selectedIndex].text;
    },
    // 引数と返り値の型を定義
    getCorrectAnswer(questionIndex: number): string {
      const correctAnswer = this.questions[questionIndex].answers.find((answer: Answer) => answer.isCorrect);
      return correctAnswer ? correctAnswer.text : '正解が見つかりません';
    },
    // 引数と返り値の型を定義
    isCorrect(questionIndex: number): boolean {
      const selectedIndex = this.userAnswers[questionIndex];
      const answer = this.questions[questionIndex].answers[selectedIndex];
      return answer ? answer.isCorrect : false;
    }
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
.result-score {
  font-size: 1.8rem;
  color: #0000FF;
  animation: pulse 1.5s infinite;
  white-space: pre-wrap;
}

@keyframes pulse {
  0% { transform: scale(1); }
  50% { transform: scale(1.05); }
  100% { transform: scale(1); }
}

.answers-review {
  text-align: left;
  margin-top: 30px;
  padding-top: 20px;
  border-top: 2px solid #ccc;
}
.answer-block {
  margin-bottom: 20px;
  padding: 15px;
  border-radius: 8px;
  background-color: #f1f1f1;
}
.question-text {
  font-weight: bold;
  margin-bottom: 10px;
}
.answer-details {
  font-size: 0.9rem;
  line-height: 1.6;
}
.correct {
  color: #28a745;
  font-weight: bold;
}
.incorrect {
  color: #dc3545;
  font-weight: bold;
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