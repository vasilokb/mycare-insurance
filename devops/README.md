# MyCare(Insurance)



## Overview

### <a id="Cluster Info">Tech</a>

| Name                  | Addr IP      | Roles         |
|-----------------------|--------------|---------------|
| my-care-k8s-master    | 172.17.1.72  | control-plane |
| my-care-k8s-worker1   | 172.17.1.31  | worker        |
| my-care-k8s-worker2   | 172.17.1.111 | worker        |
| my-care-k8s-worker3   | 172.17.1.44  | worker        |
| my-care-k8s-worker4   | 172.17.1.61  | worker        |

## <a id="services">Services</a>

### <a id="React">React (namespace front-ins)</a>

| Name                      | ClusterIP/NodePort | Creds (Login/Pass)                                                                                |
|---------------------------|--------------------|---------------------------------------------------------------------------------------------------|
| admin-panel              | 8086:31015         | none                                                 |
| auth               | 8082:31017         | none                                                                                              |
| corporate-insurance | 8085:31013         | none |
| header               | 8081:31080           | none                                                                             |
| host                   | 8080:31021        | none                                                                            |
| insurance                     | 8083:31011         | none                                                                            |
| private-cabinet                 | 8084:31019         | none                                                                                              |
| work-panel                 | 8087:31016        | none                                                                                              |
### <a id="Keycloak">Keycloak (namespace keycloak)</a>
| Name                      | ClusterIP/NodePort | Creds (Login/Pass)                                                                                |
|---------------------------|--------------------|---------------------------------------------------------------------------------------------------|
| keycloak-service              | 8080:31000         | javaadmin / admin                                                  |
| keycloak-db              | 5432:----         | keycloak / password                                                  |

### <a id="JAVA">JAVA (namespace java-ins)</a>
| Name                      | ClusterIP/NodePort | Creds (Login/Pass)                                                                                |
|---------------------------|--------------------|---------------------------------------------------------------------------------------------------|
| postgres-service              | 5432:31113         | mycruser / mycrpasswd                                                  |
| pgadmin-service              | 80:31114         | http://172.17.1.72:31114 / Admin                                                  |
| api-gateway-service              | 9000:30009         | none                                                  |
 info-service-service              | 8087:32083         | none                                                  |
### <a id="Redis">Redis (namespace redis)</a>
| Name                      | ClusterIP/NodePort | Creds (Login/Pass)                                                                                |
|---------------------------|--------------------|---------------------------------------------------------------------------------------------------|
| redis              | 6379:31115         | default / MyRedisPass!2025                                                  |
### <a id="Kafka">Kafka (namespace kafka-ins)</a>
| Name                      | ClusterIP/NodePort | Creds (Login/Pass)                                                                                |
|---------------------------|--------------------|---------------------------------------------------------------------------------------------------|
| kafka-ui      | 8080:31022         | none                                                                                              |
| kafka-0      | 9094:31081         | none                                                                                              |
| kafka-1      | 9094:31082        | none                                                                                              |
| kafka-2      | 9094:31083         | none                                                                                              |
### <a id="Minio">Minio (namespace minio)</a>
| Name                      | ClusterIP/NodePort | Creds (Login/Pass)                                                                                |
|---------------------------|--------------------|---------------------------------------------------------------------------------------------------|
| minio-ui      | 9001:30031         | minioadmin/miniopasswd                                                                                              |
| minio-{0,1,2}      | 9000:30030         | none                                                                                              |

### <a id="ArgoCD">ArgoCD (namespace argocd)</a>
| Name                      | ClusterIP/NodePort | Creds ArgoCD UI (Login/Pass)                                                                                |
|---------------------------|--------------------|---------------------------------------------------------------------------------------------------|
| argocd      | ----:----        | admin/Q2axE-NPmGNtaqXM  

Для доступа к ArgoCD UI делаем port-forward на хосте 8080:443                                         

### <a id="Vault">Vault (namespace vault)</a>
| Name                      | ClusterIP/NodePort | Creds Vault (Login/Pass)                                                                                |
|---------------------------|--------------------|---------------------------------------------------------------------------------------------------|
| Vault-0      | ----:31500        | root token в файле cluster-keys.txt  

                                       
