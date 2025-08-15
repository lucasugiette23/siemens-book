import api from '../api/api'
import type { Book, Page } from '../models'

export default {
    list(params?: Record<string, unknown>) {
        return api.get<Page<Book> | Book[]>('/books', { params })
    },
    get(uuid: string) {
        return api.get<Book>(`/books/${uuid}`)
    },
    create(payload: { title: string; authorUuid: string; genreUuid: string }) {
        return api.post<Book>('/books', payload)
    },
    update(payload: { uuid: string; title?: string; authorUuid?: string; genreUuid?: string }) {
        return api.put<Book>('/books', payload)
    },
    remove(uuid: string) {
        return api.delete<void>(`/books/${uuid}`)
    }
}