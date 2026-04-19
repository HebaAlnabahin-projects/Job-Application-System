package com.example.demo1.LAB.Assignment1;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.PrintWriter;
import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class jobController implements Initializable {

    private String currentFont = "System";
    private String currentSize = "13";
    private String currentWeight = "normal";
    private String currentStyle = "normal";

    private void applyGlobalStyle() {
        String finalStyle = "-fx-font-family: '" + currentFont + "';" +
                "-fx-font-size: " + currentSize + "px;" +
                "-fx-font-weight: " + currentWeight + ";" +
                "-fx-font-style: " + currentStyle + ";";
        root.setStyle(finalStyle);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        LocalDate maxDate = LocalDate.of(2010, 1, 1);
        birthDate.setDayCellFactory(picker -> new DateCell() {
            public void updateItem(LocalDate date, boolean empty) {
                super.updateItem(date, empty);
                if (date != null && date.isAfter(maxDate)) {
                    setDisable(true);
                    setStyle("-fx-background-color: #f0f0f0; -fx-text-fill: #b0b0b0;");
                }
            }
        });

        ObservableList<String> items = FXCollections.observableArrayList(
                "Java",
                "Web",
                "Database Management",
                "Information Security",
                "Problem Solving",
                "Technical Writing"
        );

        availableSkills.setItems(items);
        selectedSkills.setItems(FXCollections.observableArrayList());

        availableSkills.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        selectedSkills.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
    }

    @FXML
    private MenuBar menubar;

    @FXML
    private MenuItem about;

    @FXML
    private TextField address;

    @FXML
    private RadioMenuItem arialFont;

    @FXML
    private Button arrow1;

    @FXML
    private Button arrow2;

    @FXML
    private ListView<String> availableSkills;

    @FXML
    private DatePicker birthDate;

    @FXML
    private RadioMenuItem bold;

    @FXML
    private RadioMenuItem boldanditalic;

    @FXML
    private ColorPicker colorPicker;

    @FXML
    private RadioButton divorced;

    @FXML
    private MenuItem exit;

    @FXML
    private ImageView imgView;

    @FXML
    private RadioMenuItem italic;

    @FXML
    private RadioMenuItem large;

    @FXML
    private RadioButton married;

    @FXML
    private RadioMenuItem medium;

    @FXML
    private TextField phone;

    @FXML
    private Button save;

    @FXML
    private ListView<String> selectedSkills;

    @FXML
    private RadioMenuItem serifFont;

    @FXML
    private RadioButton single;

    @FXML
    private Slider slider;

    @FXML
    private RadioMenuItem small;

    @FXML
    private ToggleGroup tg;

    @FXML
    private ToggleGroup tg1;

    @FXML
    private ToggleGroup tg2;

    @FXML
    private ToggleGroup tg3;

    @FXML
    private RadioMenuItem timesFont;

    @FXML
    private TextArea txtArea;

    @FXML
    private TextField txtName;

    @FXML
    private Button uploadCover;

    @FXML
    private Button uploadImage;

    @FXML
    private AnchorPane root;

    PrintWriter pr;

    @FXML
    void aboutHandle(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("About");
        alert.setHeaderText("Information about us");
        alert.setContentText("Job Application System \nAims to record data for job applications. \nHeba Alnabahin");
        alert.showAndWait();
    }

    @FXML
    void arialHandle(ActionEvent event) {
        currentFont = "Arial";
        applyGlobalStyle();
    }

    @FXML
    void arrow1handle(ActionEvent event) {
        ObservableList<String> selectedItems = availableSkills.getSelectionModel().getSelectedItems();

        if (selectedItems != null && !selectedItems.isEmpty()) {
            List<String> copyOfSelection = new ArrayList<>(selectedItems);

            selectedSkills.getItems().addAll(copyOfSelection);

            availableSkills.getItems().removeAll(copyOfSelection);

            availableSkills.getSelectionModel().clearSelection();
        }
    }

    @FXML
    void arrow2Handle(ActionEvent event) {
        String selected = selectedSkills.getSelectionModel().getSelectedItem();
        if (selected != null) {
            availableSkills.getItems().add(selected);
            selectedSkills.getItems().remove(selected);
        }
    }

    @FXML
     void availableSkillsHandle(ActionEvent event) {

    }

    @FXML
    void birthDateHandle(ActionEvent event) {

    }

    @FXML
    void boladanditalicHandle(ActionEvent event) {
        currentWeight = "bold";
        currentStyle = "italic";
        applyGlobalStyle();
    }

    @FXML
    void boldHandle(ActionEvent event) {
        currentWeight = "bold";
        applyGlobalStyle();
    }

    @FXML
    void colorPickerHandle(ActionEvent event) {
        if (event.getSource() == colorPicker) {
            String color = colorPicker.getValue().toString().substring(2, 8);
            root.setStyle("-fx-background-color:#" + color + ';');
//        root.setStyle("-fx-background-color:"+ +";");
        }
    }

    @FXML
    void exitHandle(ActionEvent event) {
//        ((Stage) menubar.getScene().getWindow()).close();
//        pr.close();
        System.exit(0);
    }

    @FXML
    void italicHandle(ActionEvent event) {
        currentStyle = "italic";
        applyGlobalStyle();
    }

    @FXML
    void largeHandle(ActionEvent event) {
        currentSize = "16";
        applyGlobalStyle();
    }

    @FXML
    void mediumHandle(ActionEvent event) {
        currentSize = "12";
        applyGlobalStyle();
    }

    @FXML
    void saveHandle(ActionEvent event) {
//        if (selectedSkills.getItems().isEmpty()) {
//            new Alert(Alert.AlertType.WARNING, "Please select at least one skill!").show();
//            return;
//        }

        String phoneNumber = phone.getText();

//        if (phoneNumber.isEmpty()) {
//            new Alert(Alert.AlertType.WARNING, "Phone number cannot be empty").show();
//            return;
//        }


        if (txtName.getText().isEmpty() || address.getText().isEmpty() || phone.getText().isEmpty() ||
                birthDate.getValue() == null || tg3.getSelectedToggle() == null || selectedSkills.getItems().isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please fill all fields and select at least one skill!").show();
            return;
        }

        if (!phoneNumber.matches("[0-9]+")) {
            new Alert(Alert.AlertType.ERROR, "Invalid phone number! Please enter numbers only (no letters or symbols).").show();
            return;
        }

        int randomNum = (int)(Math.random() * 1000);
        String fileName = txtName.getText() + "_" + randomNum + ".txt";

        try (PrintWriter writer = new PrintWriter(fileName)) {
            writer.println("Full Name: " + txtName.getText());
            writer.println("Address: " + address.getText());
            writer.println("Phone: " + phone.getText());
            writer.println("Birthdate: " + birthDate.getValue());

            RadioButton selectedStatus = (RadioButton) tg3.getSelectedToggle();
            writer.println("Marital Status: " + selectedStatus.getText());

            writer.println("Skills: " + selectedSkills.getItems());
            writer.println("Cover Letter:\n" + txtArea.getText());

            new Alert(Alert.AlertType.INFORMATION, "Application Saved Successfully as " + fileName).show();
            txtName.clear();
            address.clear();
            phone.clear();

            birthDate.setValue(null);
            colorPicker.setValue(javafx.scene.paint.Color.WHITE);
            tg3.selectToggle(null);

            availableSkills.getItems().addAll(selectedSkills.getItems());
            selectedSkills.getItems().clear();

            imgView.setImage(null);
            txtArea.clear();
            slider.setValue(10);
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Error saving file!").show();
        }
    }

    @FXML
    void selectedSkillsHandle(ActionEvent event) {

    }

    @FXML
    void serifHandle(ActionEvent event) {
        currentFont = "San Serif";
        applyGlobalStyle();
    }

    @FXML
    void sliderHandle(MouseEvent event) {
        double size = slider.getValue();
        txtArea.setStyle("-fx-font-size: " + size + "px;");
    }

    @FXML
    void smallHandle(ActionEvent event) {
        currentSize = "10";
        applyGlobalStyle();
    }

    @FXML
    void timesHandle(ActionEvent event) {
        currentFont = "Times New Roman";
        applyGlobalStyle();
    }

    @FXML
    void uploadCoverHandle(ActionEvent event) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));
        File file = fileChooser.showOpenDialog(null);
        if (file != null) {
            try (java.util.Scanner scanner = new java.util.Scanner(file)) {
                txtArea.clear();
                while (scanner.hasNextLine()) {
                    txtArea.appendText(scanner.nextLine() + "\n");
                }
            } catch (Exception e) {
                new Alert(Alert.AlertType.ERROR, "Could not read file").show();
            }
        }
    }

    @FXML
    void uploadimageHandle(ActionEvent event) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg"));
        File file = fileChooser.showOpenDialog(null);
        if (file != null) {
            imgView.setImage(new javafx.scene.image.Image(file.toURI().toString()));
        }
    }

}


