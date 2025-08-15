import api from '../api/api'
import type { Author, Page } from '../models'

export default {
    list(params?: Record<string, unknown>) {
        return api.get<Page<Author> | Author[]>('/authors', { params })
    },
    get(uuid: string) {
        return api.get<Author>(`/authors/${uuid}`)
    },
    create(payload: { name: string }) {
        return api.post<Author>('/authors', payload)
    },
    update(uuid: string, payload: { name: string }) {
        return api.put<Author>(`/authors/${uuid}`, payload)
    },
    remove(uuid: string) {
        return api.delete<void>(`/authors/${uuid}`)
    }
}