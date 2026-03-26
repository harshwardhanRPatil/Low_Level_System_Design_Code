package Design_Principles.Solid_Principle.Interface_Segregation_Principle.Good_Code.Concrete_Printer;

import Design_Principles.Solid_Principle.Interface_Segregation_Principle.Good_Code.Interface.Printer;

// as ypou can see now we have remove the LSP isseu and also the ISP isse as now we have the only code for what we need
// and aslo it remove the fat code issue
public class BasicPrinter implements Printer {
    @Override
    public void print(){

    }
}
