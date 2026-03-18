import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class PropertyAppFX extends Application {

private ManagementCompany company = new ManagementCompany("Campus Realty", "123-45-6789");

public void start(Stage stage) {

TextField nameField = new TextField();
TextField cityField = new TextField();
TextField rentField = new TextField();
TextField ownerField = new TextField();

TextArea outputArea = new TextArea();
outputArea.setPrefHeight(200);

Button addBtn = new Button("Add Property");
Button showBtn = new Button("Show All Properties");
Button totalBtn = new Button("Show Total Rent");

// ADD PROPERTY BUTTON
addBtn.setOnAction(e -> {
try {
String name = nameField.getText();
String city = cityField.getText();
double rent = Double.parseDouble(rentField.getText());
String owner = ownerField.getText();

Property p = new Property(name, city, rent, owner);
int index = company.addProperty(p);

outputArea.setText("Property added at index " + index);

} catch (Exception ex) {
outputArea.setText("Error: Check input values.");
}
});

// SHOW ALL PROPERTIES
showBtn.setOnAction(e -> {
outputArea.setText(company.toString());
});

// TOTAL RENT
totalBtn.setOnAction(e -> {
outputArea.setText("Total Rent: $" + company.totalRent());
});

GridPane grid = new GridPane();
grid.setVgap(10);
grid.setHgap(10);

grid.add(new Label("Property Name:"), 0, 0);
grid.add(nameField, 1, 0);

grid.add(new Label("City:"), 0, 1);
grid.add(cityField, 1, 1);

grid.add(new Label("Rent:"), 0, 2);
grid.add(rentField, 1, 2);

grid.add(new Label("Owner:"), 0, 3);
grid.add(ownerField, 1, 3);

HBox buttons = new HBox(10, addBtn, showBtn, totalBtn);

VBox root = new VBox(10, grid, buttons, outputArea);

Scene scene = new Scene(root, 400, 350);
stage.setScene(scene);
stage.setTitle("Property Management");
stage.show();
}

public static void main(String[] args) {
launch(args);
}
}
