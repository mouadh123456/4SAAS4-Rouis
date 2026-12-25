#!/usr/bin/env bash
# Deploie l'application dans Minikube.
# Usage : DOCKERHUB_USER=... IMAGE_TAG=... bash scripts/deploy-k8s.sh
set -euo pipefail

# Demarre le cluster si besoin ; le port 30080 est publie sur localhost
minikube status >/dev/null 2>&1 || minikube start --driver=docker --cpus=2 --memory=2200 --ports=30080:30080

K="kubectl --context minikube"

# Mot de passe MySQL genere une seule fois, jamais stocke dans Git
$K get secret mysql-secret >/dev/null 2>&1 \
    || $K create secret generic mysql-secret --from-literal=password="$(openssl rand -hex 16)"

for f in mysql backend frontend; do
    sed -e "s|DOCKERHUB_USER/|$DOCKERHUB_USER/|" -e "s|:IMAGE_TAG|:$IMAGE_TAG|" "k8s/$f.yaml" | $K apply -f -
done

for d in mysql backend frontend; do
    $K rollout status "deployment/$d" --timeout=300s
done
$K get pods
