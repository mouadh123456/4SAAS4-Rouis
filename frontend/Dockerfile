# Etape 1 : construire le site Angular
FROM node:24-alpine AS build
WORKDIR /app
COPY package.json package-lock.json ./
# Scripts executes un par un : evite l erreur ETXTBSY d esbuild
RUN npm ci --foreground-scripts
COPY . .
RUN npm run build

# Etape 2 : servir les fichiers avec nginx
FROM nginx:1.29-alpine
COPY nginx.conf /etc/nginx/conf.d/default.conf
COPY --from=build /app/dist/frontend/browser /usr/share/nginx/html
EXPOSE 80
