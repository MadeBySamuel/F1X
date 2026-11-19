module com.example.f1xgame {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;
    requires javafx.media;
    requires javafx.swing;
    requires java.logging;

    opens f1game.gamemodes to javafx.fxml;
    exports f1game.gamemodes;
    exports gui;
    exports f1game.game;
    opens f1game.game to javafx.fxml;
    exports f1game.teamsFactory;
    opens f1game.teamsFactory to javafx.fxml;
}