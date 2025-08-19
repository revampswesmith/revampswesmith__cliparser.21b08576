import org.sosy_lab.sv_benchmarks.Verifier;
import java.util.Iterator;
public class Main {
    public static void main(String[] args) {
        testConstructor();
        testUpdateOption();
        testAddCommand1();
        testGetHelpArgs1();
        testHasHelpArgs1();
    }

    public static void testConstructor() {
        CLIParser o = new CLIParser();
        Verifier.assume(cex_harness(o));
        CLIParserNew n = new CLIParserNew();
        assert(check(o, n));
    }

    public static void testAddCommand1() {
        CLIParser o = nondetCLIParser(0);
        CLIParserNew n = nondetCLIParserNew(0);
        Verifier.assume(check(o, n));
        String v0 = freshNondetString(Verifier.nondetInt());
        String v1 = nondetString(Verifier.nondetInt());
        String v2 = nondetString(Verifier.nondetInt());
        Options v3 = nondetOptions(Verifier.nondetInt());
        boolean v4 = Verifier.nondetBoolean();
        o.addCommand(v0, v1, v2, v3, v4);
        Verifier.assume(cex_harness(o));
        n.addCommand(v0, v1, v2, v3, v4);
        assert(check(o, n));
    }

    public static void testHasHelpArgs1() {
        CLIParser o = nondetCLIParser(1);
        CLIParserNew n = nondetCLIParserNew(1);
        Verifier.assume(check(o, n));
        String v0 = nondetString(Verifier.nondetInt());
        boolean b1 = o.hasHelpArgs(v0);
        Verifier.assume(cex_harness(o));
        boolean b2 = n.hasHelpArgs(v0);
        assert(b1 == b2);
        assert(check(o, n));
    }

    public static boolean object_equals(Object o1, Object o2) {
        if (o1 == null) return o2 == null;
        if (o2 == null) return o1 == null;
        return o1.equals(o2);
    }

    public static void testGetHelpArgs1() {
        CLIParser o = nondetCLIParser(1);
        CLIParserNew n = nondetCLIParserNew(1);
        Verifier.assume(check(o, n));
        Set<String> r0 = o.getHelpArgs();
        Verifier.assume(cex_harness(o));
        Set<String> r1 = n.getHelpArgs();
        assert(object_equals(r0, r1));
        assert(check(o, n));
    }


    public static void testUpdateOption1() {
        CLIParser o = nondetCLIParser(1);
        CLIParserNew n = nondetCLIParserNew(1);
        Verifier.assume(check(o, n));
        String v0 = nondetString(Verifier.nondetInt());
        Options v1 = nondetOptions(1);
        o.updateOption(v0, v1);
        Verifier.assume(cex_harness(o));
        n.updateOption(v0, v1);
        assert(check(o, n));
    }

    public static void testUpdateOption() {
        String name = genRandomString(Verifier.nondetInt());
        String s1 = genRandomString(Verifier.nondetInt());
        String s2 = genRandomString(Verifier.nondetInt());
        List<String> args1 = genRandomArgList(s1, s2, Verifier.nondetBoolean(), Verifier.nondetBoolean());
        Options o1 = new Options(genRandomString(Verifier.nondetInt()));
        CommandLine cl1 = new CommandLine(o1, args1, genRandomString(Verifier.nondetInt()), Verifier.nondetBoolean());
        CLIParser.Command comm1 = new CLIParser.Command(genRandomString(Verifier.nondetInt()), cl1);
        Set<CLIParser.Command> commSet = genRandomCommandSet(comm1, Verifier.nondetBoolean());
        Map<String, String> commHelp = genRandomCommandsHelp(
                genRandomString(Verifier.nondetInt()), genRandomString(Verifier.nondetInt()), Verifier.nondetBoolean());
        Map<String, Boolean> commArgs = genRandomCommandWithArgs(genRandomString(Verifier.nondetInt()),
                Verifier.nondetBoolean(), Verifier.nondetBoolean());
        Map<String, Options> name2Command = genRandomName2command(genRandomString(Verifier.nondetInt()), o1, Verifier.nondetBoolean());
        CLIParser o = new CLIParser();
        CLIParserNew n = new CLIParserNew();
        o.VOLT_CLIParserCons(commSet);
        n.VOLT_CLIParserNewCons(name2Command, commArgs, commHelp);
        Verifier.assume(check(o, n));
        String name2 = genRandomString(Verifier.nondetInt());
        Options o2 = new Options(genRandomString(Verifier.nondetInt()));
        o.updateOption(name2, o2);
        Verifier.assume(cex_harness(o));
        n.updateOption(name2, o2);
        assert(check(o, n));
    }

    public static Options nondetOptions(int depth) {
        String v0 = nondetString(Verifier.nondetInt());
        return new Options(v0);
    }

