import view.*;

import controller.*;

public class MainApp {
public static void main(String args[])
{
    view view = new view();
    controller controller = new controller(view);

    controller.start();
}
}
