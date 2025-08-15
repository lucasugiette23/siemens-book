export interface Author {
    uuid: string
    name: string
    booksCount?: number
}

export interface Genre {
    uuid: string
    name: string
    booksCount?: number
}

export interface Book {
    uuid: string
    title: string
    authorName: string
    genreName: string
    authorUuid?: string
    genreUuid?: string
}

export interface Page<T> {
    content?: T[]
    totalElements?: number
    totalPages?: number
    size?: number
    number?: number
}