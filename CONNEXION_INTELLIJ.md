# Guide de Connexion à la Base de Données depuis IntelliJ IDEA

## Étape 1 : Démarrer la Base de Données

Démarrez le conteneur Docker avec la base de données :

```bash
docker-compose up -d patient-service-db
```

Vérifiez que le conteneur est en cours d'exécution :

```bash
docker ps | grep patient-service-db
```

## Étape 2 : Configurer la Connexion dans IntelliJ IDEA

### 2.1 Ouvrir la Fenêtre de Base de Données

1. Dans IntelliJ IDEA, allez dans **View** → **Tool Windows** → **Database** (ou appuyez sur `Alt + 1` puis sélectionnez Database)
2. Cliquez sur le bouton **+** (Add) → **Data Source** → **PostgreSQL**

### 2.2 Paramètres de Connexion

Remplissez les champs suivants :

- **Host:** `localhost`
- **Port:** `5432`
- **Database:** `patientdb`
- **User:** `admin_viewer`
- **Password:** `password`
- **URL:** `jdbc:postgresql://localhost:5432/patientdb`

### 2.3 Tester la Connexion

1. Cliquez sur le bouton **Test Connection**
2. Si le pilote PostgreSQL n'est pas installé, IntelliJ vous proposera de le télécharger automatiquement
3. Une fois la connexion réussie, cliquez sur **OK**

## Étape 3 : Vérifier la Connexion

Après la configuration, vous devriez voir la base de données `patientdb` dans la fenêtre Database de IntelliJ. Vous pouvez :
- Explorer les tables
- Exécuter des requêtes SQL
- Visualiser les données

## Dépannage

### Problème : "Connection refused" ou "Connection timeout"

**Solution :** Vérifiez que le conteneur Docker est bien démarré :
```bash
docker ps -a | grep patient-service-db
```

Si le conteneur n'est pas en cours d'exécution :
```bash
docker-compose up -d patient-service-db
```

### Problème : "Authentication failed"

**Solution :** Vérifiez que les identifiants dans IntelliJ correspondent à ceux du fichier `docker-compose.yml` :
- User: `admin_viewer`
- Password: `password`

### Problème : "Database does not exist"

**Solution :** La base de données `patientdb` devrait être créée automatiquement au démarrage du conteneur. Si ce n'est pas le cas, recréez le conteneur :
```bash
docker-compose down -v
docker-compose up -d patient-service-db
```

## Arrêter la Base de Données

Pour arrêter le conteneur :
```bash
docker-compose down
```

Pour arrêter et supprimer les volumes (⚠️ supprime toutes les données) :
```bash
docker-compose down -v
```

