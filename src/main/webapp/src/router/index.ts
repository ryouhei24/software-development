import {createRouter, createWebHashHistory, RouteRecordRaw} from 'vue-router';

const routes: Array<RouteRecordRaw> = [
  {
    path: '/',
    name: 'Index',
    component: () => import('@/components/index.vue')
  },
  {
    path: '/select',
    name: 'Select',
    component: () => import('@/components/jyanken/select.vue')
  },
  {
    path: '/result',
    name: 'Result',
    component: () => import('@/components/jyanken/result.vue')
  },
  {
    path: '/list',
    name: 'List',
    component: () => import('@/components/knowledge/list.vue')
  },
  {
    path: '/list/add',
    name: 'Add',
    component: () => import('@/components/knowledge/add.vue')
  },
  {
    path: '/list/edit',
    name: 'Edit',
    component: () => import('@/components/knowledge/edit.vue')
  },
    {
        path: '/chat',
        name: 'Chat',
        component: () => import('@/components/chatbot/chat.vue')
    },
]

const router = createRouter({
  history: createWebHashHistory(),
  routes
});

export default router;
