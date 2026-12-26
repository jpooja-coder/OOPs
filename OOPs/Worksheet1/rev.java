class rev{
public static void main(String[] args)
{
int a=789;
int n=a;
int c=0; 
while(a>0){
int b=a%10;
c=(c*10) + b;
a=a/10;}
System.out.print("Reverse of "+ n+" is "+c);
}}
