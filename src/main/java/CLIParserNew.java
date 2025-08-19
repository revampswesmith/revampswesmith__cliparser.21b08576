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

/**
 * Cannibalized from Oozie CLIParser into Falcon
 * Command line parser based on Apache common-cli 1.x that supports subcommands.
 */
public class CLIParserNew {
    public Map<String, Options> name2command;
    public Map<String, Boolean> commandWithArgs;
    public Map<String, String> commandsHelp;

    /**
     * Create a parser.
     *
     * @param aCliName name of the parser, for help purposes.
     * @param aCliHelp help for the CLI.
     */
    public CLIParserNew() {
        name2command = new Map<>();
        commandWithArgs = new Map<>();
        commandsHelp = new Map<>();
    }

    public CLIParserNew(Map<String, Options> name2command,
                        Map<String, Boolean> commandWithArgs,
                        Map<String, String> commandsHelp) {
        this.name2command = name2command;
        this.commandWithArgs = commandWithArgs;
        this.commandsHelp = commandsHelp;
    }

    public void VOLT_CLIParserNewCons(Map<String, Options> name2command,
                                 Map<String, Boolean> commandWithArgs,
                                 Map<String, String> commandsHelp) {
        this.name2command = name2command;
        this.commandWithArgs = commandWithArgs;
        this.commandsHelp = commandsHelp;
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
        name2command.put(command, commandOptions);
        commandWithArgs.put(command, hasArguments);
        commandsHelp.put(command, argsHelp);
    }

    public boolean hasHelpArgs(String name) {
        if (commandWithArgs.containsKey(name))
            return commandWithArgs.get(name);
        return false;
    }

    public Set<String> getHelpArgs() {
        Set<String> args = new Set<>();
        for (String s : commandsHelp) {
            if (commandWithArgs.containsKey(s)) {
                if (commandWithArgs.get(s))
                    args.add(commandsHelp.get(s));
            }
        }
        return args;
    }

    public void updateOption(String name, Options o) {
        if (name2command.containsKey(name)) {
            name2command.put(name, o);
        }
    }

    /**
     * Bean that represents a parsed command.
     */
    public static final class Command {
        private String name;
        private CommandLine commandLine;

        private Command(String name, CommandLine commandLine) {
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