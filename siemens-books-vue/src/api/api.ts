import axios from 'axios'

const api = axios.create({
    baseURL: import.meta.env.VITE_API_URL || 'http://localhost:8080/api/v1'
})

api.interceptors.request.use((config) => {
    // Exemplo para JWT futuramente:
    // const token = localStorage.getItem('token')
    // if (token) config.headers.Authorization = `Bearer ${token}`
    return config
})

api.interceptors.response.use(
    (r) => r,
    (err) => {
        console.error('[API ERROR]', err?.response?.status, err?.response?.data || err.message)
        return Promise.reject(err)
    }
)

export default api