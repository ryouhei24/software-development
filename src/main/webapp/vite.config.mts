/// <reference types="node" />
import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'
import * as path from 'path'
import { fileURLToPath } from 'url'

const rootDir = fileURLToPath(new URL('.', import.meta.url))
const isQuarkus = process.env.BUILD_TARGET === 'quarkus'

export default defineConfig({
    plugins: [vue()],
    resolve: { alias: { '@': path.resolve(rootDir, 'src') } },
    server: {
        port: 5173,
        proxy: { '/api': { target: 'http://localhost:8080', changeOrigin: true } }
    },
    build: {
        outDir: isQuarkus
            ? path.resolve(rootDir, '../resources/META-INF/resources')
            : 'dist',
        emptyOutDir: !isQuarkus
    }
})
