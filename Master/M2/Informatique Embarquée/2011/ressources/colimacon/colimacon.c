// Colimacon, by F. Armand
// Please fill free to comment, improve...
// Thanks.

#include <stddef.h>
#include <stdio.h>
#ifndef MIN
#define MIN(a,b) (a<b? a : b)
#endif

// One rectangle structure per level
typedef struct rectangle {
  int depth; 
  int width;
  int height;
  int start_count; // value to be inserted in top left cell
} rectangle_t;

// defualt values
int WIDTH = 10;
int HEIGHT = 10;

// get the "center" of a length (hright or width)
#define CENTER(x) ((x/2)+(x%2))
// get the depth (number of included rectangles) of arectangle
#define GET_DEPTH(x, y) (MIN(CENTER(x), CENTER(y)))

int **grid;
int max_depth;

main(int argc, char** argv)
{
  rectangle_t *rect;
  int i;
  int row, col, depth;
  int rel_row, rel_col, rel_rank;

  // Check and deal with args if any

  if (argc == 2) {
    i = strtol (argv[1]);
    if (i > 0)
      WIDTH = HEIGHT = i;
    else 
      printf("Invalid size, default to 10\n");
  } else if (argc == 3) {
    i = strtol (argv[1]);
    if (i > 0)
      WIDTH  = i;
    else 
      printf("Invalid width size, default to 10\n");
    i = strtol (argv[2]);
    if (i > 0)
      HEIGHT  = i;
    else 
      printf("Invalid height size, default to 10\n");
  }

  // Allocate array

  grid = (int **) malloc (sizeof(int*)  * HEIGHT);
  if (grid == NULL) {
    printf("Cannot malloc grid\n");
    exit(1);
  }

  for (i = 0; i < HEIGHT; i++) {
    grid[i] = (int *) malloc(sizeof(int) * WIDTH);
    if (grid[i] == NULL) {
      printf("Cannot malloc Grid lines\n");
      exit(1);
    }
  }



  // Deal with meta data

  max_depth = GET_DEPTH(WIDTH, HEIGHT);

  rect = (rectangle_t *) malloc (max_depth*sizeof(rectangle_t));
  if (rect == NULL) {
    printf("Cannot malloc rectangles meta-data\n");
    exit(1);
  }

  for (i=0; i <max_depth; i++) {
    rect[i].depth = i;
    rect[i].width = WIDTH - (2*i);
    rect[i].height = HEIGHT - (2*i);
    // start_count is previous start_count + perimeter of including rectangle
    // could be computed as "surface of including rectangle minus our own surface.
    if (i > 0) {
      rect[i].start_count = rect[i-1].start_count + (2*rect[i-1].width) + (2*rect[i-1].height) -4;
    } else {
      rect[i].start_count = 0;
    }
#ifdef DBG
    printf("rect[%d].depth = %d rect[%d].width= %d rect[%d].height = %d rect[%d].start_count = %d\n", 
	   i, rect[i].depth, i, rect[i].width, i, rect[i].height, i, rect[i].start_count);
#endif
  }

  // We are all set! We have all what's needed to fill the array

  // Fill the array line by line to effectively use the cache

  for (row = 0; row < HEIGHT; row++) {
    for (col = 0; col < WIDTH; col++) {
      int x, y;

      // find the rectangle this cell resides in.
      y = (row < CENTER(HEIGHT) ?  row  : HEIGHT - row -1);
      x = (col < CENTER(WIDTH) ? col  : WIDTH - col -1);
      depth = MIN(x,y);

      // find relative x, y for this cell in the rectangle it belongs to
      rel_row = row - depth;
      rel_col = col - depth;


      if ((rel_row == 0) || (rel_col == rect[depth].width-1)) {
	rel_rank = rel_row+ rel_col;
      } else {
	rel_rank = (2 * (rect[depth].width-1)) - rel_col + (2 * (rect[depth].height-1)) -rel_row;
      }

      grid[row][col] = rect[depth].start_count + rel_rank;

#ifdef DBG
      printf("row %d col %d depth %d rel_row %d rel_col %d rel_rank %d rank %d\n",
	     row, col, depth, rel_row, rel_col, rel_rank, i);
#endif
    }
  }
  for (row = 0; row < HEIGHT; row++) {
    for (col = 0; col < WIDTH; col++) {
      printf("%d\t", grid[row][col]);
    }
    printf("\n");
  }
  
}
