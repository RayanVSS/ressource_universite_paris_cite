#include <stdio.h>
#include <stdlib.h>
#include <pthread.h>
#include <semaphore.h>
#include <unistd.h>

/*Ce code correspond a des producteurs consommateurs qui communiquent 
  a travers un tampon fini de taille 2*/

int tab[2];
pthread_mutex_t verrou;
pthread_cond_t attente_plein;
pthread_cond_t attente_vide;
int pos;

void *producteur(void *arg){
  
  pthread_t id=pthread_self();
  int *tmp=(int *)arg;
  printf("Je suis le producteur %d et mon id est %lu\n",*tmp,(unsigned long)id);
  sleep(1);
  pthread_mutex_lock(&verrou);
  while(pos==2){
    pthread_cond_wait(&attente_plein,&verrou);
  }
  tab[pos]=*tmp;
  printf("Prod %d) ecrit a position %d\n",*tmp,pos);
  pos++;
  pthread_cond_signal(&attente_vide);
  pthread_mutex_unlock(&verrou);
}

void *consommateur(void *arg){
  pthread_t id=pthread_self();
  int *tmp=(int *)arg;
  printf("Je suis le consommateur %d et mon id est %lu\n",*tmp,(unsigned long)id);
  sleep(1);
  pthread_mutex_lock(&verrou);
  while(pos==0){
    pthread_cond_wait(&attente_vide,&verrou);
  }
  pos--;
  printf("Cons %d) lit %d a position %d\n",*tmp,tab[pos],pos); 
  pthread_cond_signal(&attente_plein);
  pthread_mutex_unlock(&verrou);
}

int main(int argc, char**gg){
  pthread_t pid1,pid2,pid3,pid4,pid5,pid6,pid7,pid8,pid9,pid10;
  int *status1;
  int *status2;
  int *status3;
  int *status4;
  int *status5;
  int *status6;
  int *status7;
  int *status8;
  int *status9;
  int *status10;
  int th1=1;
  int th2=2;
  int th3=3;
  int th4=4;
  int th5=5;
  int th6=6;
  int th7=7;
  int th8=8;
  int th9=9;
  int th10=10;
  pos=0;
  pthread_mutex_init(&verrou,NULL);
  pthread_cond_init(&attente_plein,NULL);
  pthread_cond_init(&attente_vide,NULL);
  pthread_create(&pid1,NULL,producteur,(void *)&th1);
  pthread_create(&pid2,NULL,producteur,(void *)&th2);
  pthread_create(&pid3,NULL,producteur,(void *)&th3);
  pthread_create(&pid4,NULL,producteur,(void *)&th4);
  pthread_create(&pid5,NULL,producteur,(void *)&th5);
  pthread_create(&pid6,NULL,consommateur,(void *)&th6);
  pthread_create(&pid7,NULL,consommateur,(void *)&th7);
  pthread_create(&pid8,NULL,consommateur,(void *)&th8);
  pthread_create(&pid9,NULL,consommateur,(void *)&th9);
  pthread_create(&pid10,NULL,consommateur,(void *)&th10);

  pthread_join(pid1,(void **)&status1);
  pthread_join(pid2,(void **)&status2);
  pthread_join(pid3,(void **)&status3);
  pthread_join(pid4,(void **)&status4);
  pthread_join(pid5,(void **)&status5);
  pthread_join(pid6,(void **)&status6);
  pthread_join(pid7,(void **)&status7);
  pthread_join(pid8,(void **)&status8);
  pthread_join(pid9,(void **)&status9);
  pthread_join(pid10,(void **)&status10);
  printf("Tout le monde a fini\n");
  
}

