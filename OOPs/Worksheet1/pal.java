class pal{
public static void main(String[] args)
{
int a=404;
int n=a;
int c=0; 
while(a>0){
int b=a%10;
c=(c*10) + b;
a=a/10;}
if(c==n)
System.out.print(n+"is a palindrome.");
else
System.out.print(n+"is NOT a palindrome.");
}}
