public abstract class Person {
    private String name;
    private double age;
    private String password;

    public Person(String name, double age, String password) {
        setName(name);
        setAge(age);
        setPassword(password);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name.trim();
    }

    public double getAge() {
        return age;
    }

    public void setAge(double age) {
        if (!Double.isFinite(age) || age < 0) {
            throw new IllegalArgumentException("Age must be a non-negative number");
        }
        this.age = age;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        if (password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("Password cannot be empty");
        }
        this.password = password;
    }

    public abstract void login();
}
