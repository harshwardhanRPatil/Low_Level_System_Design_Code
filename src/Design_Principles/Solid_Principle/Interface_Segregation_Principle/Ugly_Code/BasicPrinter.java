package Design_Principles.Solid_Principle.Interface_Segregation_Principle.Ugly_Code;

public class BasicPrinter implements Machine {
    @Override
    public void print() {

    }

    // as we have to have some methodn that is not even need and a't even have
    // it also caiuse the LSP isse as we haveing the implementation of the un use isse
    // aslso have the fat issue
    @Override
    public void scan() {
        throw new UnsupportedOperationException("Cannot scan");
    }

    @Override
    public void fax() {
        throw new UnsupportedOperationException("Cannot fax");
    }
}
