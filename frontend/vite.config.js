import { defineConfig } from "vite";
import react from "@vitejs/plugin-react";

export default defineConfig({
  plugins: [react()],

  server: {
    host: "0.0.0.0",
    port: 5173,
    strictPort: true,
    open: true
  },

  preview: {
    host: "0.0.0.0",
    port: 4173
  },

  resolve: {
    alias: {
      "@": "/src"
    }
  },

  build: {
    outDir: "dist",
    sourcemap: false,
    minify: "esbuild",

    chunkSizeWarningLimit: 1200,

    rollupOptions: {
      output: {
        manualChunks: {
          react: [
            "react",
            "react-dom"
          ],
          router: [
            "react-router-dom"
          ],
          markdown: [
            "react-markdown",
            "remark-gfm"
          ],
          axios: [
            "axios"
          ]
        }
      }
    }
  }
});