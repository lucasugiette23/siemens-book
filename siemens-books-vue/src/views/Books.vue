<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useBooks } from '../store/books'
import BookForm from '../components/BookForm.vue'

const store = useBooks()
const editing = ref<any | null>(null)

onMounted(() => store.fetch())

const onCreate = async (p:{ title:string; authorUuid:string; genreUuid:string }) => { await store.create(p) }
const onUpdate = async (p:{ uuid:string; title?:string; authorUuid?:string; genreUuid?:string }) => {
  await store.update(p); editing.value = null
}
const onDelete = async (uuid:string) => { if (confirm('Delete?')) await store.remove(uuid) }
</script>

<template>
  <h2 class="h4 mb-3">Books</h2>

  <div class="card mb-3">
    <div class="card-body">
      <BookForm @create="onCreate" />
    </div>
  </div>

  <div class="card">
    <div class="table-responsive">
      <table class="table table-hover align-middle mb-0">
        <thead class="table-light">
        <tr>
          <th>Title</th>
          <th>Author</th>
          <th>Genre</th>
          <th class="text-end">Actions</th>
        </tr>
        </thead>
        <tbody>
        <tr v-for="b in store.items" :key="b.uuid">
          <td>{{ b.title }}</td>
          <td><span class="badge text-bg-secondary">{{ b.authorName }}</span></td>
          <td><span class="badge text-bg-light border">{{ b.genreName }}</span></td>
          <td class="text-end">
            <div class="btn-group btn-group-sm">
              <button class="btn btn-outline-secondary" @click="editing=b">Edit</button>
              <button class="btn btn-outline-danger" @click="onDelete(b.uuid)">Delete</button>
            </div>
          </td>
        </tr>
        <tr v-if="!store.loading && store.items.length === 0">
          <td colspan="4" class="text-center text-muted py-4">No books yet</td>
        </tr>
        </tbody>
      </table>
    </div>
  </div>

  <div v-if="editing" class="card mt-3">
    <div class="card-header fw-semibold">Editing: {{ editing.title }}</div>
    <div class="card-body">
      <BookForm :book="editing" @update="onUpdate" />
      <button class="btn btn-outline-secondary btn-sm mt-2" @click="editing = null">Cancel</button>
    </div>
  </div>
</template>