#include <stdio.h>

float aver; 
void array_input(int array[], int n);
double calculate(int array[], int n);

int main()
{
    int a[10];
    
    printf("请输入数组元素的值：\n");
    array_input(a,10);
    printf("数组元素的总和：%f\n",calculate(a,10));
    printf("数组元素的平均值：%f\n",aver);

    return 0;
}

void array_input(int array[], int n)
{
    int i;
    for(i=0;i<n;i++)
    {   
        scanf("%d",&(array[i]));
    }
}

double calculate(int array[], int n)
{
    int i=0;
    double sum=0;
    for(i=0;i<n;i++)
    {
        sum+=array[i];
    }
    aver=sum/(double)n;
    
    return sum; 
}