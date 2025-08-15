<script setup lang="ts">
import { ref, watch, onMounted } from 'vue'
import authorService from '../services/authorService'
import genreService from '../services/genreService'

const props = defineProps<{ book?: { uuid?: string; title?: string; authorUuid?: string; genreUuid?: string } | null }>()
const emit = defineEmits<{
  (e:'create', p:{ title:string; authorUuid:string; genreUuid:string }):void
  (e:'update', p:{ uuid:string; title?:string; authorUuid?:string; genreUuid?:string }):void
}>()

const title = ref(''); const authorUuid = ref(''); const genreUuid = ref('')
const authors = ref<any[]>([]); const genres = ref<any[]>([])

watch(() => props.book, b => {
  title.value = b?.title || ''
  authorUuid.value = b?.authorUuid || ''
  genreUuid.value = b?.genreUuid || ''
}, { immediate: true })

onMounted(async () => {
  const a = await authorService.list({ size: 100 }); authors.value = Array.isArray(a.data) ? a.data : a.data.content ?? []
  const g = await genreService.list({ size: 100 });  genres.value = Array.isArray(g.data) ? g.data : g.data.content ?? []
})

const onSubmit = () => {
  if (props.book?.uuid) {
    emit('update', { uuid: props.book.uuid!, title: title.value, authorUuid: authorUuid.value || undefined, genreUuid: genreUuid.value || undefined })
  } else {
    if (!title.value || !authorUuid.value || !genreUuid.value) return alert('Fill all fields')
    emit('create', { title: title.value, authorUuid: authorUuid.value, genreUuid: genreUuid.value })
    title.value = ''; authorUuid.value=''; genreUuid.value=''
  }
}
</script>

<template>
  <form @submit.prevent="onSubmit" class="row g-3">
    <div class="col-md-5">
      <label class="form-label">Title</label>
      <input v-model="title" class="form-control" placeholder="e.g. Dune" />
    </div>
    <div class="col-md-3">
      <label class="form-label">Author</label>
      <select v-model="authorUuid" class="form-select">
        <option disabled value="">Select author</option>
        <option v-for="a in authors" :key="a.uuid" :value="a.uuid">{{ a.name }}</option>
      </select>
    </div>
    <div class="col-md-3">
      <label class="form-label">Genre</label>
      <select v-model="genreUuid" class="form-select">
        <option disabled value="">Select genre</option>
        <option v-for="g in genres" :key="g.uuid" :value="g.uuid">{{ g.name }}</option>
      </select>
    </div>
    <div class="col-md-1 d-flex align-items-end">
      <button class="btn btn-primary w-100" type="submit">
        {{ props.book?.uuid ? 'Save' : 'Add' }}
      </button>
    </div>
  </form>
</template>