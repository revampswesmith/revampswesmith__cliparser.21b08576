/**
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */


//import org.apache.commons.cli.GnuParser;
//import org.apache.commons.cli.Options;
import java.util.Iterator;
/**
 * Cannibalized from Oozie CLIParser into Falcon
 * Command line parser based on Apache common-cli 1.x that supports subcommands.
 */
public class CLIParser {

    public Set<Command> commands;

    /**
     * Create a parser.
     *
     * @param aCliName name of the parser, for help purposes.
     * @param aCliHelp help for the CLI.
     */
    public CLIParser() {
        commands = new Set<>();
    }

    public void VOLT_CLIParserCons(Set<Command> commands) {
        this.commands = commands;
    }

    /**
     * Add a command to the parser.
     *
     * @param command        comand name.
     * @param argsHelp       command arguments help.
     * @param commandHelp    command description.
     * @param commandOptions command options.
     * @param hasArguments   has args
     */
    public void addCommand(String command, String argsHelp, String commandHelp, Options commandOptions,
                           Boolean hasArguments) {
        CommandLine cl = new CommandLine(commandOptions, null, argsHelp, hasArguments);
        Command c = new Command(command, cl);
        commands.add(c);
    }

    public boolean hasHelpArgs(String name) {
        for (Command c : commands) {
            if (c.name.equals(name))
                return c.commandLine.hasArgs;
        }
        return false;
    }

    public Set<String> getHelpArgs() {
        Set<String> args = new Set<>();
        for (Command c : commands) {
            if (c.commandLine.hasArgs)
                args.add(c.commandLine.argsHelp);
        }
        return args;
    }

    public void updateOption(String name, Options o) {
        for (Command c : commands) {
            if (c.name.equals(name)) {
                c.commandLine.o = o;
            }
        }
    }

    /**
     * Bean that represents a parsed command.
     */
    public static final class Command {
        public String name;
        public CommandLine commandLine;

        public Command(String name, CommandLine commandLine) {
            this.name = name;
            this.commandLine = commandLine;
        }

        /**
         * Return the command name.
         *
         * @return the command name.
         */
        public String getName() {
            return name;
        }

        /**
         * Return the command line.
         *
         * @return the command line.
         */
        public CommandLine getCommandLine() {
            return commandLine;
        }
    }

    public String shortHelp() {
        return "use 'help' sub-command for help details";
    }

}