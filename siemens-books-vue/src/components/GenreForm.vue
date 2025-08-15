<script setup lang="ts">
import { ref, watch } from 'vue'

const props = defineProps<{ genre?: { uuid?: string; name?: string } | null }>()
const emit = defineEmits<{
  (e:'create', p:{ name:string }):void
  (e:'update', p:{ uuid:string; name:string }):void
}>()

const name = ref('')

watch(() => props.genre, v => { name.value = v?.name || '' }, { immediate: true })

const onSubmit = () => {
  if (props.genre?.uuid) {
    emit('update', { uuid: props.genre.uuid!, name: name.value })
  } else {
    if (!name.value.trim()) return alert('Name is required')
    emit('create', { name: name.value })
    name.value = ''
  }
}
</script>

<template>
  <form @submit.prevent="onSubmit" class="row g-3 align-items-end">
    <div class="col-md-10">
      <label class="form-label">Genre name</label>
      <input v-model="name" class="form-control" placeholder="e.g. Fantasy" />
    </div>
    <div class="col-md-2">
      <button class="btn btn-primary w-100" type="submit">
        {{ genre?.uuid ? 'Save' : 'Add' }}
      </button>
    </div>
  </form>
</template>