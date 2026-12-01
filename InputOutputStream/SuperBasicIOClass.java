package InputOutputStream;

import java.io.IOException;

public class SuperBasicIOClass {

    public static void main(String[] args) throws IOException{
        // For single line String Only !
        int x;
        String s = "";
        while((x = System.in.read()) != '\n') {
            s += (char) x;
        }
        System.out.println(s);
    }
}
