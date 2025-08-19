public class GnuParser {
    public CommandLine parse(Options o, List<String> args, String argsHelp, Boolean b) {
        return new CommandLine(o, args, argsHelp, b);
    }
}