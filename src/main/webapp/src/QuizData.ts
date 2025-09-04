// src/QuizData.ts

import { Question } from './type';

export const quizData: Question[] = [
    {
        id: 1,
        question: '最も古いとされる文字は何ですか？',
        answers: [
            { text: '楔形文字', isCorrect: true },
            { text: 'ヒエログリフ', isCorrect: false },
            { text: 'アルファベット', isCorrect: false },
        ],
    },
    {
        id: 2,
        question: '古代エジプトのピラミッドは誰の墓として作られましたか？',
        answers: [
            { text: 'ファラオ', isCorrect: true },
            { text: '神官', isCorrect: false },
            { text: '戦士', isCorrect: false },
        ],
    },
    {
        id: 3,
        question: '古代ローマの公衆浴場は、何という名前でしたか？',
        answers: [
            { text: 'コロッセウム', isCorrect: false },
            { text: 'フォロ・ロマーノ', isCorrect: false },
            { text: 'テルマエ', isCorrect: true },
        ],
    },
];