#FROM node:20.12.1
#WORKDIR ./
#COPY package*.json ./
#RUN npm install
#COPY . .
#RUN npm run build
#EXPOSE 8080
#CMD ["npm", "run", "start"]

FROM nginxinc/nginx-unprivileged:stable-alpine
COPY .ci/default.conf /etc/nginx/conf.d/default.conf
COPY build /usr/share/nginx/html
EXPOSE 8081
CMD ["nginx", "-g", "daemon off;"]
