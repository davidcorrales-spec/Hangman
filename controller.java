package view;

import controller.HangmanController;
import java.util.ArrayList;
import java.util.List;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class HangmanView implements HangmanViewContract {
    private final BorderPane root;
    private final TextField nameField;
    private final Button newGameButton;
    private final Button historyButton;
    private final HangmanDrawer drawer;
    private final HBox wordSlotsBox;
    private final Label attemptsLabel;
    private final Label messageLabel;
    private final List<Label> slotLabels;

    public HangmanView() {
        this.root = new BorderPane();
        this.root.setPadding(new Insets(16));

        this.nameField = new TextField();
        this.nameField.setPromptText("Nombre del jugador");

        this.newGameButton = new Button("Nueva partida");
        this.historyButton = new Button("Ver historial");
        this.drawer = new HangmanDrawer();
        this.wordSlotsBox = new HBox(8);
        this.wordSlotsBox.setAlignment(Pos.CENTER);

        this.attemptsLabel = new Label("Intentos restantes: 6 de 6");
        this.messageLabel = new Label("Pulsa una letra en el teclado");
        this.slotLabels = new ArrayList<>();

        buildLayout();
    }

    private void buildLayout() {
        Label titleLabel = new Label("Hangman · El ahorcado");
        titleLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        Label nameCaption = new Label("Nombre del jugador");
        HBox.setHgrow(nameField, Priority.ALWAYS);
        HBox nameRow = new HBox(10, nameField, newGameButton);
        nameRow.setAlignment(Pos.CENTER_LEFT);

        VBox topBox = new VBox(8, titleLabel, nameCaption, nameRow);
        topBox.setPadding(new Insets(0, 0, 12, 0));

        Label secretWordTitle = new Label("Palabra secreta");
        VBox centerBox = new VBox(
            12,
            drawer,
            secretWordTitle,
            wordSlotsBox,
            attemptsLabel,
            messageLabel
        );
        centerBox.setAlignment(Pos.CENTER);
        centerBox.setPadding(new Insets(16));
        centerBox.setStyle(
            "-fx-border-color: #cccccc; -fx-border-radius: 6; -fx-background-radius: 6;"
        );

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        HBox bottomBox = new HBox(historyButton, spacer);
        bottomBox.setPadding(new Insets(12, 0, 0, 0));

        root.setTop(topBox);
        root.setCenter(centerBox);
        root.setBottom(bottomBox);
    }

    public void bindController(HangmanController controller, Scene scene) {
        newGameButton.setOnAction(e -> controller.onNewGameClicked());
        historyButton.setOnAction(e -> controller.onViewHistoryClicked());
        scene.setOnKeyTyped(controller::onKeyTyped);
    }

    public BorderPane getRoot() {
        return root;
    }

    @Override
    public String getPlayerNameInput() {
        return nameField.getText();
    }

    @Override
    public void clearFocusToBoard() {
        root.requestFocus();
    }

    @Override
    public void renderWordSlots(char[] revealedLetters) {
        wordSlotsBox.getChildren().clear();
        slotLabels.clear();

        for (char c : revealedLetters) {
            Label slot = new Label(c == '_' ? "" : String.valueOf(Character.toUpperCase(c)));
            slot.setMinSize(36, 42);
            slot.setPrefSize(36, 42);
            slot.setAlignment(Pos.CENTER);
            slot.setStyle(
                "-fx-border-color: #333333; -fx-border-width: 1.5; "
                + "-fx-font-size: 16px; -fx-font-weight: bold; -fx-background-color: #ffffff;"
            );
            slotLabels.add(slot);
            wordSlotsBox.getChildren().add(slot);
        }
    }

    @Override
    public void updateAttempts(int remainingAttempts, int maxAttempts) {
        attemptsLabel.setText("Intentos restantes: " + remainingAttempts + " de " + maxAttempts);
    }

    @Override
    public void updateMessage(String message) {
        messageLabel.setText(message);
    }

    @Override
    public void updateDrawing(int mistakes) {
        drawer.draw(mistakes);
    }

    @Override
    public void resetDrawing() {
        drawer.reset();
    }

    @Override
    public void showHistoryDialog(List<String> lines, boolean emptyOrMissing) {
        if (emptyOrMissing) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Historial de partidas");
            alert.setHeaderText(null);
            alert.setContentText("No hay partidas guardadas.");
            alert.showAndWait();
            return;
        }

        Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.setTitle("Historial de partidas");

        TextArea area = new TextArea(String.join(System.lineSeparator(), lines));
        area.setEditable(false);
        area.setPrefSize(420, 240);

        VBox box = new VBox(10, area);
        box.setPadding(new Insets(12));
        dialog.setScene(new Scene(box));
        dialog.showAndWait();
    }
}