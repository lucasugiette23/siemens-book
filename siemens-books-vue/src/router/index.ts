import { createRouter, createWebHistory } from 'vue-router'
import Home from '../views/Home.vue'
import Authors from '../views/Authors.vue'
import Genres from '../views/Genres.vue'
import Books from '../views/Books.vue'

export default createRouter({
    history: createWebHistory(),
    routes: [
        { path: '/', component: Home },
        { path: '/authors', component: Authors },
        { path: '/genres', component: Genres },
        { path: '/books', component: Books }
    ]
})