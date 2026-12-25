class leap{
public static void main(String[] args)
{
int yr=2026;
if ((yr%4==0 && yr%100==0) || (yr%400==0))
System.out.print(yr+" is a leap year.");
else
System.out.print(yr+" is not a leap year.");
}}


