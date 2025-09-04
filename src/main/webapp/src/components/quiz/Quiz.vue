<template>
  <div class="quiz-container">
    <div v-if="!quizIsFinished">
      <div v-for="(question, questionIndex) in allQuestions" :key="question.id" class="question-block">
        <h2 class="question-title">問題 {{ questionIndex + 1 }}</h2>
        <p class="question">{{ question.question }}</p>
        <div class="answers">
          <button
              v-for="(answer, answerIndex) in question.answers"
              :key="answerIndex"
              v-on:click="selectAnswer(questionIndex, answerIndex)"
              :class="['answer-button', { 'selected': myAnswers[questionIndex] === answerIndex }]"
          >
            {{ answer.text }}
          </button>
        </div>
      </div>
      <button @click="submitMyAnswers" class="submit-button">回答を送信</button>
    </div>
    <div v-else>
      <QuizResult :score="myScore" :totalQuestions="allQuestions.length" :questions="allQuestions" :user-answers="myAnswers"/>
    </div>
  </div>

</template>

<script>
// QuizDataとQuizResultのインポートはそのまま
import { quizData } from '../../QuizData';
import QuizResult from './QuizResult.vue';

export default {
  name: 'Quiz',
  components: {
    QuizResult,
  },
  data() {
    return {
      // Vueのデータプロパティに直接状態を定義
      allQuestions: quizData,
      quizIsFinished: false,
      myScore: 0,
      myAnswers: Array(quizData.length).fill(-1), // 選択した回答のインデックスを保存
    };
  },
  methods: {
    // ユーザーが回答を選択したときの処理
    selectAnswer(questionIndex, answerIndex) {
      // 配列を直接変更して、選択した回答を記録
      this.myAnswers[questionIndex] = answerIndex;
    },
    // 回答を送信したときの処理
    submitMyAnswers() {
      let correctCount = 0;
      // スコアを0にリセット
      this.myScore = 0;
      this.allQuestions.forEach((question, questionIndex) => {
        const selectedIndex = this.myAnswers[questionIndex];
        // ユーザーの回答が正解かどうかを確認
        if (selectedIndex !== -1 && question.answers[selectedIndex].isCorrect) {
          correctCount++;
        }
      });
      this.myScore = Math.floor((correctCount / this.allQuestions.length) * 100);
      // クイズを終了
      this.quizIsFinished = true;
    },
  },
};
</script>

<style scoped>
.quiz-container {
  max-width: 600px;
  margin: 40px auto;
  padding: 20px;
  background-color: #f9f9f9;
  border-radius: 8px;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
  text-align: center;
  font-family: 'Arial', sans-serif;
}
.question-block {
  margin-bottom: 30px;
  /* 背景画像 */
  background-image: url('/images/quiz.jpeg'); /* public/images に配置 */
  background-size: cover;      /* ブロックいっぱいに画像 */
  background-repeat: no-repeat;
  background-position: center;

  /* 枠と文字の見やすさ調整 */
  border-radius: 8px;
  padding: 20px;
  color: white;                /* 文字が背景に埋もれないように */
  text-shadow: 1px 1px 4px rgba(0,0,0,0.7);
}

.question-block {
  position: relative; /* オーバーレイ用 */
  margin-bottom: 30px;
  border-radius: 8px;
  overflow: hidden;  /* オーバーレイをはみ出させない */
  background-image: url('/images/quiz.jpeg');
  background-size: cover;
  background-repeat: no-repeat;
  background-position: center;
  padding: 20px;
  color: white;
}

.question-block::before {
  content: '';
  position: absolute;
  top: 0; left: 0; right: 0; bottom: 0;
  background-color: rgba(0, 0, 0, 0.4); /* 半透明黒 */
  z-index: 0;
}

/* テキストをオーバーレイの上に出す */
.question-title, .question, .answers {
  position: relative;
  z-index: 1;
}
.question-title {
  font-size: 1.5rem;
  font-weight: bold;
  margin-bottom: 10px;
}
.question {
  font-size: 1.2rem;
  font-weight: bold;
  margin-bottom: 15px;
}
.answers {
  display: flex;
  flex-direction: column;
  gap: 8px;
  margin-bottom: 10px;
}
.answer-button {
  padding: 10px 15px;
  font-size: 1rem;
  cursor: pointer;
  background-color: #e9ecef;
  color: #333;
  border: 1px solid #ced4da;
  border-radius: 5px;
  transition: background-color 0.3s ease, border-color 0.3s ease;
}
.answer-button:hover {
  background-color: #d1e7dd;
  border-color: #198754;
}
.answer-button.selected {
  background-color: #007bff;
  color: white;
  border-color: #007bff;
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
.submit-button:hover {
  background-color: #218838;
}
</style>