    public static Map<String, Options> nondetMap_String_Options(int depth) {
        Map<String, Options> r = new Map<>();
        int i = 0;
        while(i < depth) {
            if (Verifier.nondetBoolean()) {
                String v1 = nondetCombinedStrings(Verifier.nondetInt());
                Options v2 = nondetOptions(Verifier.nondetInt());
                r.put(v1, v2);
            }
            i++;
        }
        return r;
    }

    public static Map<String, Boolean> nondetMap_String_Boolean(int depth) {
        Map<String, Boolean> r = new Map<>();
        int i = 0;
        while(i < depth) {
            if (Verifier.nondetBoolean()) {
                String v1 = nondetCombinedStrings(Verifier.nondetInt());
                boolean v2 = Verifier.nondetBoolean();
                r.put(v1, v2);
            }
            i++;
        }
        return r;
    }

    public static Map<String, String> nondetMap_String_String(int depth) {
        Map<String, String> r = new Map<>();
        int i = 0;
        while(i < depth) {
            if (Verifier.nondetBoolean()) {
                String v1 = nondetCombinedStrings(Verifier.nondetInt());
                String v2 = nondetString(Verifier.nondetInt());
                r.put(v1, v2);
            }
            i++;
        }
        return r;
    }

    public static List<String> nondetList_String(int depth) {
        List<String> r = new List<>();
        int i = 0;
        while(i < depth) {
            if (Verifier.nondetBoolean()) {
                String v0 = nondetString(Verifier.nondetInt());
                r.add(v0);
            }
            i++;
        }
        return r;
    }

    public static CommandLine nondetCommandLine(int depth) {
        Options v0 = nondetOptions(depth);
        List<String> v1 = nondetList_String(depth);
        String v2 = nondetString(Verifier.nondetInt());
        boolean v3 = Verifier.nondetBoolean();
        return new CommandLine(v0, v1, v2, v3);
    }

    public static CLIParser.Command nondetCommand(int depth) {
        String v0 = nondetString(Verifier.nondetInt());
        CommandLine v1 = nondetCommandLine(depth);
        return new CLIParser.Command(v0, v1);
    }

    public static CLIParserNew nondetCLIParserNew(int depth) {
        Map<String, Options> v0 = nondetMap_String_Options(depth);
        Map<String, Boolean> v1 = nondetMap_String_Boolean(depth);
        Map<String, String> v2 = nondetMap_String_String(depth);
        return new CLIParserNew(v0, v1, v2);
    }

    public static CLIParser nondetCLIParser(int depth) {
        CLIParser r = new CLIParser();
        int i = 0;
        while(i < depth) {
            if (Verifier.nondetBoolean()) {
                String v0 = nondetString(Verifier.nondetInt());
                String v1 = nondetString(Verifier.nondetInt());
                String v2 = nondetString(Verifier.nondetInt());
                Options v3 = nondetOptions(Verifier.nondetInt());
                boolean v4 = Verifier.nondetBoolean();
                r.addCommand(v0, v1, v2, v3, v4);
            }
            i++;
        }
        return r;
    }

    public static boolean cex_harness(CLIParser o) {
        CLIParserNew n = nondetCLIParserNew(2);
        return check(o, n);
    }

//    public static boolean cex_harness(CLIParser o) {
//        String name = genRandomString(Verifier.nondetInt());
//        String s1 = genRandomString(Verifier.nondetInt());
//        String s2 = genRandomString(Verifier.nondetInt());
//        Options o1 = new Options(genRandomString(Verifier.nondetInt()));
//        Options o2 = new Options(genRandomString(Verifier.nondetInt()));
//
//        Map<String, String> commHelp = genRandomCommandsHelpFull(
//                genRandomString(Verifier.nondetInt()), genRandomString(Verifier.nondetInt()),
//                genRandomString(Verifier.nondetInt()), genRandomString(Verifier.nondetInt()),
//                Verifier.nondetBoolean(), Verifier.nondetBoolean());
//        Map<String, Boolean> commArgs = genRandomCommandWithArgsFull(genRandomString(Verifier.nondetInt()),
//                Verifier.nondetBoolean(), genRandomString(Verifier.nondetInt()),
//                Verifier.nondetBoolean(), Verifier.nondetBoolean(), Verifier.nondetBoolean());
//        Map<String, Options> name2Command = genRandomName2commandFull(genRandomString(Verifier.nondetInt()), o1,
//                genRandomString(Verifier.nondetInt()), o2, Verifier.nondetBoolean(), Verifier.nondetBoolean());
//        CLIParserNew n = new CLIParserNew();
//        n.VOLT_CLIParserNewCons(name2Command, commArgs, commHelp);
//        return check(o, n);
//    }

    public static boolean setEquals(Set<String> args1, Set<String> args2) {
        boolean b1 = args1 == null;
        boolean b2 = args2 == null;
        if (b1 != b2) return false;
        if (b1 || b2) return true;
        if (args1.size() != args2.size()) return false;
        for (String arg : args1) {
            if (!args2.contains(arg))
                return false;
        }
        return true;
    }


