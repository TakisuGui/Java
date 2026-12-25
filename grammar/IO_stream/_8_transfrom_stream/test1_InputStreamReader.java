package IO_stream._8_transfrom_stream;

import java.io.*;

public class test1_InputStreamReader {
    static void main() {

        try (
                InputStream is = new FileInputStream("grammar\\IO_stream\\_8_transfrom_stream\\aaa.txt");
                Reader isr=new InputStreamReader(is,"GBK");
                BufferedReader bf=new BufferedReader(isr);
                )
        {
            String line;
            while ((line=(bf.readLine()))!=null)
            {
                System.out.println(line);
            }

        }
        catch (IOException e)
        {
            throw new RuntimeException(e);
        }
    }


}
