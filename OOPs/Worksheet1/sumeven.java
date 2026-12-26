class sumeven{
public static void main(String[] args)
{
int a=134;
int n=a;
int c=0;
while (a>0){
c=c+(a%10);
a=a/10;}
if(c%2==0)
System.out.print(n+" is a Special num. ");
else
System.out.print(n+" is NOT a Special num. ");
}}
