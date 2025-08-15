<script setup lang="ts">
import { ref, watch } from 'vue'

const props = defineProps<{ author?: { uuid?: string; name?: string } | null }>()
const emit = defineEmits<{
  (e:'create', p:{ name:string }):void
  (e:'update', p:{ uuid:string; name:string }):void
}>()

const name = ref('')

watch(() => props.author, v => { name.value = v?.name || '' }, { immediate: true })

const onSubmit = () => {
  if (props.author?.uuid) {
    emit('update', { uuid: props.author.uuid!, name: name.value })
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
      <label class="form-label">Author name</label>
      <input v-model="name" class="form-control" placeholder="e.g. J. R. R. Tolkien" />
    </div>
    <div class="col-md-2">
      <button class="btn btn-primary w-100" type="submit">
        {{ author?.uuid ? 'Save' : 'Add' }}
      </button>
    </div>
  </form>
</template>