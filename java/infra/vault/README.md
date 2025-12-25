Hashicorp Vault

В случае, если под перезапуститься, vault-0 нужно проинициализировать. Делается это с помощью команды:

kubectl -n vault exec vault-0 -- vault operator unseal {ключ из файла cluser-keys.txt}

Файл находиться в Маттермосте в канале My Care(General)/DevOps с названием "cluster-keys.txt"
Эту команду нужно повторить трижды с любыми тремя из четырех кодов.

Крайняя строка - root token. Нужен для того, чтобы авторизоваться в Vault