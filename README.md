# ShowTVTime

[![Java](https://img.shields.io/badge/Java-17-orange.svg)](https://www.oracle.com/java/)
[![JavaFX](https://img.shields.io/badge/JavaFX-17-blue.svg)](https://openjfx.io/)
[![SQLite](https://img.shields.io/badge/SQLite-3-lightgrey.svg)](https://www.sqlite.org/)
[![Maven](https://img.shields.io/badge/Maven-3.x-red.svg)](https://maven.apache.org/)

**ShowTVTime** és una aplicació d'escriptori completa dissenyada per al seguiment i la gestió personalitzada de sèries de televisió i pel·lícules. L'aplicació compta amb una interfície gràfica d'usuari interactiva i un sistema de persistència de dades que permet emmagatzemar l'historial de visualització de l'usuari offline.

Aquest projecte s'ha dissenyat seguint estrictament els patrons de disseny **Model-Vista-Controlador (MVC)** i **Data Access Object (DAO)**, aconseguint un codi altament desacoblat, modular i fàcil de mantenir o estendre.



## Característiques Principals

1. **Gestió de Catàleg Multimèdia**: Visualització de catàlegs diferenciats per a **Pel·lícules** i **Sèries**, amb opció de cerca per temàtica i ordenació alfabètica.
2. **Llistes d'Usuari en Temps Real**:
   * **Watched History**: Llista dels continguts ja visualitzats per l'usuari.
   * **Watch Next**: Elements seleccionats per a veure en el futur.
3. **Gestió de Comunitats i Grups**: Opcions per seguir nous grups d'usuaris o sol·licitar ser membre de grups existents.
4. **Estadístiques i Rànquings Globals**: Taula dels Top 10 continguts digitals més vistos de manera global a l'aplicació.
5. **Arquitectura de Persistència Dual (SQLite i Mock)**: Suporta tant la connexió real a bases de dades SQLite local com un proveïdor de dades en memòria per a proves.



## Tecnologies Utilitzades

* **Llenguatge de Programació**: [Java 17](https://www.oracle.com/java/)
* **Interfície Gràfica (GUI)**: [JavaFX 17](https://openjfx.io/) amb definició d'escenes mitjançant **FXML**.
* **Gestor de Projecte i Dependències**: [Apache Maven](https://maven.apache.org/)
* **Base de Dades**: [SQLite](https://www.sqlite.org/) amb connexió mitjançant el driver JDBC de Xerial.
* **Biblioteques de GUI Extenses**:
  * **ControlsFX**: Per a components interactius avançats.
  * **FormsFX**: Per a la validació dinàmica de camps de formularis.
  * **BootstrapFX**: Integració de classes CSS inspirades en Bootstrap per a aplicacions JavaFX.
* **Entorn de Proves (Testing)**: [JUnit 5](https://junit.org/junit5/) i [Cucumber](https://cucumber.io/) (Desenvolupament orientat a comportament - BDD).



## Disseny i Arquitectura

L'aplicació implementa una clara arquitectura de capes, basada en el patró **MVC**:

```
ub.edu/
├── AppMain.java          # Punt d'entrada de l'aplicació
├── controller/           # Controlador de l'aplicació i memòria de sessió
├── model/                # Domini de negoci (Pel·lícules, Sèries, Usuaris)
├── resources/            # Capa d'accés a dades (DAO) i base de dades sqlite
└── view/                 # Vistes creades amb JavaFX i controladors d'escena
```

### Arquitectura de Classes General
![](pictures/DCDGeneralMVC.png)

### Capa del Model (Domini)
El model s'organitza al voltant del catàleg de continguts digitals i la gestió d'usuaris, utilitzant el patró **Façana** (`ModelFacade`) per unificar l'accés des del controlador.
![](pictures/Model.png)

### Capa d'Accés a Dades (Resources & DAO)
S'encarrega d'interaccionar amb la base de dades o el mock en memòria.
![](pictures/Resources.png)

### Capa de la Vista i Controladors
Cada pantalla està associada a un fitxer `.fxml` que defineix la seva interfície, controlat per la seva respectiva classe Java (`EscenaLogin`, `EscenaMain`, etc.).
![](pictures/View.png)



## ⚙️ Guia d'Instal·lació i Execució

Segueix aquests passos per fer funcionar el projecte localment:

### Pas 1: Configuració del JDK
Assegura't de tenir instal·lat el **JDK 17** (versió necessària per compilar correctament amb les dependències de JavaFX).

![](pictures/imatgeVersio.png)

### Pas 2: Carregar Dependències Maven
Obre el projecte en el teu IDE preferit (com IntelliJ IDEA). Fes clic dret sobre el fitxer `pom.xml`, navega fins al menú **Maven** i selecciona **Reload Project** per descarregar les llibreries requerides.

![](pictures/imatgeMaven.png)

### Pas 3: Assignar la carpeta font (Sources Root)
Configura la carpeta `src/main/java` com a arrel de codi font (`Sources Root`) en cas que el teu IDE no ho hagi fet automàticament:

![](pictures/marcaSrc.png)

### Pas 4: Executar l'Aplicació
Executa el mètode `main` de la classe `AppMain.java` (o mitjançant consola usant `mvn javafx:run`).

Quan s'inicia l'aplicació, es mostrarà la pantalla d'inici de sessió:

![](pictures/login.png)

Pots utilitzar qualsevol dels correus existents a la base de dades SQLite (com provar algun usuari de la taula `Persona`) i la seva contrasenya per accedir a la pantalla principal de ShowTVTime:

![](pictures/personaBD.png)

La interfície d'usuari et permetrà gestionar llistes i explorar continguts:

![](pictures/grups.png)



## 🗄️ Gestió de la Base de Dades SQLite

L'aplicació es connecta a una base de dades local SQLite de nom `showtvtime.sqlite3` emmagatzemada a la carpeta de recursos del DAO (`src/main/java/ub/edu/resources/dao/DB/data/`).

### Visualització de les Dades des del teu IDE (IntelliJ)
1. Activa la finestra de base de dades anant a **View -> Tool Windows -> Database**:
   ![](pictures/img.png)
2. Afegeix la base de dades seleccionant **Data Source -> SQLite**:
   ![](pictures/img2.png)
3. Selecciona la ruta al fitxer `showtvtime.sqlite3`:
   ![](pictures/DataDAOS.png)
4. Configura el controlador si és necessari i fes clic a **OK**:
   ![](pictures/MenuDBDATA.png)
5. Explora les taules disponibles (com `Persona`, `ContingutDigital`, etc.):
   ![](pictures/MainTables.png)

### Modificació de Dades
Per afegir nous continguts o usuaris directament:
1. Atura l'aplicació en execució.
2. Modifica la taula desitjada clicant la icona de suma `+`:
   ![](pictures/Boto+.png)
3. Omple els valors necessaris (els camps autogenerats s'emplenaran sols):
   ![](pictures/reomplir.png)
4. Fes clic a **Submit** per persistir els canvis a la base de dades SQLite:
   ![](pictures/BotóSubmit.png)



## 🛠️ Desenvolupament Visual amb Scene Builder

Els fitxers de disseny `.fxml` es troben al directori `src/main/view-resources/ub/edu/view`. Per modificar-los de manera gràfica, es recomana utilitzar **Scene Builder**:

1. Descarrega l'aplicació des de la web de [Gluon Scene Builder](https://gluonhq.com/products/scene-builder/).
2. Al teu IDE, fes clic dret sobre qualsevol fitxer `.fxml` i selecciona **Open in Scene Builder**:
   ![](pictures/OpenSceneBuilder.png)
   ![](pictures/OpenSceneBuilder2.png)



## ❓ Resolució de Problemes Comuns

* **Errors de compilació amb JavaFX (Classes no trobades)**:
  1. Assegura't que el projecte estigui configurat exactament amb el JDK 17.
  2. Fes un **Clean** i torna a carregar el projecte de Maven.
  3. Comprova que el teu fitxer `module-info.java` inclou les clàusules `requires` necessàries.
* **La Base de dades està bloquejada ("database is locked")**:
  Això passa si intentes fer canvis a les taules directament des del gestor de base de dades de l'IDE mentre l'aplicació està executant-se en segon pla. Atura l'aplicació i torna a realitzar el submit de dades.
