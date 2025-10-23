Compile : javac --module-path ~/JavaFX/javafx-sdk-21.0.9/lib --add-modules javafx.controls,javafx.fxml -d bin src/HelloFX.java
Run : java --module-path ~/JavaFX/javafx-sdk-21.0.9/lib --add-modules javafx.controls,javafx.fxml -cp bin HelloFX

Lancer le run.sh : ./run.sh



javac --module-path ~/JavaFX/javafx-sdk-21.0.9/lib \
      --add-modules javafx.controls,javafx.fxml \
      -d bin $(find src -name "*.java")
