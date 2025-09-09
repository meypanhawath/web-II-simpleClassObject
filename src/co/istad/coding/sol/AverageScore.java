package co.istad.coding.sol;

public class AverageScore {
    double java;
    double js;
    double cpp;

    public AverageScore (double java, double js, double cpp) {
        this.java = java;
        this.js = js;
        this.cpp = cpp;
    }

    public double findAverage(){
        return (java + js + cpp) / 3;
    }
}
