public class FacadeTest {

    public static void main(String[] args) {

        System.out.println("=== Testing Facade Pattern ===");

        ExitGateFacade exitGate = new ExitGateFacade();
        exitGate.processExit("D 1 LAAAA");
    }
}