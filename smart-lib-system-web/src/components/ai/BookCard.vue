<template>
  <div class="book-card" @click="handleClick">
    <div class="book-info">
      <h4 class="book-title">📚 {{ book.title }}</h4>
      <p class="book-author">作者：{{ book.author }}</p>
      <p class="book-category">分类：{{ book.categoryName || book.category_name || '未分类' }}</p>
      <p class="book-available">
        可借阅：
        <span :class="availableClass">{{ book.availableCopies || book.available_copies || 0 }}本</span>
      </p>
      <p v-if="book.reason" class="book-reason">{{ book.reason }}</p>
    </div>
  </div>
</template>

<script setup>
import { computed } from 'vue';
import { useRouter } from 'vue-router';

const props = defineProps({
  book: {
    type: Object,
    required: true
  }
});

const router = useRouter();

const availableClass = computed(() => {
  const available = props.book.availableCopies || props.book.available_copies || 0;
  return available > 0 ? 'available' : 'unavailable';
});

const handleClick = () => {
  // 跳转到图书详情页面（如果有的话）
  // router.push(`/books/${props.book.bookId}`);
  console.log('点击图书卡片:', props.book);
};
</script>

<style scoped>
.book-card {
  display: flex;
  gap: 12px;
  padding: 12px;
  background: #f8f9fa;
  border-radius: 8px;
  cursor: pointer;
  transition: all 0.3s ease;
  margin-bottom: 8px;
}

.book-card:hover {
  background: #e9ecef;
  transform: translateY(-2px);
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
}

.book-info {
  flex: 1;
  display: flex;
  flex-direction: column;
  gap: 4px;
}

.book-title {
  margin: 0;
  font-size: 14px;
  font-weight: 600;
  color: #212529;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.book-author,
.book-category,
.book-available {
  margin: 0;
  font-size: 12px;
  color: #6c757d;
}

.book-available .available {
  color: #28a745;
  font-weight: 600;
}

.book-available .unavailable {
  color: #dc3545;
  font-weight: 600;
}

.book-reason {
  margin: 4px 0 0 0;
  font-size: 12px;
  color: #495057;
  line-height: 1.4;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}
</style>
