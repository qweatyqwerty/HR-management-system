import { defineConfig } from 'vite';
import vue from '@vitejs/plugin-vue2';
import { resolve } from 'path';

export default defineConfig({
  plugins: [vue()],
  resolve: {
    alias: {
      '@': resolve(__dirname, 'src'),
    },
  },
  server: {
    port: 5173,
    proxy: {
      '/login': {
        target: 'http://localhost:8080',
        changeOrigin: true,
      },
      '/user/info': {
        target: 'http://localhost:8080',
        changeOrigin: true,
      },
      '/employeeMasterList': {
        target: 'http://localhost:8080',
        changeOrigin: true,
      },
      '/departmentMasterList': {
        target: 'http://localhost:8080',
        changeOrigin: true,
      },
    },
  },
});
