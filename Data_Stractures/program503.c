// Doubly Liner Linked List 

#include <stdio.h>
#include <stdlib.h>

#pragma pack(1)
typedef struct node
{
    int data;
    struct  node *next;
    struct node *prev;  //$
    
}NODE, *PNODE, **PPNODE;

typedef struct node NODE;
typedef struct node *PNODE;
typedef struct node **PPNODE;

int main()
{


    return EXIT_SUCCESS;
}