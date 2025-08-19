public class CommandLine {
    public Options o;
    public List<String> args;
    public String argsHelp;
    public Boolean hasArgs;

    public CommandLine(Options o, List<String> args, String argsHelp, Boolean b) {
        this.o = o;
        this.args = args;
        this.argsHelp = argsHelp;
        this.hasArgs = b;
    }
}