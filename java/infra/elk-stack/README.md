# elk-stack

### Заметки

## Если понадобится enrollment-token
В контейнере с elasticsearch сделать
<pre>./bin/elasticsearch-create-enrollment-token --scope kibana</pre>
Полученный токен скопировать в вебморду (будет понятно, куда)

## Kibana Devtools
Там можно запускать всякие хитрые запросы. Например такой, чтобы посмотреть маппинг Filebeat:
<pre>#GET filebeat-*/_mapping</pre>

## Образы
Можно было бы использовать образы
<pre>docker.elastic.co/elasticsearch/elasticsearch:8.18.2
docker.elastic.co/logstash/logstash:8.18.2
docker.elastic.co/kibana/kibana:8.18.2
docker.elastic.co/beats/filebeat:8.18.2
</pre>
но он забанен

## filebeat.yml
Геморрой с правами доступа к файлу. Под Linux лечится так:
<pre>chmod go-w ./filebeat.yml</pre>
Под Windows добавить в docker-compose:
<pre>command: filebeat -e -strict.perms=false</pre>