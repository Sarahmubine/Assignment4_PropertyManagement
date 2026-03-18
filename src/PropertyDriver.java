public class PropertyDriver {
public static void main(String[] args) {

ManagementCompany mc = new ManagementCompany("Campus Realty", "123-45-6789");

Property p1 = new Property("Apt 1", "Rockville", 1200.0, "Bob");
Property p2 = new Property("Apt 2", "Rockville", 1500.0, "Carol");

mc.addProperty(p1);
mc.addProperty(p2);

System.out.println(mc.toString());
}
}
