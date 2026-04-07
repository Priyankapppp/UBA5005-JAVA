public class p72{
    public void speed()
    {
        System.out.println("it goes in full speed");
    }
     public void maxspeed(int max)
    {
        System.out.println("maximum speed is: " + max);
    }
    public void limit(int lim){
        if(lim<80){
            System.out.println("you are going under the speed limit");
        }
        else{
            System.out.println("you are going over the speed limit");
        }
    }
    public static void main(String[] args){
        p72 car=new p72();
        car.speed();
        car.maxspeed(200);
        car.limit(60);
    }
}