<!DOCTYPE html>
<html>
<head>
  <title>Villes et villages des Vosges</title>
  <meta charset ="utf-8">
</head>
<body>
  <?php
     /* connexion au serveur :
       - hostname = localhost ou pams.script.univ-paris-diderot.fr
       - username = root ou nom sur les machines du script
       - password = "" ou le mot de passe mysql
       - base = la votre */
     $connexion = mysqli_connect () ;

     if (!$connexion) {
         echo '<p class="alert">Pas de connexion au serveur.</p>'; exit;
     }
     echo '<p class="alert">Connexion réussie !</p>';

     /* pour que les caractères reçus soient codés en utf-8. */
     mysqli_set_charset($connexion, 'utf8');

     /* requête : */
     $req = 'SELECT ....' ; /* A COMPLÉTER */

     $resultat = mysqli_query ($connexion, $req );
     if (!$resultat) {
        echo "requête incorrecte";
        echo mysqli_error($connexion);
     }
     else {
        while ($ligne=mysqli_fetch_assoc($resultat))
            // écrire ligne A COMPLÉTER
     }
     mysqli_close($connexion);
    ?>
</body>
</html>
