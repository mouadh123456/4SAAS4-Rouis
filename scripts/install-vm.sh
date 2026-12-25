#!/usr/bin/env bash
# Installe Java 17 (projet), Java 21 (Jenkins), Maven, Docker et Jenkins sur Ubuntu.
# Usage : bash scripts/install-vm.sh
set -euo pipefail

sudo apt-get update
sudo apt-get install -y git curl wget ca-certificates fontconfig maven openjdk-17-jdk openjdk-21-jre

# Docker (script officiel), avec le plugin "docker compose"
if ! dpkg -s docker-ce >/dev/null 2>&1; then
    curl -fsSL https://get.docker.com -o /tmp/get-docker.sh
    sudo sh /tmp/get-docker.sh
fi

# Jenkins LTS (depot officiel)
sudo mkdir -p /etc/apt/keyrings
sudo wget -qO /etc/apt/keyrings/jenkins-keyring.asc https://pkg.jenkins.io/debian-stable/jenkins.io-2026.key
echo "deb [signed-by=/etc/apt/keyrings/jenkins-keyring.asc] https://pkg.jenkins.io/debian-stable binary/" \
    | sudo tee /etc/apt/sources.list.d/jenkins.list >/dev/null
sudo apt-get update
sudo apt-get install -y jenkins

# Autoriser Jenkins et l'utilisateur courant a utiliser Docker
sudo usermod -aG docker jenkins
sudo usermod -aG docker "$USER"

# Reglage requis par SonarQube (Elasticsearch)
echo "vm.max_map_count=524288" | sudo tee /etc/sysctl.d/99-sonarqube.conf >/dev/null
sudo sysctl --system >/dev/null

sudo systemctl enable jenkins
sudo systemctl restart jenkins

echo "Jenkins : http://localhost:8080"
echo "Mot de passe initial : sudo cat /var/lib/jenkins/secrets/initialAdminPassword"
echo "Deconnecte-toi puis reconnecte-toi pour utiliser docker sans sudo."
