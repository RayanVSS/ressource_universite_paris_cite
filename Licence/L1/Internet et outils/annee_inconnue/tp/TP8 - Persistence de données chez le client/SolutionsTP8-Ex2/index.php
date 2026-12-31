<?php
session_start();
?>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<title>Inscription</title>
</head>
<body>

<?php
    
if (isset($_SESSION['loggedin'])) {
  $nom = isset($_SESSION['nom']) ? $_SESSION['nom'] : ''; //if then else
  $prenom = isset($_SESSION['prenom']) ? $_SESSION['prenom'] : '';
  $date = isset($_SESSION['date']) ? $_SESSION['date'] : '';
  $mail = isset($_SESSION['mail']) ? $_SESSION['mail'] : '';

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
