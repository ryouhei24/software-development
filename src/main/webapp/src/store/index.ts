import {defineStore} from 'pinia';

export interface Knowledge {
    id: number,
    title: string,
    description: string,
    create_at: string,
    update_at: string
}

export const useStore = defineStore({
    id: 'store',
    state: () => ({
        baseUrl: '' as string,
        knowledge: [] as Array<Knowledge>,
    }),
    getters: {
        getBaseUrl: (state) => state.baseUrl,
        getKnowledge: (state) => state.knowledge,
        getKnowledgeById: (state) => (id : number) => state.knowledge.find((item) => { return item.id === id;})
    },
    actions: {
        initBaseUrl(url: string) {
            this.baseUrl = url;
        },
        initKnowledge(knowledge: Array<Knowledge>) {
            this.knowledge = knowledge;
        },
        async updateKnowledge() {
            try {
                const response = await fetch(this.getBaseUrl + '/kobo6/knowledge/all');
                const data = await response.json();
                this.initKnowledge(data);
                console.log(data);
            } catch (error) {
                console.log('error: ' + error);
            }
        },
    },
});