    public static Map<String, String> genRandomCommandsHelp(String s1, String s2, boolean b1) {
        Map<String, String> n2c = new Map<>();
        if (b1) {
            n2c.put(s1, s2);
        }
        return n2c;
    }

    public static Map<String, String> genRandomCommandsHelpFull(String s1, String s2, String s3, String s4, boolean b1, boolean b2) {
        Map<String, String> n2c = new Map<>();
        if (b1) {
            n2c.put(s1, s2);
        }
        if (b2) {
            n2c.put(s3, s4);
        }
        return n2c;
    }
    public static Map<String, Boolean> genRandomCommandWithArgs(String s1, Boolean b0, boolean b1) {
        Map<String, Boolean> n2c = new Map<>();
        if (b1) {
            n2c.put(s1, b0);
        }
        return n2c;
    }

    public static Map<String, Boolean> genRandomCommandWithArgsFull(String s1, Boolean b0, String s2, Boolean b1, boolean b2, boolean b3) {
        Map<String, Boolean> n2c = new Map<>();
        if (b2) {
            n2c.put(s1, b0);
        }
        if (b3) {
            n2c.put(s2, b1);
        }
        return n2c;
    }

    public static Map<String, Options> genRandomName2command(String s1, Options o1, boolean b1) {
        Map<String, Options> n2c = new Map<>();
        if (b1) {
            n2c.put(s1, o1);
        }
        return n2c;
    }

    public static Map<String, Options> genRandomName2commandFull(String s1, Options o1, String s2, Options o2, boolean b1, boolean b2) {
        Map<String, Options> n2c = new Map<>();
        if (b1) {
            n2c.put(s1, o1);
        }
        if (b2) {
            n2c.put(s2, o2);
        }
        return n2c;
    }

    public static Set<CLIParser.Command> genRandomCommandSet(CLIParser.Command comm, boolean b1) {
        Set<CLIParser.Command> commSet = new Set<>();
        if (b1) {
            commSet.add(comm);
        }
        return commSet;
    }

    public static List<String> genRandomArgList(String s1, String s2, boolean b1, boolean b2) {
        List<String> s = new List<>();
        if (b1) {
            s.add(s1);
        }
        if (b2) {
            s.add(s2);
        }
        return s;
    }

    public static String nondetString(int i) {
        if (i == 0) {
            return "a";
        } else if (i == 1) {
            return "b";
        } else if (i == 2) {
            return "c";
        } else if (i == 3){
            return "d";
        } else if (i == 4) {
            return "e";
        } else if (i == 5) {
            return "f";
        } else {
            return "g";
        }
    }

    public static String freshNondetString(int i) {
        if (i == 0) {
            return "h";
        } else if (i == 1) {
            return "i";
        } else if (i == 2) {
            return "j";
        } else if (i == 3){
            return "k";
        } else if (i == 4) {
            return "l";
        } else if (i == 5) {
            return "m";
        } else {
            return "n";
        }
    }

    public static String nondetCombinedStrings(int i) {
        if (i == 0) {
            return "a";
        } else if (i == 1) {
            return "b";
        } else if (i == 2) {
            return "c";
        } else if (i == 3){
            return "d";
        } else if (i == 4) {
            return "e";
        } else if (i == 5) {
            return "f";
        } else if (i == 6) {
            return "g";
        } else if (i == 7) {
            return "i";
        } else if (i == 8) {
            return "j";
        } else if (i == 9){
            return "k";
        } else if (i == 10) {
            return "l";
        } else if (i == 11) {
            return "m";
        } else {
            return "n";
        }
    }
    public static String genRandomString(int i) {
        if (i == 0) {
            return "a";
        } else if (i == 1) {
            return "b";
        } else if (i == 2) {
            return "c";
        } else if (i == 3){
            return "d";
        } else if (i == 4) {
            return "e";
        } else if (i == 5) {
            return "f";
        } else {
            return "g";
        }
    }

    public static boolean check(CLIParser o, CLIParserNew n) {
        if (o.commands == null
                || n.name2command == null
                || n.commandWithArgs == null
                || n.commandsHelp == null)
            return false;
        int size = o.commands.size();
        if (size != n.name2command.size())
            return false;
        if (size != n.commandWithArgs.size())
            return false;
        if (size != n.commandsHelp.size())
            return false;
        for (CLIParser.Command c : o.commands) {
            String name = c.getName();
            CommandLine cl = c.getCommandLine();
            Boolean hasArg = cl.hasArgs;
            Options opt = cl.o;
            String help = cl.argsHelp;
            Boolean hasArg2 = n.commandWithArgs.get(name);
            Options opt2 = n.name2command.get(name);
            String help2 = n.commandsHelp.get(name);
            if (hasArg2 == null || opt2 == null || help2 == null)
                return false;
            if (!hasArg.equals(hasArg2))
                return false;
            if (!opt.equals(opt2))
                return false;
            if (!help2.equals(help))
                return false;
        }
        return true;
    }

}