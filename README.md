# Lab 19 Git : Persistance Kubernetes — Volumes, PV, PVC et StorageClass

Dépôt : `https://github.com/lahsainiyassine/lab19-git`

Persistance Kubernetes complète avec `emptyDir`, `PersistentVolume` (`pv-mysql`, 10Gi), `PersistentVolumeClaim` (`pvc-mysql`), `MySQL` (`Secret` + PVC), application Spring Boot JPA (`users` & `products`), et `StorageClass` dynamique `standard` (PVC 3Gi).

## Commandes principales

```bash
.\mvnw.cmd clean package
kubectl apply --dry-run=client -f k8s/
kubectl apply -f k8s/
```

## Captures d'écran d'exécution

### 1. Endpoints live JPA `/users` & `/products` validant la persistance
![Endpoints live JPA `/users` & `/products` validant la persistance](screenshots/01-api-persistance-users-products.png)

### 2. Validation `kubectl apply --dry-run=client` sur les 8 manifests
![Validation `kubectl apply --dry-run=client` sur les 8 manifests](screenshots/02-kubectl-dry-run-pv-pvc-sc.png)

### 3. Définitions `PersistentVolume`, `PersistentVolumeClaim` et `StorageClass`
![Définitions `PersistentVolume`, `PersistentVolumeClaim` et `StorageClass`](screenshots/03-manifests-pv-pvc-et-mysql.png)
