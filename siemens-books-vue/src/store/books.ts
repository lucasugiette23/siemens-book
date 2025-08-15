import { defineStore } from 'pinia'
import bookService from '../services/bookService'
import type { Book } from '../models'

export const useBooks = defineStore('books', {
    state: () => ({ items: [] as Book[], loading: false, error: null as unknown }),
    actions: {
        async fetch(params?: Record<string, unknown>) {
            this.loading = true; this.error = null
            try {
                const { data } = await bookService.list(params)
                this.items = Array.isArray(data) ? data : (data.content ?? [])
            } catch (e) { this.error = e } finally { this.loading = false }
        },
        async create(payload: { title: string; authorUuid: string; genreUuid: string }) {
            const { data } = await bookService.create(payload)
            this.items.unshift(data)
        },
        async update(payload: { uuid: string; title?: string; authorUuid?: string; genreUuid?: string }) {
            const { data } = await bookService.update(payload)
            const i = this.items.findIndex(b => b.uuid === data.uuid)
            if (i !== -1) this.items[i] = data
        },
        async remove(uuid: string) {
            await bookService.remove(uuid)
            this.items = this.items.filter(b => b.uuid !== uuid)
        }
    }
})