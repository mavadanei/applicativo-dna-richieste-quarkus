# Copia solo il jar già compilato dal task Maven precedente
FROM harbor.afis.interno.it/openshift-prod/ubi9/openjdk-21:1.21
# Mantieni l'utente di default (jboss)
USER jboss
# Crea directory di lavoro
WORKDIR /deployments
# Copia solo il jar compilato dalla directory target
# Il task Maven precedente avrà già prodotto il jar
COPY target/*-runner.jar app.jar
# Esponi la porta del servizio
EXPOSE 8083
# Comando di avvio ottimizzato per Quarkus
ENTRYPOINT ["java", "-jar", "app.jar"]
