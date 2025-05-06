package app;

import javafx.application.Application;
import javafx.stage.Stage;
import view.*;

public class Main extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        //  Test each view one by one
        //  Uncomment the view you want to test

        //  Test StartscreenView
//        StartScreenView startScreenView = new StartScreenView();
//        StartScreenView.start(primaryStage);

        //  Test LoginView
//        LoginView loginView = new LoginView();
//        loginView.start(primaryStage);

        //  Test SignupView
//        SignupView signupView = new SignupView();
//          signupView.start(primaryStage);

        //  Test CreateLobbyView
//          CreateLobbyView createLobbyView = new CreateLobbyView();
//          createLobbyView.start(primaryStage);

        //  Test JoinLobbyView
//          JoinLobbyView joinLobbyView = new JoinLobbyView();
//          joinLobbyView.start(primaryStage);

        //  Test GameRoundView
//          GameRoundView gameRoundView = new GameRoundView();
//          gameRoundView.start(primaryStage);

        //  Test GameEndView
//          GameEndView gameEndView = new GameEndView();
//          gameEndView.start(primaryStage);

        //  Test Homeview
            /*HomeView homeView = new HomeView();
            homeView.start(primaryStage);
             */
    // TestAdminHomeView
       /* AdminHomeView adminHomeView = new AdminHomeView();
        adminHomeView.start(primaryStage);*/

        // Test CreateWordView
       /* CreateWordView createWordView = new CreateWordView();
        createWordView.start(primaryStage);*/

        // Test DeleteWordView
     /*  DeleteWordView deleteWordView = new DeleteWordView();
        deleteWordView.start(primaryStage);*/

        // Test PlayerStatsView
   /*    PlayerStatsView playerStatsView = new PlayerStatsView();
        playerStatsView.start(primaryStage);*/

        // Test UpdateTimeView
      /* UpdateTimeView updateTimeView = new UpdateTimeView();
        updateTimeView.start(primaryStage);*/
    }
}