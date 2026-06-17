module upo20049427.trialapp2_0 {
    requires javafx.controls;
    requires javafx.fxml;


    opens upo20049427.trialapp2_0 to javafx.fxml;
    exports upo20049427.trialapp2_0;
    exports upo20049427.trialapp2_0.view;
    opens upo20049427.trialapp2_0.view to javafx.fxml;
    exports upo20049427.trialapp2_0.control;
    opens upo20049427.trialapp2_0.control to javafx.fxml;
}