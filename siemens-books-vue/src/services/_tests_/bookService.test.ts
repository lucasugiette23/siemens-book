import { describe, it, expect, vi } from 'vitest'
import api from '../../api/api'
import service from '../bookService'

vi.mock('../../api/api', () => ({ default: { get: vi.fn(), post: vi.fn(), put: vi.fn(), delete: vi.fn() }}))

describe('bookService', () => {
    it('list calls /books', async () => {
        (api.get as any).mockResolvedValue({ data: [] })
        const res = await service.list()
        expect(api.get).toHaveBeenCalledWith('/books', { params: undefined })
        expect(res.data).toEqual([])
    })
})