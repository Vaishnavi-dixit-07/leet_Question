import java.util.*;
public class ArrayListExample {

    public static void main(String[] args) {
        List<String> cities= new ArrayList<>();
        cities.add("New York");
        cities.add("London");
        cities.add("Paris");


        cities.add(2, "Sydney");
        System.out.println(cities);
        System.out.println("Cities list: "+cities);
        System.out.println("Size:" +cities.size());
        System.out.println("First City: " +cities.get(0));
        System.out.println("Contains London? :" +cities.contains("London"));
        System.out.println("Index Of Paris:" +cities.indexOf("Paris"));
        cities.remove("London");
        cities.remove(1);
        System.out.println("After Removal: "+cities);
        for(String City: cities){
            System.out.println(City);

        }
        List<String> moreCities = Arrays.asList("Dubai","Mumbai","Singapore","goa");
        cities.addAll(moreCities);
        System.out.println("\nAfter adding more:" +cities);
        Collections.sort(cities);
        System.out.println("Sorted: "+cities);



    }

}

