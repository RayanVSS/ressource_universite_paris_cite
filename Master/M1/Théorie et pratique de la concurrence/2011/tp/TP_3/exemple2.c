#include <stdio.h>
#include <stdlib.h>
#include <pthread.h>
#include <semaphore.h>
#include <unistd.h>

int a;
sem_t sema;


void *func1(void *arg){
  pthread_t id=pthread_self();
  printf("1) Je suis le thread %s et mon id est %lu\n",(char *)arg,(unsigned long)id); 
  sem_wait(&sema);
  printf("1) Le thread 2 a fini\n");
  a++;
  printf("1) La valeur de a vaut:%d\n",a);
  
  pthread_exit(NULL);
}

void *func2(void *arg){
  
  pthread_t id=pthread_self();
  printf("2) Je suis le thread %s et mon id est %lu\n",(char *)arg,(unsigned long)id);
  a++;
  printf("2) La valeur de a vaut:%d\n",a);
  sem_post(&sema);
  a++;
  printf("2) La valeur de a vaut:%d\n",a);
  printf("2) Je suis le thread %s et j'ai fini\n",(char *) arg);
  sem_post(&sema);
  pthread_exit(NULL);
}

int main(int argc, char**gg){
  pthread_t pid1,pid2;
  void *status1;
  void *status2;
  char *th1="Thread 1";
  char *th2="Thread 2";
  int c=sem_init(&sema,0,-1);
  if(c!=0){
    printf("Probleme a la creation du semaphore %d\n",c);
  }
  a=0;
  pthread_create(&pid1,NULL,func1,(void *)th1);
  pthread_create(&pid2,NULL,func2,(void *)th2);
  int a1=pthread_join(pid1,&status1);
  int a2=pthread_join(pid2,&status2);
  printf("Tout le monde a fini\n");

}

