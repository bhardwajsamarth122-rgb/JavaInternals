package CollectionFrameWork.iterator;

import java.util.Iterator;

public class IteratorDemo {
    public static void main(String[] args) {
        String[] names = {"Acharya Prashant", "Samarth", "Krishna", "Sarthak"};
        NameContainer container = new NameContainer(names);

        Iterator<String> it = container.iterator();


        // this could be replaced by Enhanced For Each Loop
//        while( it.hasNext() ) {
//            System.out.println(it.next());
//        }

        for(String name : container) {
            System.out.println(name);
        }




    }
}

class NameContainer implements Iterable<String> {
    private final String[] names;
    private final int size;

    NameContainer(String[] names) {
        this.names = names;
        this.size = names.length;
    }

    @Override
    public Iterator<String> iterator() {
        return new Iterator<String>(){
            int pos = 0;
            @Override
            public boolean hasNext() {
                return pos < size;
            }

            @Override
            public String next() {
                return names[pos++];
            }
        };
    }
}
