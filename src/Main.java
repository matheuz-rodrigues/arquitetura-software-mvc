import controller.SistemaController;
import model.SistemaModel;
import view.SistemaView;

public class Main {
    public static void main(String[] args) {
        SistemaModel model = new SistemaModel();
        SistemaView view = new SistemaView();
        SistemaController controller = new SistemaController(model, view);
        controller.iniciar();
    }
}
