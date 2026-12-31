<?php
session_start();

$loggedin = isset($_SESSION['loggedin']);

if ($loggedin) {
  $nom = isset($_SESSION['nom']) ? $_SESSION['nom'] : '';
  $prenom = isset($_SESSION['prenom']) ? $_SESSION['prenom'] : '';
  $date = isset($_SESSION['date']) ? $_SESSION['date'] : '';
  $mail = isset($_SESSION['mail']) ? $_SESSION['mail'] : '';
  $mot = 'Modifier';
 } else {
  $nom = $prenom = $date = $mail = '';
  $mot = 'Inscription';
 }


echo "
<html>
<head>
<meta http-equiv='Content-Type' content='text/html; charset=utf-8' />
<title>Inscription</title>
</head>
<body>
<form action='sauvegarde.php' method='POST'>
<label>Nom : <input type='text' name='nom' value='$nom'/></label><br/>
<label>Prénom : <input type='text' name='prenom' value='$prenom'/></label><br/>
<label>Date de naissance : <input type='text' name='date' value='$date'/></label><br/>
<label>e-mail : <input type='text' name='mail' value='$mail'/></label><br />
<input type='submit' value='$mot' />
</form>
</body>
</html>
";