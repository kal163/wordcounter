import java.util.Scanner; 
 
public class WordCounterLi{ 
public static void main(String[] args){ 
 
Scanner input=new Scanner(System.in); 
 
System.out.println("Enter your text:"); 
 
String content=input.nextLine(); 
 
int wordCount=countWord(content); 
 
System.out.println("Total words :" + wordCount); 
 
} 
public static int countWord (String text){ 
if(text == null || text.isEmpty()) 
{ 
    return 0; 
 
} 
text=text.replaceAll("[^a-zA-Z0-9\\s]","").trim(); 
 
 
return text.split("\\s+").length; 
} 
 
 
 
 
}