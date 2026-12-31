import ssl
import socket

hostname = "www.galene.org"

# Création d'un environnement adapté au lancement de TLS
context = ssl.create_default_context()

# Mise en place de la connexion TCP
with socket.create_connection((hostname, 443)) as sock:
    # On met la socket TCP dans la "boite TLS"
    with context.wrap_socket(sock, server_hostname=hostname) as sockTLS:

        print("Version TLS :", sockTLS.version())
        print("Chiffrement :", sockTLS.cipher())

        # Envoi d'une requête HTTP chiffrée
        sockTLS.send(b"GET / HTTP/1.1\r\nHost: www.galene.org\r\n\r\n")

        # Réception de la réponse du serveur
        data = sockTLS.recv(1024)
        print("Réponse du serveur :") 
        print(data.decode(errors="ignore"))