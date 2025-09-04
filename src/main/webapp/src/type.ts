/*クイズの選択肢の型*/
export interface Answer {
    text: string;
    isCorrect: boolean;
}

/*クイズの問題の型*/

export interface Question {
    id: number;
    question: string;
    answers: Answer[];
}