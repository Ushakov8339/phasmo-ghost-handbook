<template>
  <div class="ghost-card">
    <div class="ghost-header">
      <h3>{{ ghost.name }}</h3>
    </div>

    <div class="ghost-info">
      <div class="info-row">
        <span class="label">Доказательства:</span>
        <div class="evidence-tags">
          <span v-for="e in ghost.evidence" :key="e" class="evidence-tag">{{ e }}</span>
        </div>
      </div>
      <div class="info-row">
        <span class="label">Скорость:</span>
        <span class="speed" :class="speedClass">{{ ghost.speed }}</span>
      </div>
      <div class="info-row">
        <span class="label">Охота при рассудке:</span>
        <span class="sanity">{{ ghost.huntSanity }}</span>
      </div>
      <p class="note">{{ ghost.note }}</p>
    </div>

    <div class="actions" v-if="tab === 'active'">
      <button class="btn-fav" @click="$emit('favorite')">☆ Избранное</button>
      <button class="btn-archive" @click="$emit('archive')">✉︎ Архив</button>
      <button class="btn-delete" @click="$emit('delete')">✖︎ Удалить</button>
    </div>
    <div class="actions" v-else-if="tab === 'favorite'">
      <button class="btn-restore" @click="$emit('restore')">↩ Все призраки</button>
      <button class="btn-archive" @click="$emit('archive')">✉︎ Архив</button>
      <button class="btn-delete" @click="$emit('delete')">✖︎ Удалить</button>
    </div>
    <div class="actions" v-else-if="tab === 'archive'">
      <button class="btn-restore" @click="$emit('restore')">↩ Восстановить</button>
      <button class="btn-delete" @click="$emit('delete')">✖︎ Удалить</button>
    </div>
  </div>
</template>

<script>
export default {
  name: 'GhostCard',
  props: {
    ghost: { type: Object, required: true },
    tab: { type: String, required: true }
  },
  emits: ['favorite', 'archive', 'delete', 'restore'],
  computed: {
    speedClass() {
      if (this.ghost.speed === 'Быстро') return 'fast'
      if (this.ghost.speed === 'Медленно') return 'slow'
      return 'normal'
    }
  }
}
</script>

<style scoped>
.ghost-card {
  background: #27272a;
  border: 1px solid #B3A2F0;
  border-radius: 15px;
  padding: 1.2rem;
  transition: transform 0.2s;
  display: flex;
  flex-direction: column;
  justify-content: space-evenly;
  gap: 0.4rem;
  will-change: transform;
}

.ghost-card:hover {
  transform: translateY(-3px);
}

.ghost-header {
  padding-bottom: 0.5rem;
  border-bottom: 2px solid #B3A2F0;
}

.ghost-header h3 {
  font-size: 1.1rem;
  color: #fff;
}

.speed {
  font-size: 0.8rem;
  padding: 0.2rem 0.6rem;
  border-radius: 12px;
  font-weight: 600;
}

.speed.normal {
  background: #3a3a3f;
  color: #C9C6CF;
}

.speed.fast {
  background: #5c2020;
  color: #ff6b6b;
}

.speed.slow {
  background: #1e3a2a;
  color: #6BCF7F;
}

.ghost-info {
  display: flex;
  flex-direction: column;
  gap: 0.6rem;
}

.label {
  font-size: 0.85rem;
  color: #ffffff;
  display: block;
  margin-bottom: 0.2rem;
}

.evidence-tags {
  display: flex;
  justify-content: space-evenly;
  gap: 0.3rem;
}

.evidence-tag {
  flex: 1;
  text-align: center;
  background: #B3A2F0;
  color: #1F1F20;
  font-size: 0.75rem;
  padding: 0.15rem 0.5rem;
  border-radius: 8px;
  font-weight: 600;
}

.sanity {
  font-size: 0.95rem;
  color: #ff6b6b;
  font-weight: 600;
}

.note {
  font-size: 0.85rem;
  color: #8a8690;
  line-height: 1.4;
  font-style: italic;
  text-align: justify;
}

.actions {
  display: flex;
  gap: 0.4rem;
  flex-wrap: wrap;
  padding-top: 0.8rem;
  border-top: 1px solid #3a3a3f;
}

.actions button {
  flex: 1;
  padding: 0.45rem 0.6rem;
  border-radius: 8px;
  border: 2px solid #121212;
  cursor: pointer;
  font-size: 0.8rem;
  font-weight: 600;
  min-width: 100px;
}

.btn-fav {
  background: #121212;
  color: #C9C6CF;
}

.btn-fav:hover {
  background: #222E31;
  color: #C9C6CF;
}

.btn-restore {
  background: #121212;
  color: #C9C6CF;
}

.btn-restore:hover {
  background: #1A312A;
  color: #C9C6CF;
}

.btn-archive {
  background: #121212;
  color: #C9C6CF;
}

.btn-archive:hover {
  background: #40311B;
  color: #C9C6CF;
}

.btn-delete {
  background: #121212;
  color: #ff6b6b;
}

.btn-delete:hover {
  background: #3C1A1D;
  color: #ff6b6b;
}

@media (max-width: 380px) {
  .actions {
    flex-direction: column;
  }
  .actions button {
    min-width: 100%;
  }
}
</style>
