package commands;

public final class CommandFactory {
    private CommandFactory() {

    }

    public static Command createCommand(final String command) {
        switch (command) {
            case "startImport":
                return new StartImport();
            case "stopImport":
                return new StopImport();
            case "import":
                return new Import();
            case "patch":
                return new Patch();
            case "get":
                return new Get();
            default:
                throw new IllegalArgumentException("Wrong command name: " + command);
        }
    }
}
