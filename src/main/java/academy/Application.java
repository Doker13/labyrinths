package academy;

import academy.command.GenerateCommand;
import academy.command.SolveCommand;
import picocli.CommandLine;

@CommandLine.Command(
        name = "maze-app",
        version = "1.0",
        mixinStandardHelpOptions = true,
        description = "Maze generator and solver CLI application.",
        subcommands = {GenerateCommand.class, SolveCommand.class})
public class Application implements Runnable {

    public static void main(String[] args) {
        CommandLine cmd = new CommandLine(new Application());
        cmd.setCaseInsensitiveEnumValuesAllowed(true);

        int exit = cmd.execute(args);
        System.exit(exit);
    }

    @Override
    public void run() {
        System.out.print(
                """
            Use one of the subcommands:
            generate - to generate maze
            solve - to solve maze
            Use the --help flag to see a description of the command and parameters
            """);
    }
}
