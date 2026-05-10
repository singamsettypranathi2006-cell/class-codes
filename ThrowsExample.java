import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
public class ThrowsExample{
    public static void readFiles(String[] args) throws IOException{
       FileReader fileReader=new FileReader("test.txt");
       BufferedReader reader=new BufferedReader(fileReader);
       String  line=reader.readLine();
       System.out.println(line);
       reader.close();
    }
    public static void main(String[] args){
        try{
            readFiles(args);
        }catch(IOException e){
            System.out.println("An error occurred while reading the file: "+e.getMessage());
        }
    }
}