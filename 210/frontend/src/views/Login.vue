<template>
  <div class="min-h-screen flex items-center justify-center bg-gradient-to-br from-blue-500 to-purple-600 p-4">
    <div class="bg-white bg-opacity-95 p-8 rounded-2xl shadow-2xl w-full max-w-md backdrop-filter backdrop-blur-sm transform transition-all hover:scale-105 duration-300">
      <h2 class="text-3xl font-bold text-center text-gray-800 mb-8">欢迎回来</h2>
      
      <form @submit.prevent="handleLogin" class="space-y-6">
        <div>
          <label class="block text-sm font-bold text-gray-700 mb-2">用户名</label>
          <input v-model="username" type="text" required 
            class="w-full px-4 py-3 border border-gray-300 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-transparent outline-none transition-all duration-200"
            placeholder="请输入用户名" />
        </div>
        
        <div>
          <label class="block text-sm font-bold text-gray-700 mb-2">密码</label>
          <input v-model="password" type="password" required 
            class="w-full px-4 py-3 border border-gray-300 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-transparent outline-none transition-all duration-200"
            placeholder="请输入密码" />
        </div>

        <div v-if="error" class="bg-red-50 border-l-4 border-red-500 p-4 rounded-md animate-pulse">
            <div class="flex">
                <div class="flex-shrink-0">
                    <svg class="h-5 w-5 text-red-400" viewBox="0 0 20 20" fill="currentColor">
                        <path fill-rule="evenodd" d="M10 18a8 8 0 100-16 8 8 0 000 16zM8.707 7.293a1 1 0 00-1.414 1.414L8.586 10l-1.293 1.293a1 1 0 101.414 1.414L10 11.414l1.293 1.293a1 1 0 001.414-1.414L11.414 10l1.293-1.293a1 1 0 00-1.414-1.414L10 8.586 8.707 7.293z" clip-rule="evenodd" />
                    </svg>
                </div>
                <div class="ml-3">
                    <p class="text-sm text-red-700">{{ error }}</p>
                </div>
            </div>
        </div>

        <button type="submit" :disabled="loading"
          class="w-full py-3 bg-gradient-to-r from-blue-600 to-purple-600 text-white font-bold rounded-lg shadow-md hover:from-blue-700 hover:to-purple-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-blue-500 transition-all transform active:scale-95 disabled:opacity-50 disabled:cursor-not-allowed">
          <span v-if="loading" class="flex items-center justify-center">
            <svg class="animate-spin -ml-1 mr-3 h-5 w-5 text-white" xmlns="http://www.w3.org/2001/svg" fill="none" viewBox="0 0 24 24">
              <circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4"></circle>
              <path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4zm2 5.291A7.962 7.962 0 014 12H0c0 3.042 1.135 5.824 3 7.938l3-2.647z"></path>
            </svg>
            登录中...
          </span>
          <span v-else>登录</span>
        </button>
      </form>

      <div class="mt-8 text-center">
        <p class="text-sm text-gray-500 mb-2">测试账号</p>
        <span class="inline-block px-4 py-2 bg-gray-100 rounded-full text-sm font-mono text-gray-600 border border-gray-200">
          admin / 123456
        </span>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue';
import { useRouter } from 'vue-router';
import { login } from '../api/auth';

const router = useRouter();
const username = ref('');
const password = ref('');
const error = ref('');
const loading = ref(false);

const handleLogin = async () => {
  loading.value = true;
  error.value = '';
  try {
    const res = await login(username.value, password.value);
    // Backend returns Result object: { code: 200, message: "...", data: "..." }
    if (res.code === 200) {
      localStorage.setItem('token', res.data);
      router.push('/dashboard');
    } else {
        // If the code is not 200, it's mostly likely an auth error
        error.value = '用户名或密码错误'; 
    }
  } catch (err) {
    console.error('Login error:', err);
    // Handle specific status codes if available in err response
    if (err.status === 401 || err.status === 403) {
         error.value = '用户名或密码错误';
    } else {
         error.value = '登录失败，请稍后重试'; // General error in Chinese
    }
  } finally {
    loading.value = false;
  }
};
</script>
