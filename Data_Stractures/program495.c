#include<stdio.h>
#include<stdlib.h>

typedef struct node
{
    int data;
    struct node *next;
}Node , *PNODE, **PPNODE;

void InsertFirst(PPNODE first, int iNo)
{}

void InsertLast(PPNODE first, int iNo)
{}

void DeleteFirst(PPNODE first)
{}

void DeleteLast(PPNODE first)
{}

void Display(PNODE first)
{}

int Count(PNODE first)
{
    return 0;
}

void InsertAtPos(PPNODE first, int iNo, int Pos)
{}

void DeleteAtPos(PPNODE first, int Pos)
{}

int main()
{
    PNODE head = NULL;
    return EXIT_SUCCESS;
}