import { createRouter, createWebHashHistory } from 'vue-router';
import { useAuth } from '../stores/auth';
import SignIn from '../components/SignIn.vue';
import Settings from '../components/Settings.vue';
import MyDashboard from '../components/MyDashboard.vue';

// Dynamic imports for module components
import Cables from '../components/Cables.vue';
import CableDetail from '../components/CableDetail.vue';
import CableEndpoints from '../components/CableEndpoints.vue';
import CableEndpointDetail from '../components/CableEndpointDetail.vue';
import CablePaths from '../components/CablePaths.vue';
import CablePathDetail from '../components/CablePathDetail.vue';

const routes = [
  {
    path: '/',
    name: 'home',
    redirect: '/dashboard'
  },
  {
    path: '/dashboard',
    name: 'Dashboard',
    component: MyDashboard
  },
  
  // Dynamic module routes
  {
    path: '/cables',
    name: 'Cables',
    component: Cables
  },
  {
    path: '/cable/:id',
    name: 'CableDetail',
    component: CableDetail,
    props: true
  },
  {
    path: '/cableEndpoints',
    name: 'CableEndpoints',
    component: CableEndpoints
  },
  {
    path: '/cableEndpoint/:id',
    name: 'CableEndpointDetail',
    component: CableEndpointDetail,
    props: true
  },
  {
    path: '/cablePaths',
    name: 'CablePaths',
    component: CablePaths
  },
  {
    path: '/cablePath/:id',
    name: 'CablePathDetail',
    component: CablePathDetail,
    props: true
  },

  // Core application routes
  {
    path: '/signin',
    name: 'SignIn',
    component: SignIn
  },
//  {
//    path: '/users',
//    name: 'Users',
//    component: Users,
//    meta: { requiresAuth: true }
//  },
  {
    path: '/settings',
    name: 'Settings',
    component: Settings,
    meta: { requiresAuth: true }
  },
  {
    path: '/:pathMatch(.*)*',
    redirect: '/dashboard'
  }
];

const router = createRouter({
  history: createWebHashHistory(import.meta.env.BASE_URL),
  routes,
  scrollBehavior(to, from, savedPosition) {
    return savedPosition || { top: 0 };
  }
});

// Navigation guard for authentication
router.beforeEach((to, from, next) => {
  const auth = useAuth();
  
  if (to.meta.requiresAuth && !auth.isAuthenticated) {
    next({ name: 'SignIn', query: { redirect: to.fullPath } });
  } else if (to.name === 'SignIn' && auth.isAuthenticated) {
    next({ name: 'Dashboard' });
  } else {
    next();
  }
});

export default router;
