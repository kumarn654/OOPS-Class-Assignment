

// Non-Luxury watch class
// Inherits Watch and implements TaxCalculator interface
class NonLuxuryWatch extends Watch implements TaxCalculator{
    static int  NonLuxuryCount;

    NonLuxuryWatch(String Name,String Address,int Amount){
        CustomerName = Name;
        CustomerAddress = Address;
        CapitalCost = Amount;
        NonLuxuryCount++;
    }



    @Override
    void PriceCalculation() {  // means to calculate retail price RetailPrice=((CapitalCost+ImportDuty+SalesTax)+75% profit)+6% GST
        TotalCost = ((CapitalCost + ImportDuty + SaleTax)+0.75 * Profit)+ 0.06 * GST;
    }
    @Override
    public double calculateImportDuty() {
        ImportDuty = CapitalCost * 0.15;
        return 0;
    }
    @Override
    public double calculateSalesTax() {
        SaleTax = CapitalCost * 0.065;
        return 0;
    }
    void totalCost(){
        TotalCost = CapitalCost + ImportDuty + SaleTax;
    }
    void Profit(){
        Profit = TotalCost * 0.75;
    }

    @Override
    public double calculateGST(double amount) {
        GST = (TotalCost + Profit) * 0.06;
        return 0;

    }
    void displayNonLuxuryWatch(){
        System.out.println("Thus Customer name is:"+CustomerName);
        System.out.println("The Customer Address is:"+CustomerAddress);
        System.out.println("The Price of Luxury Watch is:"+CapitalCost);
        System.out.println("The Sale Tax of Luxury Watch is:"+SaleTax);
        System.out.println("The Import Duty is:"+ImportDuty);
        System.out.println("The GST is:"+GST);
        System.out.println("The profit is:"+Profit);
        System.out.println("The number of Non luxury watch purchased:"+NonLuxuryCount);
        System.out.println("The Final Price is:"+TotalCost);
    }


}
// Luxury watch class
// Inherits Watch and implements TaxCalculator interface
class LuxuryWatch extends Watch implements TaxCalculator {
    static int LuxuryWatchCount;

    LuxuryWatch(String name,String Address,double price){
        CustomerName = name;
        CustomerAddress = Address;
        CapitalCost = price;
        LuxuryWatchCount++;

    }




    @Override
    void PriceCalculation() {  // means to calculate retail price RetailPrice=((CapitalCost+ImportDuty+SalesTax)+75% profit)+6% GST
        TotalCost = ((CapitalCost + ImportDuty + SaleTax)+0.75 * Profit)+ 0.06 * GST;
    }

    @Override
    public double calculateImportDuty() {
        ImportDuty = CapitalCost * 0.15;
        return 0;
    }

    @Override
    public double calculateSalesTax() {
        SaleTax = CapitalCost * 0.1;
        return 0;
    }
    void totalCost(){
        TotalCost = CapitalCost + ImportDuty + SaleTax;
    }
    void Profit(){
        Profit = TotalCost * 0.75;
    }

    @Override
    public double calculateGST(double amount) {
        GST = (TotalCost + Profit) * 0.06;
        return 0;

    }
    void displayLuxuryWatch(){
        System.out.println("Thus Customer name is:"+CustomerName);
        System.out.println("The Customer Address is:"+CustomerAddress);
        System.out.println("The Price of Luxury Watch is:"+CapitalCost);
        System.out.println("The Sale Tax of Luxury Watch is:"+SaleTax);
        System.out.println("The Import Duty is:"+ImportDuty);
        System.out.println("The GST is:"+GST);
        System.out.println("The Profit is:"+Profit);
        System.out.println("The number of luxury watch purchased:"+LuxuryWatchCount);
        System.out.println("The Final Price is:"+TotalCost);
    }

}
interface TaxCalculator{
    double calculateImportDuty();
    double calculateSalesTax();
    double calculateGST(double amount);
}

// Abstract class Watch
// Abstract classes cannot be instantiated directly, only subclasses can be created
// It provides common attributes and abstract method PriceCalculation() to be overridden


abstract class Watch {
    String CustomerName;
    String CustomerAddress;
    final int  WatchId;
    static int WatchCount;
    double CapitalCost;
    double TotalCost;
    double Profit;
    double ImportDuty;
    double SaleTax;
    double GST;
    double BGST;   // Before GST


    abstract void PriceCalculation();
    // Constructor: assigns unique WatchId and increments WatchCount
    // Demonstrates use of static variables and final fields
    Watch(){
        WatchCount++;
        WatchId = WatchCount;
    }



    public static void main(String[] args){


        LuxuryWatch LW = new LuxuryWatch("Nikhil kumar","Phase-2",20000);
        LuxuryWatch LW2 = new LuxuryWatch("Sonu Raja","Phase-3",5000);
        LW.calculateImportDuty();
        LW.calculateSalesTax();

        LW.totalCost();
        LW.Profit();
        LW.calculateGST(0);

        LW.PriceCalculation();
        LW.displayLuxuryWatch();

        NonLuxuryWatch NL = new NonLuxuryWatch("Baba Jan","Phase-5",90000);
        NonLuxuryWatch NL2 = new NonLuxuryWatch("Mami jan","Phase-8",60000);
        NL.calculateImportDuty();
        NL.calculateSalesTax();

        NL.totalCost();
        NL.Profit();
        NL.calculateGST(0);

        NL.PriceCalculation();
        NL.displayNonLuxuryWatch();

    }

}
// theoretical part
// task a
//Watch classs
//
//Attributes:
//String CustomerName
//String CustomerAddress
//final int WatchId
//static int WatchCount
//double CapitalCost
//double TotalCost
//double Profit
//double ImportDuty
//double SaleTax
//double GST
//double BGST
//Functions:
//abstract void PriceCalculation()
//Watch()
//LuxuryWatch
//Attributes:
//static int LuxuryWatchCount
//        (inherited from Watch)
//Functions:
//LuxuryWatch(String name, String Address, double price)
//void PriceCalculation()
//void totalCost()
//void Profit()
//double calculateImportDuty()
//double calculateSalesTax()
//double calculateGST(double amount)
//void displayLuxuryWatch()
//NonLuxuryWatch
//Attributes:
//static int NonLuxuryCount
//        (inherited from Watch)
//Functions:
//NonLuxuryWatch(String Name, String Address, int Amount)
//void PriceCalculation()
//void totalCost()
//void Profit()
//double calculateImportDuty()
//double calculateSalesTax()
//double calculateGST(double amount)
//void displayNonLuxuryWatch()