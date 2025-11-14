<script setup lang="ts">
import { computed } from 'vue';
import { useRouter, useRoute } from 'vue-router';

const router = useRouter();
const route = useRoute();

const navigationItems = [
  {
    name: 'Accounts',
    icon: '👥',
    route: 'accounts',
    path: '/accounts'
  },
  {
    name: 'Customers',
    icon: '🛒',
    route: 'customers',
    path: '/customers'
  },
  {
    name: 'Transactions',
    icon: '💳',
    route: 'transactions',
    path: '/transactions'
  },
  {
    name: 'Plans',
    icon: '📋',
    route: 'plans',
    path: '/plans'
  },
  {
    name: 'Events',
    icon: '📅',
    route: 'events',
    path: '/events'
  }
];

const isActiveRoute = (routeName: string) => {
  return route.name === routeName || route.path.startsWith(`/${routeName}`);
};

const navigateTo = (path: string) => {
  router.push(path);
};
</script>

<template>
  <nav class="navigation-sidebar">
    <div class="nav-header">
      <h2 class="nav-title">Navigation</h2>
    </div>
    
    <div class="nav-items">
      <button
        v-for="item in navigationItems"
        :key="item.route"
        @click="navigateTo(item.path)"
        :class="['nav-item', { active: isActiveRoute(item.route) }]"
      >
        <span class="nav-icon">{{ item.icon }}</span>
        <span class="nav-label">{{ item.name }}</span>
      </button>
    </div>
  </nav>
</template>

<style scoped>
.navigation-sidebar {
  width: 240px;
  height: 100vh;
  background: var(--color-bg-medium);
  border-right: 1px solid var(--color-border-light);
  display: flex;
  flex-direction: column;
  position: fixed;
  left: 0;
  top: 0;
  z-index: 100;
  padding-top: 80px;
}

.nav-header {
  padding: 24px 20px 16px;
  border-bottom: 1px solid var(--color-border-light);
}

.nav-title {
  font-size: 1.1rem;
  font-weight: 600;
  margin: 0;
  color: var(--color-text-primary);
}

.nav-items {
  flex: 1;
  padding: 16px 12px;
  display: flex;
  flex-direction: column;
  gap: 4px;
}

.nav-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 12px 16px;
  background: transparent;
  border: none;
  border-radius: 8px;
  color: var(--color-text-secondary);
  cursor: pointer;
  transition: all 0.2s ease;
  font-size: 0.95rem;
  font-weight: 500;
  text-align: left;
  width: 100%;
}

.nav-item:hover {
  background: var(--color-bg-light);
  color: var(--color-text-primary);
  transform: translateX(2px);
}

.nav-item.active {
  background: linear-gradient(135deg, var(--color-primary), var(--color-primary-dark));
  color: var(--color-text-primary);
  font-weight: 600;
  box-shadow: 0 2px 8px rgba(52, 152, 219, 0.3);
}

.nav-item.active:hover {
  transform: translateX(0);
}

.nav-icon {
  font-size: 1.2rem;
  flex-shrink: 0;
}

.nav-label {
  flex: 1;
}

@media (max-width: 768px) {
  .navigation-sidebar {
    width: 200px;
    transform: translateX(-100%);
    transition: transform 0.3s ease;
  }
  
  .navigation-sidebar.open {
    transform: translateX(0);
  }
}
</style>