<template>
  <div class="select">
    <p>{{ $t("message.title_select") }}</p>
    <h2>{{ $t("message.label_select_message") }}</h2>
    <div>
      <select v-model="selected">
        <option v-for="option in options" :key="option.value" v-bind:value="option.value">
          {{ option.text }}
        </option>
      </select>
    </div>
    <br>
    <router-link :to="{name:'Result', query:{id:jyanken()}}">
      <button>{{ $t("message.button_select") }}</button>
    </router-link>
  </div>
</template>



<script setup lang="ts">
import { ref } from 'vue';
import {useI18n} from "vue-i18n";
const { t } = useI18n();
interface Option {
  text: string;
  value: number;
}
const selected = ref<number>(0);
let options: Option[] = [
  { text: t("message.itemLabel_select_rock"),
    value: 0 },
  { text: t("message.itemLabel_select_scissor"),
    value: 1 },
  { text: t("message.itemLabel_select_paper"),
    value: 2 },
];

const jyanken = (): string => {
  const selectedHand = ref<number>(selected.value); // 選択された⼿をselectedから取得
  const computedHand: number = Math.floor(Math.random() * 3); // ランダムな⼿を⽣成
  options = [
    {text: t("message.itemLabel_select_rock"), value: 0},
    {text: t("message.itemLabel_select_scissor"), value: 1},
    {text: t("message.itemLabel_select_paper"), value: 2},
  ];
// 勝敗判定
  if (selectedHand.value === computedHand) {
    return "Draw！";
  } else if (
      (selectedHand.value === 0 && computedHand === 1) ||
      (selectedHand.value === 1 && computedHand === 2) ||
      (selectedHand.value === 2 && computedHand === 0)
  ) {
    return "You Win！";
  } else {
    return "I Win！";
  }
};
</script>

<style scoped>
</style>
