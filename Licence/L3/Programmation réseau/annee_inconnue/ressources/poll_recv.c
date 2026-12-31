#include <sys/types.h>
#include <sys/socket.h>
#include <arpa/inet.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>
#include <fcntl.h>
#include <errno.h>
#include <poll.h>

#define SIZE_MESS 100
#define NB_CLIENTS 5

int non_bloquant(int sock) {
    int flags = fcntl (sock, F_GETFL, 0);
    
    if(flags == -1){
        perror("échec fcntl");
	return flags;
    }
    if(fcntl(sock, F_SETFL, flags | O_NONBLOCK) == -1){
        perror("échec fcntl");
        return -1;
    }

    return flags;
}

int main(int argc, char *args[]){

    if (argc < 2) {
        fprintf(stderr, "Usage: %s <port>\n", args[0]);
        exit(1);
    }

    int sockserver = socket(PF_INET6, SOCK_STREAM, 0);
    if(sockserver < 0){
        perror("creation socket");
        exit(1);
    }

    struct sockaddr_in6 address_sock; 
    memset(&address_sock, 0, sizeof(address_sock));
    address_sock.sin6_family = AF_INET6;
    address_sock.sin6_port = htons(atoi(args[1]));
    address_sock.sin6_addr=in6addr_any;
  
    int r = bind(sockserver, (struct sockaddr *) &address_sock, sizeof(address_sock));
    if (r < 0) {
        perror("erreur bind");
        exit(2);
    }

    r = listen(sockserver, 0);
    if (r < 0) {
        perror("erreur listen");
        exit(2);
    }
    
    /*** Passe la socket serveur en non bloquant ***/
    if(non_bloquant(sockserver) < 0)
        fprintf(stderr, "pb non bloquant pour socket du serveur\n");

    /*** Initialise la surveillance en lecture de la socket serveur ***/
    struct pollfd *pfds = malloc(sizeof(*pfds) * NB_CLIENTS);
    memset(pfds, 0, sizeof(*pfds) * NB_CLIENTS);
    pfds[0].fd = sockserver;
    pfds[0].events = POLLIN; 

    int sockclient, fd_count = 1;
    char buf[SIZE_MESS];

    while(1){
        /*** Attend 10s que des événements surviennent ***/
        int poll_cpt = poll(pfds, fd_count, 10000);

        if (poll_cpt == -1) {
            perror("poll");
            exit(1);
        }
    
        /*** si aucun événement n'est survenu pendant les 10 s qui viennent de s'écouler ***/
        if(poll_cpt == 0) {
            printf("je m'ennuie...\n");
            continue;
        }

        for(int i = 0; i < fd_count; i++) {
		
            if(pfds[i].fd != sockserver && pfds[i].revents & POLLHUP) {  // le client a fermé la connexion
                printf("reçu POLLHUP, pollserver: socket %d fermée\n", pfds[i].fd);
                close(pfds[i].fd); 
                pfds[i] = pfds[fd_count-1];
                fd_count--;
		continue;
            }
	    
            if (pfds[i].revents & POLLIN) { // événement en lecture

                if (pfds[i].fd == sockserver) { // nouvelle connexion
                    if(fd_count >= NB_CLIENTS)
                        continue;
            
                    sockclient = accept(sockserver, NULL, NULL);

                    if (sockclient == -1) 
                        perror("accept");
                    else {
                        if(non_bloquant(sockclient) < 0) // passe la socket client en non bloquant
                            fprintf(stderr, "pb non bloquant pour socket %d\n", sockclient);

                        memset(&pfds[fd_count], 0, sizeof(pfds[fd_count])); // initialise la surveillance en lecture de la socket client
                        pfds[fd_count].fd = sockclient;
                        pfds[fd_count].events = POLLIN; 

                        fd_count++;
                        
                        printf("pollserver: nouvelle connexion sur la socket %d\n", sockclient);
                    }
                }
                else {
                    int recu = recv(pfds[i].fd, buf, sizeof(buf)-1, 0);
                    if (recu <= 0) {
                        if (recu == 0) 
                            printf("pollserver: socket %d fermée\n", pfds[i].fd);
                        else
                            perror("recv");
                        
                        close(pfds[i].fd); // Bye!
                        pfds[i] = pfds[fd_count-1];
                        fd_count--;
                    } else {
                        buf[recu] = 0;
                        printf("recu sur socket %d : %s\n", pfds[i].fd, buf);
                    }
                }
            }
        } 
    }

close(sockserver);
return 0;
}

      
    
