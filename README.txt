TheKnife - Laboratorio Interdisciplinare B
=========================================

Autori: vedi il file autori.txt


CONTENUTO DEL REPOSITORY
------------------------
src/       codice sorgente (package theknife), immagini dell'interfaccia (src/immagini)
           e script SQL per creare il database (src/database)
lib/       librerie esterne (driver JDBC di PostgreSQL)
bin/       eseguibili: serverTK.jar e clientTK.jar
doc/       manuale utente, manuale tecnico, javadoc generata, diagrammi ER e UML
pom.xml    file di build di Maven


1. REQUISITI
------------
- Java 17 o una versione più recente (il JDK, se si vuole ricompilare)
- PostgreSQL, installato e avviato (noi abbiamo usato la versione 17)
- Maven (noi abbiamo usato la versione 3.9.11)

La prima volta che si usa Maven serve internet, perché scarica i suoi plugin.

Tutti i comandi che seguono vanno scritti nel terminale, dalla cartella principale
del progetto, cioè quella che contiene il file pom.xml.


2. CREAZIONE DEL DATABASE
-------------------------
Al posto di PASSWORD va scritta la password dell'utente postgres di PostgreSQL:

    mvn -Pdatabase "-Dpassword=PASSWORD"

Il comando crea il database dbtk, le tabelle e i 102 ristoranti iniziali. Alla fine
deve comparire BUILD SUCCESS.

Se l'utente non è postgres, o se PostgreSQL è su un altro computer, si aggiungono:

    mvn -Pdatabase "-Dpassword=PASSWORD" "-Dutente=UTENTE" "-Dhost=INDIRIZZO"

ATTENZIONE: il comando va usato solo la prima volta, oppure per ripartire da zero.
Se il database esiste già, cancella gli utenti, le recensioni, i preferiti e i
ristoranti aggiunti. In questo caso Maven segnala con un errore che dbtk esiste già,
ma va avanti lo stesso: conta che alla fine ci sia BUILD SUCCESS.

Senza Maven: creare da pgAdmin un database vuoto chiamato dbtk ed eseguire, in
quest'ordine, src/database/crea_tabelle.sql e src/database/dati.sql.


3. COMPILAZIONE CON MAVEN
-------------------------
I due jar sono già pronti nella cartella bin, quindi per usare il programma non serve
compilare. Per compilare il progetto e ricreare i jar (con server e client chiusi):

    mvn package

Per generare la javadoc nella cartella doc/javadoc:

    mvn javadoc:javadoc


4. ESECUZIONE
-------------
Prima si avvia il server:

    java -jar bin/serverTK.jar

Si apre una finestra che chiede l'host del database (localhost se è sullo stesso
computer), l'utente e la password di PostgreSQL. Il server resta acceso finché non si
preme "Spegni server".

Poi, da un altro terminale, si avvia il client. Se ne possono aprire più di uno:

    java -jar bin/clientTK.jar

Se il server è su un altro computer, il client ne chiede l'indirizzo. In questo caso il
firewall del computer con il server deve permettere le connessioni a Java.

Non ci sono utenti già registrati: si creano dal programma. Per provare la ricerca si
può usare la città Tokyo, nazione Giappone.


5. LIBRERIE USATE
-----------------
L'unica libreria esterna è il driver JDBC di PostgreSQL, versione 42.7.4, che serve al
server per collegarsi al database. Non bisogna installarla: Maven la scarica da solo e
la mette dentro serverTK.jar. La copia nella cartella lib serve solo per aprire il
progetto con Eclipse.
