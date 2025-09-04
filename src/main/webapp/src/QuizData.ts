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
        question: '福島の古墳はどれですか?',
        answers: [
            { text: '大塚山古墳', isCorrect: true },
            { text: '石舞台古墳', isCorrect: false },
            { text: '仁徳天皇陵古墳', isCorrect: false },
        ],
    },
    {
        id: 3,
        question: ' 戊辰戦争で会津藩が降伏した城は何ですか？',
        answers: [
            {text: '白河小峰城', isCorrect: false},
            {text: '鶴ヶ城', isCorrect: true},
            {text: '二本松城', isCorrect: false},
        ],
    },
    {
        id: 4,
        question: ' 戊辰戦争において、新政府軍と戦った会津藩の少年部隊の名前は何ですか？',
        answers: [
            {text: '清龍隊', isCorrect: false},
            {text: '玄武対', isCorrect: false},
            {text: '白虎隊', isCorrect: true},
        ],
    },

    {
        id: 5,
        question:  '会津若松城の正式名称は何ですか？?',
        answers: [
            { text: '会津城', isCorrect: false },
            { text: '若松城', isCorrect: false },
            { text: '鶴ヶ城', isCorrect: true },
        ],
    },

];