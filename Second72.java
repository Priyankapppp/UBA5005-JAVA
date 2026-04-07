class Second72{
    int year;
    String model;
    public Second72(int year, String model){
        this.year = year;
        this.model = model;
    }
    public static void main(String[] args){

        Second72 car=new Second72(2020, "Sedan");
        System.out.println("Car Year: " + car.year);
        System.out.println("Car Model: " + car.model);
        
    }
}