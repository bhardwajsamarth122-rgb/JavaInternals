package InputOutputStream;

import java.io.*;

public class ReaderClassIO {
    public static void main(String[] args) throws IOException {
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);

        String name = br.readLine();
        System.out.println(name);

    }
}
