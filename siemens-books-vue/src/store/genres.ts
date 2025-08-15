import { defineStore } from 'pinia'
import genreService from '../services/genreService'
import type { Genre } from '../models'

export const useGenres = defineStore('genres', {
    state: () => ({ items: [] as Genre[], loading: false, error: null as unknown }),
    actions: {
        async fetch(params?: Record<string, unknown>) {
            this.loading = true; this.error = null
            try {
                const { data } = await genreService.list(params)
                this.items = Array.isArray(data) ? data : (data.content ?? [])
            } catch (e) { this.error = e } finally { this.loading = false }
        },
        async create(payload: { name: string }) {
            const { data } = await genreService.create(payload)
            this.items.unshift(data)
        },
        async update(uuid: string, payload: { name: string }) {
            const { data } = await genreService.update(uuid, payload)
            const i = this.items.findIndex(g => g.uuid === uuid)
            if (i !== -1) this.items[i] = data
        },
        async remove(uuid: string) {
            await genreService.remove(uuid)
            this.items = this.items.filter(g => g.uuid !== uuid)
        }
    }
})