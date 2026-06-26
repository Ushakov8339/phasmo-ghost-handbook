<template>
  <div class="ghost-list">
    <p v-if="ghosts.length === 0" class="empty">Призраков пока нет</p>
    <GhostCard
      v-for="ghost in ghosts"
      :key="ghost.id"
      :ghost="ghost"
      :tab="tab"
      @favorite="$emit('favorite', ghost.id)"
      @archive="$emit('archive', ghost.id)"
      @delete="$emit('delete', ghost.id)"
      @restore="$emit('restore', ghost.id)"
    />
  </div>
</template>

<script>
import GhostCard from './GhostCard.vue'

export default {
  name: 'GhostList',
  components: { GhostCard },
  props: {
    ghosts: { type: Array, required: true },
    tab: { type: String, required: true }
  },
  emits: ['favorite', 'archive', 'delete', 'restore']
}
</script>

<style scoped>
.ghost-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 1.2rem;
}

.empty {
  text-align: center;
  color: #ffffff;
  padding: 3rem;
  font-size: 1.1rem;
  grid-column: 1 / -1;
}

@media (max-width: 680px) {
  .ghost-list {
    grid-template-columns: 1fr;
  }
}
</style>
