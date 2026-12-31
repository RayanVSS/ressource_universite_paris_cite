<?php

$cookie = isset($_COOKIE['loggedin']);
$post = isset($_POST['loggedin']);

if ($post) {
  $nom = isset($_POST['nom']) ? $_POST['nom'] : '';
  $prenom = isset($_POST['prenom']) ? $_POST['prenom'] : '';
  $date = isset($_POST['date']) ? $_POST['date'] : '';
  $mail = isset($_POST['mail']) ? $_POST['mail'] : '';
  
  if ($nom and $prenom and $date and $mail) {
  	$exp =  time()+60*60*24*7;
    if (setcookie('nom', $nom,$exp) and
	setcookie('prenom', $prenom,$exp) and
	setcookie('date', $date,$exp) and
	setcookie('mail', $mail,$exp) and
	setcookie('loggedin','loggedin',$exp)) {

      if ($cookie) $mot = 'Modification';
      else $mot = 'Inscription';
      echo "<html>
<head>
<meta http-equiv='Content-Type' content='text/html; charset=utf-8' />
<title>Inscription</title>
</head>
<body>
<h1>$mot réussie.</h1>
<h3><a href='index.php'>Revenez à l'accueil</a></h3>
</body>
</html>";
      die;
    }
  }
 }

?>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<title>Inscription</title>
</head>
<body>
<h1>Erreur : vérifiez vos données</h1>
</body>
</html>
