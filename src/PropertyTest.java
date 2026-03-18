import static org.junit.Assert.*;
import org.junit.Test;

public class PropertyTest {

@Test
public void testDefaultConstructor() {
Property p = new Property();

assertEquals("", p.getPropertyName());
assertEquals("", p.getCity());
assertEquals(0.0, p.getRentAmount(), 0.001);
assertEquals("", p.getOwner());
}

@Test
public void testParameterizedConstructor() {
Property p = new Property("Property-1", "Rockville", 3500.0, "Joe");

assertEquals("Property-1", p.getPropertyName());
assertEquals("Rockville", p.getCity());
assertEquals(3500.0, p.getRentAmount(), 0.001);
assertEquals("Joe", p.getOwner());
}

@Test
public void testCopyConstructor() {
Property p1 = new Property("Property-1", "Rockville", 3500.0, "Joe");
Property p2 = new Property(p1);

assertEquals(p1.getPropertyName(), p2.getPropertyName());
assertEquals(p1.getCity(), p2.getCity());
assertEquals(p1.getRentAmount(), p2.getRentAmount(), 0.001);
assertEquals(p1.getOwner(), p2.getOwner());
assertNotSame(p1, p2);
}

@Test
public void testSettersAndGetters() {
Property p = new Property();

p.setPropertyName("Property-2");
p.setCity("Gaithersburg");
p.setRentAmount(2500.0);
p.setOwner("Mary");

assertEquals("Property-2", p.getPropertyName());
assertEquals("Gaithersburg", p.getCity());
assertEquals(2500.0, p.getRentAmount(), 0.001);
assertEquals("Mary", p.getOwner());
}
}