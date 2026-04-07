public class Main
{
    public void bike(){
        System.out.println("Its going very fast");
    }
    public void speed(int maxspeeed)
    {
        System.out.println("The max speed is "+maxspeeed);
    }
    public static void main(String[] args) {
        Main m1=new Main();
        m1.bike();
        m1.speed(200);
        
}
}