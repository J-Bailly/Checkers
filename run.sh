#!/bin/bash
javac --module-path ~/JavaFX/javafx-sdk-21.0.9/lib \
      --add-modules javafx.controls,javafx.fxml \
      -d bin $(find src -name "*.java")

java --module-path ~/JavaFX/javafx-sdk-21.0.9/lib \
     --add-modules javafx.controls,javafx.fxml \
     -cp bin fr.ohjuju.checkers.Main

