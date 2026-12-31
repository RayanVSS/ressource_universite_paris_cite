<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<title>Inscription</title>
</head>
<body>

<?php
$cookie = isset($_COOKIE['loggedin']);
if ($cookie) {
  $nom = isset($_COOKIE['nom']) ? $_COOKIE['nom'] : '';
  $prenom = isset($_COOKIE['prenom']) ? $_COOKIE['prenom'] : '';
  $date = isset($_COOKIE['date']) ? $_COOKIE['date'] : '';
  $mail = isset($_COOKIE['mail']) ? $_COOKIE['mail'] : '';

  echo "<h1>Bonjour $prenom $nom,</h1>";
  echo "<h2>Vous êtes né le $date</h2>";
  echo "<h2>Votre e-mail est $mail</h2>";
  echo '<p><a href="inscription.php">Modifier mes données</a></p>';
 } else {
  echo "<h1>Bonjour,</h1>";
  echo "<h2>Vous n'êtes pas inscrit.</h2>";
  echo '<p><a href="inscription.php">Créez-votre compte</a></p>';
 }
?>

</body>
</html>