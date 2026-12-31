#include <stdio.h>
#include <stdlib.h>
#include <pthread.h>
#include <semaphore.h>
#include <unistd.h>

int a;

void *func1(void *arg){
  
  pthread_t id=pthread_self();
  printf("Je suis le thread %s et mon id est %lu\n",(char *)arg,(unsigned long)id);
  /*sleep(2);*/
  a++;
  printf("1) La valeur de a vaut:%d\n",a);
  int *b=(int *)malloc(sizeof(int));
  *b=45;
  pthread_exit((void *)b);
}

void *func2(void *arg){
  pthread_t id=pthread_self();
  printf("Je suis le thread %s et mon id est %lu\n",(char *)arg,(unsigned long)id); 
  a++;
  printf("2) La valeur de a vaut:%d\n",a);
  int *b=(int *)malloc(sizeof(int));
  *b=33;
  pthread_exit((void *)b);
}

int main(int argc, char**gg){
  pthread_t pid1,pid2;
  int *status1;
  int *status2;
  char *th1="Thread 1";
  char *th2="Thread 2";
  a=0;
  pthread_create(&pid1,NULL,func1,(void *)th1);
  pthread_create(&pid2,NULL,func2,(void *)th2);
  int a1=pthread_join(pid1,(void **)&status1);
  int a2=pthread_join(pid2,(void **)&status2);
  printf("Tout le monde a fini\n");
  printf("a1 vaut: %d\n",*status1);
  printf("a2 vaut: %d\n",*status2);
  free(status1);
  free(status2);  
}

