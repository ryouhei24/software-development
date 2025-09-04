<template>
  <div class="chat-container">
    <div class="chat-window">
      <div v-for="message in messages" :key="message.id" class="message-wrapper">
        <div class="message-bubble" :class="message.sender === 'user' ? 'user-bubble' : 'bot-bubble'">
          <p v-html="message.text.replace(/\n/g, '<br>')"></p>
        </div>
      </div>
    </div>

    <div class="input-area">
      <textarea
          v-model="newMessage"
          @keydown.enter.prevent="handleSendMessage"
          placeholder="例) 縄文土器: なんで大きいの？"
      ></textarea>
      <button @click="handleSendMessage" class="send-button">送信</button>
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

// --- 知識ベース ---
const museumData = [
  { name: "縄文土器", description: "縄文土器が大きかった理由の一つは、食料を煮炊きするためです。大きな土器でたくさんの木の実などを一度に調理していました。", shop: "博物館のミュージアムショップで、縄文土器のミニチュアモデルを買うことができますよ！" },
  { name: "弥生土器", description: "弥生土器は縄文土器に比べて薄くて硬いのが特徴です。これは、より高い温度で焼ける技術が生まれたからです。", shop: "" },
  { name: "銅鐸", description: "銅鐸は祭りで使われたベルのようなものだと考えられています。何に使われたか、まだ謎が多い道具です。", shop: "近くの歴史資料館では、銅鐸のレプリカに触れる体験ができます。" },
];

// --- リアクティブ変数 ---
interface Message { id: number; text: string; sender: 'bot' | 'user' }
const messages = ref<Message[]>([
  { id: 1, text: 'こんにちは！博物館AIです。\n知りたい展示物の名前と質問を「縄文土器: なんで大きいの？」という形で入力してください。', sender: 'bot' },
]);
const newMessage = ref('');
let nextId = 2;

// --- メッセージ送信 ---
const handleSendMessage = () => {
  const trimmedMessage = newMessage.value.trim();
  if (!trimmedMessage) return;

  messages.value.push({ id: nextId++, text: trimmedMessage, sender: 'user' });
  newMessage.value = '';

  setTimeout(() => generateBotResponse(trimmedMessage), 500);
};

// --- ボット応答 ---
const generateBotResponse = (userInput: string) => {
  const parts = userInput.split(/[:：]/);
  const exhibitName = parts[0]?.trim();

  if (!exhibitName) {
    addBotMessage("すみません、入力の形式が違うようです。「展示物名: 質問」の形で入力してください。");
    return;
  }

  const foundExhibit = museumData.find(item => item.name === exhibitName);

  if (foundExhibit) {
    let answer = isChild
        ? `「${foundExhibit.name}」だね！\n${foundExhibit.description.replace(/です|ます/g, 'だよ')}`
        : `「${foundExhibit.name}」に関するご質問ですね。\n${foundExhibit.description}`;
    addBotMessage(answer);

    if (foundExhibit.shop) setTimeout(() => addBotMessage(foundExhibit.shop), 800);
  } else {
    const suggestion = museumData.find(item => userInput.includes(item.name));
    addBotMessage(suggestion
        ? `「${exhibitName}」は見つかりませんでした。もしかして「${suggestion.name}」のことですか？`
        : "申し訳ありません、その展示物に関する情報は見つかりませんでした。"
    );
  }
};

const addBotMessage = (text: string) => {
  messages.value.push({ id: nextId++, text, sender: 'bot' });
};
</script>


<style scoped>
.chat-window {
  background-image: url('/images/tenzi.jpeg'); /* public内の画像を指定 */
  background-size: cover;
  background-repeat: no-repeat;
  background-position: center;
  height: 100vh; /* ページ全体の高さ */
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  text-align: center;
}
/* スタイルは前回の回答と同じなので省略。必要であれば前回のものをコピーしてください */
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
  white-space: pre-wrap; /* 改行とスペースを維持 */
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
.input-area button {
  padding: 12px 20px;
  border: none;
  border-radius: 8px;
  cursor: pointer;
  font-size: 1rem;
  font-weight: bold;
  transition: background-color 0.2s;
}
.send-button {
  background-color: #007bff;
  color: white;
}
.send-button:hover {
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