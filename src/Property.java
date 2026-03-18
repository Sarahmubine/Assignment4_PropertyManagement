
public class Property {
private String propertyName;
private String city;
private double rentAmount;
private String owner;

// Default constructor
public Property() {
propertyName = "";
city = "";
rentAmount = 0.0;
owner = "";
}

// Parameterized constructor (FULL and CORRECT)
public Property(String propertyName, String city, double rentAmount, String owner) {
this.propertyName = propertyName;
this.city = city;
this.rentAmount = rentAmount;
this.owner = owner;
}

// Copy constructor
public Property(Property other) {
this.propertyName = other.propertyName;
this.city = other.city;
this.rentAmount = other.rentAmount;
this.owner = other.owner;
}

// Getters
public String getPropertyName() {
return propertyName;
}

public String getCity() {
return city;
}

public double getRentAmount() {
return rentAmount;
}

public String getOwner() {
return owner;
}

// Setters
public void setPropertyName(String propertyName) {
this.propertyName = propertyName;
}

public void setCity(String city) {
this.city = city;
}

public void setRentAmount(double rentAmount) {
this.rentAmount = rentAmount;
}

public void setOwner(String owner) {
this.owner = owner;
}

// toString method
@Override
public String toString() {
return propertyName + ", " + city + ", Rent: $"
+ String.format("%.2f", rentAmount)
+ ", Owner: " + owner;
}
}