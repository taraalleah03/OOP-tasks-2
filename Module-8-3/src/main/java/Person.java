import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;

public class Person {
    public static class PersonClass {

        private String name;
        private int age;
        private String city;

        public PersonClass(String name, int age, String city) {
            this.name = name;
            this.age = age;
            this.city = city;
        }

        public static void listAge(List<PersonClass> peopleList) {
            Comparator<PersonClass> ages = (p1, p2) -> Integer.compare(p1.getAge(), p2.getAge());
            peopleList.sort(ages);
            for (PersonClass p : peopleList) {
                System.out.println(p.getName() + " is " + p.getAge() + " years old.");
            }
        }

        private int getAge() {
            return age;
        }

        private String getName() {
            return name;
        }

        private String getCity() {
            return city;
        }

    }

    public static void main(String[] args) {
        List<PersonClass> people = new ArrayList<>();
        people.add(new PersonClass("Juno", 30, "Espoo"));
        people.add(new PersonClass("Oskar", 25, "Vantaa"));
        people.add(new PersonClass("Peter", 35, "Helsinki"));
        people.add(new PersonClass("Jose", 28, "Tampere"));
        people.add(new PersonClass("Kose", 27, "Tampere"));
        people.add(new PersonClass("Lose", 26, "Tampere"));
        people.add(new PersonClass("Mose", 25, "Tampere"));

        PersonClass.listAge(people);

        people.removeIf(person -> !person.getCity().equals("Tampere"));

        System.out.println("\nPeople that live Tampere:");
        for (PersonClass p : people) {
            System.out.println(p.getName() + " is " + p.getAge() + " years old.");
        }
    }
}


