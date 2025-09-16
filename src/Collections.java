import java.util.*;

public class Collections {
    public static void main(String[] args) {

        // ArrayList

        ArrayList<String> strings = new ArrayList<>();
        strings.add("1"); //0
        strings.add("2"); //1
        strings.add("3"); //2
        strings.add("4"); //3
        strings.add("5"); //4
        strings.add("6"); //5
        strings.add("7"); //6
        strings.add("8"); //7
        strings.add("9"); //8
        strings.add("10");//9
        strings.add("11");//10
        System.out.println("ArrayList =" + strings);
        strings.remove(0);

        strings.add(4,"Hay");
//        strings.forEach(System.out::println);

        for (String s : strings){
            System.out.println("Arraylist2 = "+ s);     }

        //linkedList

        LinkedList<String> set = new LinkedList<>();
        set.add("1");
        set.add("2");
        set.add("3");
        set.add("4");
        set.add("5");
        set.add("6");
        set.add("7");
        set.add("8");
        set.add("9");
        set.add("10");
        set.add("11");
        set.add("12");
        System.out.println("LinkedList =" + set);

        //HashSet

        HashSet<String> set1 = new HashSet<>();
        set1.add("1");
        set1.add("2");
        set1.add("3");
        set1.add("4");
        set1.add("5");
        set1.add("6");
        set1.add("7");
        set1.add("8");
        set1.add("9");
        set1.add("10");
        set1.add("11");
        set1.add("1");
        set1.add("2");
        System.out.println("HashSet =" + set1);

        //LinkedHashSet

        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add("1");
        linkedHashSet.add("2");
        linkedHashSet.add("3");
        linkedHashSet.add("4");
        linkedHashSet.add("5");
        linkedHashSet.add("6");
        linkedHashSet.add("7");
        linkedHashSet.add("8");
        linkedHashSet.add("11");
        linkedHashSet.add("10");
        linkedHashSet.add("9");
        linkedHashSet.add("1");
        linkedHashSet.add("2");
        System.out.println("LinkedHashSet =" + linkedHashSet);

        //TreeSet

        TreeSet<String> treeSet = new TreeSet<>();
        treeSet.add("g");
        treeSet.add("f");
        treeSet.add("i");
        treeSet.add("d");
        treeSet.add("c");
        treeSet.add("b");
        treeSet.add("a");
        System.out.println("TreeSet = " + treeSet);

        //HashMap

        HashMap<Integer, String> hashMap = new HashMap<>();
        hashMap.put(3, "22222");
        hashMap.put(1, "22333");
        hashMap.put(2, "23444");
        System.out.println(hashMap);
        System.out.println(hashMap.containsKey("Червоні Очі"));
        hashMap.clear();
        for(Map.Entry<Integer, String> entry : hashMap.entrySet())
            System.out.println(entry.getKey());

        //LinkedHashMap

        LinkedHashMap<String, Integer> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("g",1);
        linkedHashMap.put("f",2);
        linkedHashMap.put("i",3);
        linkedHashMap.put("d",4);
        linkedHashMap.put("c",5);
        linkedHashMap.put("b",6);
        linkedHashMap.put("a",7);
        System.out.println("LinkedHashMap =" + linkedHashMap);

        //TreeMap

        TreeMap<String, Integer> treeMap = new TreeMap<>();
        treeMap.put("g",1);
        treeMap.put("f",2);
        treeMap.put("i",3);
        treeMap.put("d",4);
        treeMap.put("c",5);
        treeMap.put("b",6);
        treeMap.put("a",7);
        System.out.println("TreeMap =" + treeMap);
    }
}
