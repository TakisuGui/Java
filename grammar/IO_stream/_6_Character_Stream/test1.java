package IO_stream._6_Character_Stream;

import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;

public class test1 {
    public static void main() {

        try
            (Reader fr=new FileReader("grammar\\IO_stream\\Character_Stream\\p.txt");
            )
        {

//            int c;
//            while((c=fr.read())!=-1) System.out.print((char) c);

            char[] buffer = new char[3];
            int len;
            while ((len=fr.read(buffer))!=-1)
            {
                System.out.print(new String(buffer,0,len));
            }

        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
