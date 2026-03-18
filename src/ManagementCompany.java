public class ManagementCompany {
private String name;
private String taxId;
private Property[] properties;
private int propertyCount;

public static final int MAX_PROPERTIES = 5;

public ManagementCompany(String name, String taxId) {
this.name = name;
this.taxId = taxId;
properties = new Property[MAX_PROPERTIES];
propertyCount = 0;
}

public ManagementCompany(ManagementCompany other) {
this.name = other.name;
this.taxId = other.taxId;
this.propertyCount = other.propertyCount;
this.properties = new Property[MAX_PROPERTIES];

for (int i = 0; i < propertyCount; i++) {
this.properties[i] = new Property(other.properties[i]);
}
}

public String getName() {
return name;
}

public String getTaxId() {
return taxId;
}

public int getPropertyCount() {
return propertyCount;
}

public Property getProperty(int index) {
if (index >= 0 && index < propertyCount) {
return properties[index];
}
return null;
}

public int addProperty(Property p) {
if (propertyCount >= MAX_PROPERTIES) {
return -1;
}

properties[propertyCount] = new Property(p);
propertyCount++;
return propertyCount - 1;
}

public double totalRent() {
double total = 0.0;
for (int i = 0; i < propertyCount; i++) {
total += properties[i].getRentAmount();
}
return total;
}

@Override
public String toString() {
String result = "Management Company: " + name + " (Tax ID: " + taxId + ")\n";
result += "Properties:\n";

for (int i = 0; i < propertyCount; i++) {
result += i + ": " + properties[i].toString() + "\n";
}

result += "Total Rent: $" + String.format("%.2f", totalRent());
return result;
}
}