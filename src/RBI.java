public class RBI {
    double rateOfInterest(){
        return 6.5;
    }
}
class ICICI extends RBI{
    @Override
    double rateOfInterest(){
        return 7.2;
    }
}
class HDFC extends RBI{
    @Override
    double rateOfInterest(){
        return 7.8;
    }
}
class Demo1{
    public static void main(String[] args){
        RBI r = new RBI();
        HDFC h = new HDFC();
        ICICI i = new ICICI();
        System.out.println(r.rateOfInterest()+"%");
        System.out.println(h.rateOfInterest()+"%");
        System.out.println(i.rateOfInterest()+"%");
    }
}