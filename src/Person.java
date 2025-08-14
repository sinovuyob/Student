public class Person {
    private String name;

        public Person(String name) {
            setName(name);
        }

        public String getName() {
            return name;
        }

        public final void setName(String name) {
            if (name == null || name.isBlank()) {
                throw new IllegalArgumentException("Name cannot be blank");
            }
            this.name = name;
        }
    }


