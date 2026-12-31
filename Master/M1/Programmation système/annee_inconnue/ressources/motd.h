#define MAXDATA 1000

struct motd {
    sem_t mutex;
    sem_t condvar;
    int num_waiters;
    int len;
    char data[MAXDATA];
};

struct motd *motd_open();
int lock(struct motd *p);
int unlock(struct motd *p);
int await(struct motd *p);
int broadcast_and_unlock(struct motd *p);
int get_data(struct motd *p, char *data_return);
int put_data(struct motd *p, char *data, int len);



