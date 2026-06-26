<template>
  <div class="app">
    <header>
      <h1>🕮 База знаний призраков Phasmophobia</h1>
      <p class="subtitle">Справочник по всем призракам для охотников</p>
    </header>

    <div class="tabs">
      <button
        v-for="tab in tabs"
        :key="tab.key"
        :class="['tab', { active: activeTab === tab.key }]"
        @click="activeTab = tab.key"
      >
        {{ tab.label }} ({{ getCount(tab.key) }})
      </button>
    </div>

    <GhostForm
      v-if="showForm"
      @submit="addGhost"
      @cancel="showForm = false"
    />

    <button v-if="!showForm && activeTab === 'active'" class="btn-add" @click="showForm = true">
      + Добавить призрака
    </button>

    <GhostList
      :ghosts="filteredGhosts"
      :tab="activeTab"
      @favorite="setFavorite"
      @archive="setArchive"
      @delete="deleteGhost"
      @restore="setActive"
    />
  </div>
</template>

<script>
import GhostForm from './components/GhostForm.vue'
import GhostList from './components/GhostList.vue'

const API = '/api/ghosts'

export default {
  name: 'App',
  components: { GhostForm, GhostList },
  data() {
    return {
      ghosts: [],
      activeTab: 'active',
      showForm: false,
      tabs: [
        { key: 'active', label: 'Все призраки' },
        { key: 'favorite', label: 'Избранные' },
        { key: 'archive', label: 'Архив' }
      ]
    }
  },
  computed: {
    filteredGhosts() {
      return this.ghosts.filter(g => g.status === this.activeTab)
    }
  },
  methods: {
    getCount(tab) {
      return this.ghosts.filter(g => g.status === tab).length
    },
    async loadGhosts() {
      const res = await fetch(API)
      this.ghosts = await res.json()
    },
    async addGhost(ghost) {
      const res = await fetch(API, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(ghost)
      })
      const created = await res.json()
      this.ghosts.push(created)
      this.showForm = false
    },
    async setStatus(id, status) {
      await fetch(`${API}/${id}/status`, {
        method: 'PATCH',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ status })
      })
      const ghost = this.ghosts.find(g => g.id === id)
      if (ghost) ghost.status = status
    },
    setFavorite(id) { this.setStatus(id, 'favorite') },
    setArchive(id) { this.setStatus(id, 'archive') },
    setActive(id) { this.setStatus(id, 'active') },
    async deleteGhost(id) {
      await fetch(`${API}/${id}`, { method: 'DELETE' })
      this.ghosts = this.ghosts.filter(g => g.id !== id)
    }
  },
  mounted() {
    this.loadGhosts()
  }
}
</script>

<style>
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

body {
  background: #1F1F20 url('/bg.jpg') no-repeat center center fixed;
  background-size: cover;
  color: #C9C6CF;
  font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
  min-height: 100vh;
}

.app {
  max-width: 1100px;
  margin: 0 auto;
  padding: 2rem 1.5rem;
}

header {
  text-align: center;
  margin-bottom: 2rem;
  background: rgba(31, 31, 32, 0.75);
  padding: 1rem;
  border-radius: 15px;
}

header h1 {
  font-size: 1.8rem;
  color: #B3A2F0;
  margin-bottom: 0.3rem;
}

.subtitle {
  font-size: 0.95rem;
  color: #ffffff;
}

.tabs {
  display: flex;
  gap: 0.5rem;
  margin-bottom: 1.5rem;
  flex-wrap: wrap;
}

.tab {
  background: #454448;
  border: 1px solid #121212;
  color: #C9C6CF;
  padding: 0.6rem 1.2rem;
  border-radius: 8px;
  cursor: pointer;
  font-size: 0.95rem;
  transition: all 0.2s;
}

.tab:hover {
  border-color: #B3A2F0;
  color: #fff;
}

.tab.active {
  background: #B3A2F0;
  color: #1F1F20;
}

.btn-add {
  display: block;
  width: 100%;
  padding: 0.8rem;
  margin-bottom: 1.5rem;
  background: #6BCF7F;
  color: #1F1F20;
  border: 2px solid #121212;
  border-radius: 10px;
  font-size: 1rem;
  font-weight: 400;
  cursor: pointer;
  transition: background 0.2s;
}

.btn-add:hover {
  background: #3E7148;
  border: 2px solid #000000;
}
</style>
