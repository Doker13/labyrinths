package academy;

import academy.command.GenerateCommand;
import academy.command.SolveCommand;
import picocli.CommandLine;

@CommandLine.Command(
    name = "maze-app",
    version = "1.0",
    mixinStandardHelpOptions = true,
    description = "Maze generator and solver CLI application.",
    subcommands = {
        GenerateCommand.class,
        SolveCommand.class
    }
)
public class Application implements Runnable {

    public static void main(String[] args) {
        int exitCode = new CommandLine(new Application()).execute(args);
        System.exit(exitCode);
    }

    @Override
    public void run() {
        System.out.print("Use one of the subcommands:\n" +
            "generate - to generate maze\n" +
            "solve - to solve maze\n" +
            "Use the --help flag to see a description of the command and parameters\n");
    }
}
