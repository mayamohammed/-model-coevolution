# Guide d’installation et de test (étape par étape)



---

## 0) Prérequis

Merci d’installer les outils suivants :

- **Git**
- **Java JDK 11** (ou **17**)
- **Maven 3.8+**
- (Optionnel) **Eclipse** / **IntelliJ** si vous souhaitez ouvrir le projet dans un IDE

Vérification (PowerShell) :

```powershell
git --version
java -version
mvn -version
```

---

## 1) Récupération du projet

Ouvrir PowerShell, puis exécuter :

```powershell
git clone https://github.com/mayamohammed/-model-coevolution.git
cd -model-coevolution
```

---

## 2) Vérification des fichiers d’entrée (inputs)

Avant l’exécution, vérifier la présence des ressources suivantes.

### Métamodèles
- `metamodels/demo/v1/company_v1.ecore`
- `metamodels/demo/v2/company_v2.ecore`

### Répertoires des modèles (instances)
- `models/demo/v1/` (sera rempli par `GenerateEmployees`)
- `models/demo/v2/` (sera utilisé/produit selon le scénario de `ClientDemo`)

Commandes de vérification :

```powershell
dir .\metamodels\demo\v1
dir .\metamodels\demo\v2
dir .\models\demo
```

---

## 3) Compilation du projet (Maven)

Cette étape télécharge les dépendances et compile le code Java :

```powershell
mvn -U clean compile
```

> Remarque : l’exécution des classes `main` utilise Maven via `exec:java`.  
> Le fichier `pom.xml` doit donc inclure le plugin `exec-maven-plugin`.

---

## 4) Exécution — Étape 1 : génération des modèles (GenerateEmployees)

Cette étape génère les modèles au format **.xmi** dans `models/demo/v1`.

Commande :

```powershell
mvn exec:java -Dexec.mainClass="scripts.GenerateEmployees"
```

Résultat attendu :
- création des fichiers :
  - `models/demo/v1/employee_001.xmi`
  - …
  - `models/demo/v1/employee_050.xmi`

Vérification :

```powershell
dir .\models\demo\v1
```

---

## 5) Exécution — Étape 2 : lancement de la démonstration (ClientDemo)

Cette étape exécute le scénario de démonstration (détection de changements V1 → V2 et traitement associé).

Commande :

```powershell
mvn exec:java -Dexec.mainClass="demo.ClientDemo"
```

Résultat attendu (selon l’implémentation) :
- affichage en console des étapes principales (chargement des métamodèles, différences détectées, etc.)
- selon le scénario : génération d’un rapport et/ou production de modèles migrés dans `models/demo/v2`.

---

## 6) Dépannage (en cas d’erreur)

Si une commande échoue, relancer avec les détails Maven :

### Pour `GenerateEmployees`
```powershell
mvn exec:java -Dexec.mainClass="scripts.GenerateEmployees" -e
```

### Pour `ClientDemo`
```powershell
mvn exec:java -Dexec.mainClass="demo.ClientDemo" -e
```

Merci de transmettre :
- la commande exécutée,
- le message d’erreur complet,
- la sortie de `java -version` et `mvn -version`.

---
