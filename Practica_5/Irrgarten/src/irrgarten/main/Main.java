package irrgarten.main;

import irrgarten.Game;
import irrgarten.UI.GraphicUI;
import irrgarten.controller.Controller;

public class Main {

    public static void main(String[] args) {
        GraphicUI view = new GraphicUI();
        Game game = new Game(2);
        Controller controller = new Controller(game, view);

        controller.play();
    }
}