import { defineStore } from 'pinia'
import authorService from '../services/authorService'
import type { Author, Page } from '../models'

export const useAuthors = defineStore('authors', {
    state: () => ({ items: [] as Author[], loading: false, error: null as unknown }),
    actions: {
        async fetch(params?: Record<string, unknown>) {
            this.loading = true; this.error = null
            try {
                const { data } = await authorService.list(params)
                this.items = Array.isArray(data) ? data : (data.content ?? [])
            } catch (e) { this.error = e } finally { this.loading = false }
        },
        async create(payload: { name: string }) {
            const { data } = await authorService.create(payload)
            this.items.unshift(data)
        },
        async update(uuid: string, payload: { name: string }) {
            const { data } = await authorService.update(uuid, payload)
            const i = this.items.findIndex(a => a.uuid === uuid)
            if (i !== -1) this.items[i] = data
        },
        async remove(uuid: string) {
            await authorService.remove(uuid)
            this.items = this.items.filter(a => a.uuid !== uuid)
        }
    }
})