<template>
  <div class="ghost-form">
    <h3>Добавить нового призрака</h3>
    <form @submit.prevent="submit">
      <div class="field">
        <label>Название</label>
        <input v-model="form.name" placeholder="Например: Деоген" required />
      </div>

      <div class="field">
        <label>Доказательства (выберите 3)</label>
        <div class="evidence-select">
          <label v-for="e in allEvidence" :key="e" class="checkbox-label">
            <input type="checkbox" :value="e" v-model="form.evidence" />
            {{ e }}
          </label>
        </div>
      </div>

      <div class="field">
        <label>Скорость</label>
        <select v-model="form.speed" required>
          <option value="Медленно">Медленно</option>
          <option value="Нормально">Нормально</option>
          <option value="Быстро">Быстро</option>
        </select>
      </div>

      <div class="field">
        <label>Рассудок для охоты</label>
        <select v-model="form.huntSanity" required>
          <option value="<50%">&lt;50%</option>
          <option value="=50%">=50%</option>
          <option value=">50%">&gt;50%</option>
          <option value=">80%">&gt;80%</option>
        </select>
      </div>

      <div class="field">
        <label>Заметка охотника</label>
        <textarea v-model="form.note" rows="3" placeholder="Краткое описание поведения..." required></textarea>
      </div>

      <div class="form-actions">
        <button type="submit" class="btn-submit" :disabled="form.evidence.length !== 3">
          Добавить
        </button>
        <button type="button" class="btn-cancel" @click="$emit('cancel')">Отмена</button>
      </div>
    </form>
  </div>
</template>

<script>
export default {
  name: 'GhostForm',
  emits: ['submit', 'cancel'],
  data() {
    return {
      allEvidence: [
        'ЭМП 5',
        'Проектор',
        'Ультрафиолет',
        'Минусовая',
        'Огонёк',
        'Блокнот',
        'Радиоприёмник'
      ],
      form: {
        name: '',
        evidence: [],
        speed: 'Нормально',
        huntSanity: '<50%',
        note: ''
      }
    }
  },
  methods: {
    submit() {
      if (this.form.evidence.length !== 3) return
      this.$emit('submit', { ...this.form, status: 'active' })
    }
  }
}
</script>

<style scoped>
.ghost-form {
  background: #27272a;
  border: 1px solid #B3A2F0;
  border-radius: 15px;
  padding: 1.5rem;
  margin-bottom: 1.5rem;
  box-shadow: 0.5em 1em 0.5em 0em rgba(64, 73, 59, 0.281);
}

.ghost-form h3 {
  color: #B3A2F0;
  margin-bottom: 1rem;
  font-size: 1.1rem;
}

.field {
  margin-bottom: 1rem;
}

.field label {
  display: block;
  font-size: 0.85rem;
  color: #8a8690;
  margin-bottom: 0.3rem;
}

.field input,
.field select,
.field textarea {
  width: 100%;
  background: #1F1F20;
  border: 1px solid #3a3a3f;
  border-radius: 8px;
  color: #C9C6CF;
  padding: 0.6rem 0.8rem;
  font-size: 0.95rem;
  font-family: inherit;
}

.field input:focus,
.field select:focus,
.field textarea:focus {
  outline: none;
  border-color: #B3A2F0;
}

.field textarea {
  resize: vertical;
}

.evidence-select {
  display: flex;
  flex-wrap: wrap;
  justify-content: space-evenly;
  gap: 0.5rem;
}

.checkbox-label {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  text-align: center;
  gap: 0.3rem;
  font-size: 0.85rem;
  color: #C9C6CF;
  cursor: pointer;
  background: #1F1F20;
  padding: 0.3rem 0.6rem;
  border-radius: 8px;
  border: 1px solid #3a3a3f;
  min-width: 120px;
}

.checkbox-label:has(input:checked) {
  border-color: #B3A2F0;
  background: rgba(179, 162, 240, 0.15);
}

.form-actions {
  display: flex;
  gap: 0.8rem;
  margin-top: 1rem;
}

.btn-submit {
  flex: 1;
  padding: 0.7rem;
  background: #3E7148;
  color: #0C0C0C;
  border: 2px solid #121212;
  border-radius: 10px;
  font-size: 1rem;
  cursor: pointer;
}

.btn-submit:hover {
  background: #6BCF7F;
  color: #0C0C0C;
}

.btn-submit:disabled {
  background: #1F1F20;
  color: #555;
  border: 2px solid #121212;
  cursor: not-allowed;
}

.btn-cancel {
  flex: 1;
  padding: 0.7rem;
  background: #894343;
  color: #0C0C0C;
  border: 2px solid #121212;
  border-radius: 10px;
  font-size: 1rem;
  cursor: pointer;
}
.btn-cancel:hover{
  background: #FF7575;
  color: #0C0C0C;
}
</style>
