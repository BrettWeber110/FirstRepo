import java.io.*;

public class Main
{
    public static void main(String[] args)
    {
        /**
         * CREATE A FILE
         */
        String filename = "movies.txt";
        //Try with resources closes automatically
        Try()
        {
            out.write("Real Steel, sports, Hugh Jackmen");
            out.write("Cars, racing, mike");
        }
        catch (IOException e)
        {
            throw new RuntimeException(e);
        }
        /**
         * READ FROM FILE
         */
        Try(BufferedReader in = new BufferedReader(new fileReader(filename)))
        {

        }

    }
}
