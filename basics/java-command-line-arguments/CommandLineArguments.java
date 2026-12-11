/*
 * Command Line Arguments in Java — runnable example
 * Full tutorial with explanations: https://tech-learn.dev/java/basics/java-command-line-arguments
 *
 * Run:
 *   java basics/java-command-line-arguments/CommandLineArguments.java
 *   java basics/java-command-line-arguments/CommandLineArguments.java --host myserver.com --port 9090 --debug --env prod
 *   java basics/java-command-line-arguments/CommandLineArguments.java 10 + 5
 */
public class CommandLineArguments {

    public static void main(String[] args) {
        System.out.println("Argument count: " + args.length);
        for (int i = 0; i < args.length; i++) {
            System.out.println("args[" + i + "] = \"" + args[i] + "\"");
        }

        if (args.length == 3 && args[1].matches("[-+*/]")) {
            calculator(args);
        } else {
            flags(args);
        }
    }

    // Positional arguments: <num1> <operator> <num2>
    static void calculator(String[] args) {
        double num1, num2;
        try {
            num1 = Double.parseDouble(args[0]);
            num2 = Double.parseDouble(args[2]);
        } catch (NumberFormatException e) {
            System.err.println("Error: both operands must be numbers.");
            System.exit(1);
            return;
        }
        String op = args[1];
        if (op.equals("/") && num2 == 0) {
            System.err.println("Error: division by zero.");
            System.exit(1);
        }
        double result = switch (op) {
            case "+" -> num1 + num2;
            case "-" -> num1 - num2;
            case "*" -> num1 * num2;
            default  -> num1 / num2;
        };
        System.out.printf("%.2f %s %.2f = %.2f%n", num1, op, num2, result);
    }

    // Named flags with defaults: --host --port --debug --env
    static void flags(String[] args) {
        String host = "localhost";
        int port = 8080;
        boolean debug = false;
        String env = "dev";

        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "--host" -> host = requireValue(args, i++, "--host");
                case "--env"  -> env = requireValue(args, i++, "--env");
                case "--debug" -> debug = true;
                case "--port" -> {
                    String raw = requireValue(args, i++, "--port");
                    try {
                        port = Integer.parseInt(raw);
                        if (port < 1 || port > 65535) throw new NumberFormatException();
                    } catch (NumberFormatException e) {
                        System.err.println("--port must be 1-65535");
                        System.exit(1);
                    }
                }
                default -> {
                    System.err.println("Unknown argument: " + args[i]);
                    printUsage();
                    System.exit(1);
                }
            }
        }
        System.out.printf("Host:  %s%nPort:  %d%nDebug: %b%nEnv:   %s%n", host, port, debug, env);
    }

    static String requireValue(String[] args, int i, String flag) {
        if (i + 1 >= args.length) {
            System.err.println(flag + " requires a value");
            System.exit(1);
        }
        return args[i + 1];
    }

    static void printUsage() {
        System.err.println("""
            Usage: java basics.CommandLineArguments [options]
                   java basics.CommandLineArguments <num1> <+|-|*|/> <num2>
            Options:
              --host <hostname>   Server hostname (default: localhost)
              --port <number>     Port number 1-65535 (default: 8080)
              --debug             Enable debug mode
              --env  <name>       Environment name (default: dev)
            """);
    }
}
