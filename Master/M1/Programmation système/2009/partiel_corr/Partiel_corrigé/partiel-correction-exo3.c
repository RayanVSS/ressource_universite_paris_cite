
#include <stdio.h>
#include <string.h>
#include <stdlib.h>
#include <assert.h>
#include <sys/types.h>
#include <sys/stat.h>
#include <sys/wait.h>
#include <unistd.h>
#include <fcntl.h>
#include <pwd.h>


/************* Exercice 3.1 *************/
/* D'abord le fils est bloque sur la lecture de tube, qui est faite par le pere
 * apres son premier affichage. Ensuite le pere est bloque sur la lecture de
 * tube2 qui est faite par le fils apres son premier affichage.  Ici on a bien
 * besoin d'un tube par paire de processus a synchroniser.
 */

int sync_tubes()
{
  char buf[1];
  int tube[2], tube2[2]; 
  pipe(tube2);	
  pipe(tube);
  switch (fork ()){
  case -1: perror("fork"); exit(-1);
  case 0: { 
    read(tube[0],buf,1);
    printf("ca\n");
    write(tube2[1],"1",1);
    exit(0);
  }
  default: 
    {
      printf("wow\n");
      write(tube[1],"1",1);
      read(tube2[0],buf,1);
      printf("compile\n");
      wait(NULL);
      return 0;
    }}
}

/************* Exercice 3.2 *************/

/* Il suffit d'endormir le fils pour un delai x avant son premier affichage, et
 * le pere pour un delai strictement superieur a x avant son deuxieme
 * affichage.
 */

int sync_sleep()
{
  switch (fork ()){
  case -1: perror("fork"); exit(-1);
  case 0: { 
    sleep(1);
    printf("ca\n");
    exit(0);
  }
  default: 
    {
      printf("wow\n");
      sleep(2);
      printf("compile\n");
      wait(NULL);
      return 0;
    }
  }
}

/************* Exercice 3.3 *************/

/* Handler "qui ne fait rien" */
void vide(int s) {}

/* Premiere version avec les bonnes idees: le fils attend le signal, s'execute
 * et envoie le signal au pere; le pere s'execute, envoie le signal, attend le
 * signal puis s'execute de nouveau.  En pratique la synchronisation n'est pas
 * garantie parce que le pere et le fils peuvent recevoir le signal avant
 * l'appel a pause(), et alors rester bloques.
 *
 * Si il y avait des delais avant l'envoi des signaux, cela resoudrait le
 * probleme.
 */
int sync_naive_signaux()
{ 
  int f1;
  /* associer un traitement vide au signal SIGUSR1, le traitement par défaut
   etant de terminer le processus */
  struct sigaction a;
  a.sa_handler=vide;
  a.sa_flags=0;
  sigemptyset(&a.sa_mask);
  sigaction(SIGUSR1,&a,NULL);
  
  switch (f1=fork ()){
  case -1: perror("fork"); exit(-1);
  case 0: { 
     pause();
     printf("ca\n");
     kill(getppid(),SIGUSR1);
    exit(0);
  }
  default: 
    {
      printf("wow\n");
      kill(f1,SIGUSR1);
      pause();
      printf("compile\n");
      wait(NULL);
      exit( 0);
    }
  }
}

/* Une autre solution: pour eviter de "perdre" le signal, on le bloque d'abord,
 * pour pouvoir verifier si le signal est pending. Si oui continuer, sinon se
 * mettre en attente.
 */
int sync_signaux()
{ 
  sigset_t set_block,set_suspend,set_pending;
  /* associer un traitement vide au signal SIGUSR1, le traitement par défaut
   etant de terminer le processus */
  int f1;
  struct sigaction a;
  a.sa_handler=vide;
  a.sa_flags=0;
  sigemptyset(&a.sa_mask);
  sigaction(SIGUSR1,&a,NULL);
  /* bloquer le signal SIGUSR1, pour pouvoir verifier si on l'avait recu pendant le
    blocage */
  sigemptyset(&set_block);
  sigaddset(&set_block,SIGUSR1);
  sigprocmask(SIG_BLOCK,&set_block,NULL);
 /* creer un masque pour attendre le signal SIGUSR1 */
  sigfillset(&set_suspend);
  sigdelset(&set_suspend,SIGUSR1);
  
  switch (f1=fork ()){
  case -1: perror("fork"); exit(-1);
  case 0: { 
    /* consulter la liste des signaux pendants */
    sigpending(&set_pending);
    /* si SIGUSR1 n'a pas ete envoye, se mettre en attente */
    if (!sigismember(&set_pending,SIGUSR1)) sigsuspend(&set_suspend);
    printf("ca\n");
    kill(getppid(),SIGUSR1);
    exit(0);
  }
  default: 
    {
      sigset_t s;
      printf("wow\n");
      kill(f1,SIGUSR1);
      sigpending(&set_pending);
      if (!sigismember(&set_pending,SIGUSR1)) sigsuspend(&set_suspend);
      printf("compile\n");
      wait(NULL);
      exit( 0);
    }
  }
}

main(){
  sync_tubes();
  sync_sleep();
  sync_signaux();
}
