package Design_Principles.Solid_Principle.Open_Closed_Principle.Ugly_Code;

public class Shape {
    private int size;


    // as you see there is no issue in this code and you can youa and add change new sahp so why i need the OCP
    // if i add new change and it can break the code as it work fine for circle and rectangle
    // if i need some more operation for the shape i add all change here only which make the file The "Fat" Class Problem as even i need for 1 shape
    // and there will be endless if else that i don;t need
    // so best approch is to hav ethe interface

        public double calculateArea(String type){
            if (type.equals("circle")) {
                // Circle area calculation
            } else if (type.equals("rectangle")) {
                // Rectangle area calculation
            }
            // Adding a triangle requires modifying this method
            return 0.0;
        }
}
