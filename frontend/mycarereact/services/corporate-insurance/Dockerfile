FROM nginxinc/nginx-unprivileged:stable-alpine

# Удаляем дефолтные файлы
USER root
RUN rm -f /etc/nginx/conf.d/default.conf && \
    rm -f /usr/share/nginx/html/index.html && \
    chown -R 101:101 /usr/share/nginx/html /etc/nginx/conf.d
USER 101  # Возвращаемся к unprivileged-пользователю

COPY services/corporate-insurance/.ci/default.conf /etc/nginx/conf.d/default.conf
COPY --chown=101:101 build/corporate-insurance /usr/share/nginx/html
EXPOSE 8085
CMD ["nginx", "-g", "daemon off;"]