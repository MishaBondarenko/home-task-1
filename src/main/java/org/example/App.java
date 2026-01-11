package org.example;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.util.Arrays;

class MyFile{
    String name;
    long size;
    String type;

    @Override
    public String toString() {
        return "MyFile{" +
                "name='" + name + '\'' +
                ", size=" + size +
                ", type='" + type + '\'' +
                '}';
    }
}

class ListFiles{
    int count;
    MyFile[] files;

    @Override
    public String toString() {
        return "ListFiles{" +
                "count=" + count +
                ", files=" + Arrays.toString(files) +
                '}';
    }

    public boolean countIsCorrect(){
        return count == files.length;
    }
}
public class App 
{
    static final String JSON1 = """
            [ { "name": "1.txt", "size": 1234, "type": "txt" },
             { "name": "2.png", "size": 456, "type": "png" }]""";

    static final String JSON2 = """
            {"count": 2,
            "files": [ { "name": "1.txt", "size": 1234, "type": "txt" }, { "name": "2.png", "size": 456, "type": "png" } ]
            }""";

    public static void main( String[] args ) {

        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        MyFile[] arrayFiles = gson.fromJson(JSON1, MyFile[].class);
        System.out.println(Arrays.toString(arrayFiles));

        String json = gson.toJson(arrayFiles);
        System.out.println(json);

        ListFiles listFiles = gson.fromJson(JSON2, ListFiles.class);
        System.out.println(listFiles);
        System.out.println("Count is correct " + listFiles.countIsCorrect());

        String json2 = gson.toJson(listFiles);
        System.out.println(json2);

    }
}
