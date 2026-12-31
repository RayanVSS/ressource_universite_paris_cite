<?php
$cookie = isset($_COOKIE['loggedin']);
if ($cookie) {
  $nom = isset($_COOKIE['nom']) ? $_COOKIE['nom'] : '';
  $prenom = isset($_COOKIE['prenom']) ? $_COOKIE['prenom'] : '';
  $date = isset($_COOKIE['date']) ? $_COOKIE['date'] : '';
  $mail = isset($_COOKIE['mail']) ? $_COOKIE['mail'] : '';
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
<input type='hidden' name='loggedin' />
<input type='submit' value='$mot' />
</form>
</body>
</html>
";