#include <stdio.h>

int main()
{

    int sub1, sub2, sub3, sub4, sub5, total, avg;

    printf("Enter 5 subject Marks : ");
    scanf("%d%d%d%d%d", &sub1, &sub2, &sub3, &sub4, &sub5);

    total = sub1 + sub2 + sub3 + sub4 + sub5;

    avg = total / 5;
    printf("Total Marks : %d\n", total);
    if (sub1 >= 35 && sub2 >= 35 && sub3 >= 35 && sub4 >= 35 && sub5 >= 35)
    {
        if (avg >= 90)
        {
            printf("Average is : %d\n", avg);
            printf("O Grade");
        }
        else if (avg >= 80)
        {
            printf("Average is : %d\n", avg);
            printf("A Grade");
        }
        else if (avg >= 70)
        {
            printf("Average is : %d\n", avg);
            printf("B Grade");
        }
        else if (avg >= 60)
        {
            printf("Average is : %d\n", avg);
            printf("C Grade");
        }
        else if (avg >= 50)
        {
            printf("Average is : %d\n", avg);
            printf("D Grade");
        }
        else if (avg >= 40)
        {
            printf("Average is : %d\n", avg);
            printf("E Grade");
        }
        else
        {
            printf("Average is : %d\n", avg);
            printf("Fail");
        }
    }
    else
    {
        printf("Fail");
    }

    return 0;
}