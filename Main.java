impoimport org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;

public class Main {
    public static void main(String[] args) throws Exception {
        // Example Hapavac code
        String code = "let name: String = \"Seun\"\nprint(name)";

        // Create ANTLR input stream from the code
        CharStream input = CharStreams.fromString(code);

        // Create the lexer and parser
        HapavacLexer lexer = new HapavacLexer(input);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        HapavacParser parser = new HapavacParser(tokens);

        // Parse the program starting from the 'program' rule
        ParseTree tree = parser.program();

        // Print the parse tree
        System.out.println(tree.toStringTree(parser));
    }
}￼Enter
