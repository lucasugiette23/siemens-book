<script setup lang="ts">
import { onMounted, ref, computed } from 'vue'
import { useAuthors } from '../store/authors'
import AuthorForm from '../components/AuthorForm.vue'

const store = useAuthors()
const editing = ref<any | null>(null)
const busy = computed(() => store.loading)

onMounted(() => store.fetch())

const onCreate = async (p:{ name:string }) => { await store.create(p) }
const onUpdate = async (p:{ uuid:string; name:string }) => {
  await store.update(p.uuid, { name: p.name })
  editing.value = null
}
const onDelete = async (uuid:string) => {
  if (confirm('Delete this author?')) await store.remove(uuid)
}
</script>

<template>
  <h2 class="h4 mb-3">Authors</h2>

  <div class="card mb-3">
    <div class="card-body">
      <AuthorForm @create="onCreate" />
    </div>
  </div>

  <div class="card">
    <div class="table-responsive">
      <table class="table table-hover align-middle mb-0">
        <thead class="table-light">
        <tr>
          <th>Name</th>
          <th>Books</th>
          <th class="text-end">Actions</th>
        </tr>
        </thead>
        <tbody>
        <tr v-if="busy">
          <td colspan="3" class="text-center py-4">
            <div class="spinner-border spinner-border-sm me-2"></div>Loading...
          </td>
        </tr>
        <tr v-for="a in store.items" :key="a.uuid">
          <td>{{ a.name }}</td>
          <td><span class="badge text-bg-secondary">{{ a.booksCount ?? 0 }}</span></td>
          <td class="text-end">
            <div class="btn-group btn-group-sm">
              <button class="btn btn-outline-secondary" @click="editing = a">Edit</button>
              <button class="btn btn-outline-danger" @click="onDelete(a.uuid)">Delete</button>
            </div>
          </td>
        </tr>
        <tr v-if="!busy && store.items.length === 0">
          <td colspan="3" class="text-center text-muted py-4">No authors yet</td>
        </tr>
        </tbody>
      </table>
    </div>
  </div>

  <div v-if="editing" class="card mt-3">
    <div class="card-header fw-semibold">Editing: {{ editing.name }}</div>
    <div class="card-body">
      <AuthorForm :author="editing" @update="onUpdate" />
      <button class="btn btn-outline-secondary btn-sm mt-2" @click="editing = null">Cancel</button>
    </div>
  </div>
</template>