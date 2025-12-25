FROM nginxinc/nginx-unprivileged:stable-alpine
COPY .ci/default.conf /etc/nginx/conf.d/default.conf
COPY build /usr/share/nginx/html
EXPOSE 8082
CMD ["nginx", "-g", "daemon off;"]