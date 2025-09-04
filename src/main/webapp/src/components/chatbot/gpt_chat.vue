<template>
  <div class="chat-container">
    <div class="chat-window">
      <div v-for="message in messages" :key="message.id" class="message-wrapper">
        <div class="message-bubble" :class="message.sender === 'user' ? 'user-bubble' : 'bot-bubble'">
          <p v-html="message.text.replace(/\n/g, '<br>')"></p>
        </div>
      </div>

      <!-- ローディング表示 -->
      <div v-if="isLoading" class="message-wrapper">
        <div class="message-bubble bot-bubble">
          <p>考え中...</p>
        </div>
      </div>
    </div>

    <div class="input-area">
      <textarea
          v-model="newMessage"
          @keydown.enter.prevent="handleSendMessage"
          :disabled="isLoading"
          placeholder="例) 縄文土器について教えてください"
      ></textarea>
      <button @click="handleSendMessage" class="send-button" :disabled="isLoading">
        {{ isLoading ? '送信中...' : '送信' }}
      </button>
      <router-link to="/Quiz">
        <button class="quiz-button">クイズ画面へ</button>
      </router-link>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, defineProps } from 'vue';

// --- props で type を受け取る ---
const props = defineProps<{ type: string }>()

// type が「子供」の場合のみ true
const isChild = props.type === '子供'

// --- リアクティブ変数 ---
interface Message { id: number; text: string; sender: 'bot' | 'user' }
const messages = ref<Message[]>([
  { id: 1, text: 'こんにちは！博物館AIです。\n展示物について何でも質問してください。', sender: 'bot' },
]);
const newMessage = ref('');
const isLoading = ref(false);
let nextId = 2;

// --- APIベースURL（環境に応じて変更） ---
const API_BASE_URL = 'http://localhost:8080/api';

// --- メッセージ送信 ---
const handleSendMessage = async () => {
  const trimmedMessage = newMessage.value.trim();
  if (!trimmedMessage || isLoading.value) return;

  // ユーザーメッセージを追加
  messages.value.push({ id: nextId++, text: trimmedMessage, sender: 'user' });
  const userMessage = newMessage.value;
  newMessage.value = '';
  isLoading.value = true;

  try {
    // ChatGPT APIを使用してレスポンスを生成
    const response = await fetch(`${API_BASE_URL}/chat`, {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
      },
      body: JSON.stringify({
        message: userMessage,
        userType: props.type,
        conversationHistory: messages.value.slice(-10) // 最新10件の会話履歴を送信
      }),
    });

    if (!response.ok) {
      throw new Error(`HTTP error! status: ${response.status}`);
    }

    const data = await response.json();

    // ボットの応答を追加
    addBotMessage(data.response || 'すみません、エラーが発生しました。');

  } catch (error) {
    console.error('API呼び出しエラー:', error);
    addBotMessage('申し訳ありません、現在システムに問題が発生しています。しばらくしてからもう一度お試しください。');
  } finally {
    isLoading.value = false;
  }
};

const addBotMessage = (text: string) => {
  messages.value.push({ id: nextId++, text, sender: 'bot' });
};
</script>

<style scoped>
/* 全体のコンテナ */
.chat-container {
  display: flex;
  height: 100vh;
  width: 100%;
  font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, "Helvetica Neue", Arial, sans-serif;
}

/* 左半分: チャットウィンドウ */
.chat-window {
  flex: 1;
  border-right: 1px solid #e0e0e0;
  padding: 20px;
  display: flex;
  flex-direction: column;
  overflow-y: auto;
  max-height: 100vh;
}

/* 各メッセージのラッパー */
.message-wrapper {
  display: flex;
  margin-bottom: 15px;
  width: 100%;
}

/* 吹き出しの共通スタイル */
.message-bubble {
  max-width: 75%;
  padding: 12px 18px;
  border-radius: 20px;
  line-height: 1.5;
  white-space: pre-wrap;
}

.message-bubble p {
  margin: 0;
}

/* チャットボット（左側）の吹き出し */
.bot-bubble {
  background-color: #f0f0f0;
  color: #333;
  border-bottom-left-radius: 5px;
  margin-right: auto;
}

/* ユーザー（右側）の吹き出し */
.user-bubble {
  background-color: #007bff;
  color: white;
  border-bottom-right-radius: 5px;
  margin-left: auto;
}

/* 右半分: 入力エリア */
.input-area {
  flex: 1;
  padding: 20px;
  display: flex;
  flex-direction: column;
}

.input-area textarea {
  flex-grow: 1;
  border: 1px solid #ccc;
  border-radius: 8px;
  padding: 10px;
  font-size: 1rem;
  resize: none;
  margin-bottom: 10px;
}

.input-area textarea:disabled {
  background-color: #f5f5f5;
  cursor: not-allowed;
}

.input-area button {
  padding: 12px 20px;
  border: none;
  border-radius: 8px;
  cursor: pointer;
  font-size: 1rem;
  font-weight: bold;
  transition: background-color 0.2s;
}

.input-area button:disabled {
  background-color: #cccccc;
  cursor: not-allowed;
}

.send-button {
  background-color: #007bff;
  color: white;
}

.send-button:hover:not(:disabled) {
  background-color: #0056b3;
}

.quiz-button {
  background-color: #28a745;
  color: white;
  margin-top: 10px;
}

.quiz-button:hover {
  background-color: #218838;
}
</style>