# Подключение нового worker-node к Kubernetes кластеру

## Шаг 1 - Подготовка нового сервера (worker node)

### 1. Отключить SWAP
Подкачка файлов может привезти к нестабильной работе. Поэтому ее нужно выключить.
``` bash
sudo swapoff -a
sudo sed -i '/ swap / s/^/#/' /etc/fstab
```

### 2. Настроить модули ядра
Настройка модулей ядра для стабильной работы сети в k8s.
``` bash
cat <<EOF | sudo tee /etc/modules-load.d/k8s.conf
overlay
br_netfilter
EOF

sudo modprobe overlay
sudo modprobe br_netfilter
```

### 3. Настроить sysctl
Настройка для функционирования маршрутизации между контейнерами.
``` bash
cat <<EOF | sudo tee /etc/sysctl.d/k8s.conf
net.bridge.bridge-nf-call-iptables = 1
net.ipv4.ip_forward = 1
net.bridge.bridge-nf-call-ip6tables = 1
EOF

sudo sysctl --system
```

### 4. Установить container runtime (containerd)
Установка среды в которой будут работать контейнеры. 
``` bash
sudo apt-get update
sudo apt-get install -y containerd
```

Создать конфигурацию containerd:

``` bash
sudo containerd config default | sudo tee /etc/containerd/config.toml
```

Включить systemd-cgroup:

``` bash
sudo sed -i 's/SystemdCgroup = false/SystemdCgroup = true/' /etc/containerd/config.toml
sudo systemctl restart containerd
sudo systemctl enable containerd
```

### 5. Установить kubeadm, kubelet, kubectl
Установка основных компонентов K8s.
``` bash
sudo apt-get update
sudo apt-get install -y apt-transport-https ca-certificates curl
sudo curl -fsSL https://pkgs.k8s.io/core:/stable:/v1.30/deb/Release.key   | sudo gpg --dearmor -o /etc/apt/keyrings/kubernetes-apt-keyring.gpg
```

Добавить репозиторий:

``` bash
echo "deb [signed-by=/etc/apt/keyrings/kubernetes-apt-keyring.gpg] https://pkgs.k8s.io/core:/stable:/v1.30/deb/ /" | sudo tee /etc/apt/sources.list.d/kubernetes.list
```

Установить компоненты:

``` bash
sudo apt-get update
sudo apt-get install -y kubelet kubeadm kubectl
sudo apt-mark hold kubelet kubeadm kubectl
```
### 6. Настроить CNI (Calico)
CNI настраивается для выдачи каждому поду уникальный IP-адрес и возможности общаться с другими подами, нодами и внешним миром.
``` bash
sudo mkdir -p /etc/cni/net.d
sudo tee /etc/cni/net.d/10-calico.conflist << 'EOF'
{
  "name": "k8s-pod-network",
  "cniVersion":"0.3.1",
  "plugins":[
    {
      "datastore_type": "kubernetes",
      "nodename": "my-care-k8s-worker5",
      "type": "calico",
      "log_level": "info",
      "log_file_path": "/var/log/calico/cni/cni.log",
      "ipam": {
        "type": "calico-ipam",
        "assign_ipv4": "true"
      },
      "policy": {
        "type": "k8s"
      },
      "kubernetes": {
        "kubeconfig": "/etc/cni/net.d/calico-kubeconfig"
      }
    },
    {
      "type":"portmap",
      "capabilities": {
        "portMappings": true
      }
    },
    {
      "type":"bandwidth",
      "capabilities": {
        "bandwidth": true
      }
    }
  ]
}
EOF
```
### 7. Создать kubeconfig для Calico

``` bash

sudo mkdir -p /var/log/calico/cni
sudo chmod 755 /var/log/calico/cni

sudo tee /etc/cni/net.d/calico-kubeconfig << 'EOF'
apiVersion: v1
kind: Config
clusters:
- name: local
  cluster:
    server: https://<MASTER_IP>:6443
    certificate-authority-data: <CA_CERT_FROM_MASTER>
users:
- name: calico
  user:
    token: <TOKEN_FROM_MASTER>
current-context: calico-context
contexts:
- name: calico-context
  context:
    cluster: local
    user: calico
EOF
```

##  Шаг 2 - Присоединение worker-ноды к кластеру
 Сначала получим команду для присоединения. Для этого на мастере выполним команду:
``` bash
kubeadm token create --print-join-command
```
А результат этой команды уже выыполним на новой worker-ноде. 

##  Шаг 3 - Проверка статуса ноды (на master)

``` bash
kubectl get nodes
```
``` bash
NAME                  STATUS   ROLES           AGE    VERSION
my-care-k8s-master    Ready    control-plane   143d   v1.32.9
my-care-k8s-worker1   Ready    worker          143d   v1.31.13
my-care-k8s-worker2   Ready    worker          143d   v1.31.13
my-care-k8s-worker3   Ready    worker          142d   v1.31.13
my-care-k8s-worker4   Ready    worker          116d   v1.31.13
my-care-k8s-worker5   Ready    worker          85s    v1.30.14
```