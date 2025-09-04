import {createApp} from 'vue';
import axios from 'axios';
import App from './App.vue';
import router from './router';
import {createPinia} from 'pinia';
import {createI18n} from 'vue-i18n';

//import Quiza from './Quiz.vue';
//import QuizResult from './QuizResult.vue';

declare module '@vue/runtime-core' {
    interface ComponentCustomProperties {
        $axios: typeof axios;
    }
}

const messages = {
    en: {
        message: {
            // labels for index page
            title_top: "Top page",
            label_index_message: "nigiwAI",
            button_go_jyanken: "Go to Jyanken page",
            button_language: "日本語",
            // labels for select.vue
            title_select: "Jyanken",
            label_select_message: "Let's play jyanken!",
            itemLabel_select_rock: "Rock",
            itemLabel_select_scissor: "Scissor",
            itemLabel_select_paper: "Paper",
            button_select: "Jyanken Pon!",
            // labels for result.vue
            title_result: "Jyanken",
            label_result_message: "Result of jyanken is",
            button_result: "Return to Jyanken",
            //lbels for knowledge page
            title_knowledge_list: "List of Registered Knowledge",
            label_knowledge_list: "Knowledge List",
            label_knowledge_add: "Add new",
            label_knowledge_register: "Register",
            label_knowledge_edit: "Edit",
            label_knowledge_delete: "Delete",

            label_knowledge_title: "Title",
            label_knowledge_content: "Content",
            label_knowledge_createAt: "Create",
            label_knowledge_updateAt: "Update"
        }
    },
    ja: {
        message: {
            // labels for index page
            title_top: "ようこそ",
            結果発表: "結果発表",
            点数: "点数",
            数字: "４",
            label_index_message: "nigiwAI",
            button_go_jyanken: "ジャンケン",
            button_language: "English",
            button_go_chat大人:"大人",
            button_go_chatこども:"こども",
            button_go_結果発表:"結果発表",
            // labels for select.vue
            title_select: "ジャンケン",
            label_select_message: "ジャンケンをしよう！",
            itemLabel_select_rock: "グー",
            itemLabel_select_scissor: "チョキ",
            itemLabel_select_paper: "パー",
            button_select: "ジャンケン ポン！",
            // labels for result.vue
            title_result: "ジャンケン",
            label_result_message: "ジャンケンの結果は",
            button_result: "もう1回ジャンケンする",
            // labels for knowledge page
            title_knowledge_list: "登録されているナレッジの一覧",
            label_knowledge_list: "ナレッジ一覧",
            label_knowledge_add: "新規作成",
            label_knowledge_register: "登録",
            label_knowledge_edit: "編集",
            label_knowledge_delete: "削除",

            label_knowledge_title: "タイトル",
            label_knowledge_content: "内容",
            label_knowledge_createAt: "登録日時",
            label_knowledge_updateAt: "更新日時",
        }
    }
};
/*
const app = createApp(QuizApp);
app.config.globalProperties.$axios = axios;
app.mount('#app');
*/
const i18n = createI18n({
    locale: 'ja',
    legacy: false,
    fallbackLocale: 'en',
    messages,
})


createApp(App).use(router).use(createPinia()).use(i18n).mount('#app');
