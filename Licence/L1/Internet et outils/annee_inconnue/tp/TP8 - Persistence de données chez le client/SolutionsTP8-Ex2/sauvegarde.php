<?php
session_start();

$loggedin = isset($_SESSION['loggedin']);
$post = isset($_POST['nom'], $_POST['prenom'], $_POST['date'],
	      $_POST['mail']);

if ($post) {
  $_SESSION['nom'] = $_POST['nom']; 
  //$_SESSION: This is a variable used to store session data across multiple pages.
  //$_POST: Another variable that collects form data sent with the HTTP POST method.
  $_SESSION['prenom'] = $_POST['prenom'];
  $_SESSION['date'] = $_POST['date'];
  $_SESSION['mail'] = $_POST['mail'];
  $_SESSION['loggedin'] = true;
  
  header('Location: index.php'); //A function used to send a raw HTTP header, in this case, to redirect the user to another page.
  die;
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
