import api from '../api/api'
import type { Genre, Page } from '../models'

export default {
    list(params?: Record<string, unknown>) {
        return api.get<Page<Genre> | Genre[]>('/genres', { params })
    },
    get(uuid: string) {
        return api.get<Genre>(`/genres/${uuid}`)
    },
    create(payload: { name: string }) {
        return api.post<Genre>('/genres', payload)
    },
    update(uuid: string, payload: { name: string }) {
        return api.put<Genre>(`/genres/${uuid}`, payload)
    },
    remove(uuid: string) {
        return api.delete<void>(`/genres/${uuid}`)
    }
}