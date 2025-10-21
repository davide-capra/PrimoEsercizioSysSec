# Tomcat CVE-2025-24813 Lab (Tomcat 9.0.98)

ATTENZIONE: ambiente vulnerabile creato intenzionalmente a scopo didattico.
Esegui solo in rete isolata/VM/air-gapped.

## Contenuto
- docker-compose.yml : avvia Tomcat 9.0.98 con bind della webapp nella cartella webapp/
- tomcat_conf/server.xml : estratto che abilita la PersistentManager (session persistence su file)
- webapp/ : contenuti della webapp (UploadServlet, web.xml, flag in WEB-INF)
- exploit.py : scaffold sicuro (non contiene PoC exploit funzionante)
- Dockerfile : opzionale per buildare la WAR e copiarla in Tomcat

## Esecuzione rapida
1. (Opzionale) builda la war:
   cd tomcat_ctf/webapp
   mvn package

2. Avvia con docker-compose:
   docker compose up --build
   (o `docker-compose up --build` a seconda della versione Docker)

3. Verifica:
   - apri http://localhost:8080
   - esegui: python3 exploit.py --target http://localhost:8080

## Nota per l'orale
Preparati a spiegare:
- cosa è il DefaultServlet e perché `readonly=false` è pericoloso;
- cosa è partial PUT e come può permettere di manipolare file esistenti;
- come la session persistence su file rende possibile influenzare il contenuto delle sessioni;
- come una gadget chain in deserializzazione può tradursi in RCE (solo teoria e diagrammi, non PoC).
