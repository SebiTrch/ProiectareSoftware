package lab4;

public class Tanar {
    public Tanar(String name, int age, String address) {
        this.name = name;
        this.age = age;
        this.address = address;
    }

    private  String name;
    private  int age;
    private  String address;

    @Override
    public String toString() {
        return "Tanar{nume='" + name + "', varsta=" + age + ", adresa='" + address + "'}";
    }
}
