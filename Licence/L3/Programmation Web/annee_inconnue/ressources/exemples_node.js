// Dans le shell :

// npm install express
// npm install ejs

//---------------------------------------------------------------------
// (I) Node, usage basique.
//---------------------------------------------------------------------
// (I.1) charger l'objet utilitaire exporté par le module 'http'
const http = require('http');

// (I.2) créer un serveur (en spécifiant un gestionnaire de requêtes
const server = http.createServer(function (req, res) {
    // ajouter le message "Bonjour" a la reponse
    res.write("Bonjour");
    // envoyer la reponse
    res.end();
});

// (3) lancer le serveur.
server.listen(8080);

//---------------------------------------------------------------------
// (II) Express 
//---------------------------------------------------------------------
const express = require('express');
const server = express();

// OPTIONNEL : inutile si on ne gère pas de requêtes en POST
server.use(express.urlencoded({extended: true}));

// chaîne de middlewares
// route interceptant toute requête, pour toute URI
server.use(function (req, res, next) {
    // ...
    next();
});

// route interceptant les requêtes GET sur / (next optionnel)
server.get('/', function (req, res)  {
    // ...
});

// route interceptant les requêtes GET sur /about
server.get('/about', function (req, res)  {
    // ...
});

server.use (function (req, res) {
    // ERREUR.
}
	    
server.listen(8080);
//---------------------------------------------------------------------
