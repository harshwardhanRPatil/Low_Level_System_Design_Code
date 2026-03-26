package Design_Principles.Solid_Principle.Open_Closed_Principle.Good_Code;


interface shapes{
    public double calculateArea(double radius);
}

// as you can see now i can add multiple new dhape and not break the code that already work
// and also remove the fat code issue
// and if i want i can add some more code only for cirlce endless if else also ekement

class circle implements shapes{
    @Override
    public double calculateArea(double radius){
        return 0.0;
    }
}

class rectangle implements shapes{
    @Override
    public double calculateArea(double radius){
        return 0.0;
    }
}


public class Shape {


}
