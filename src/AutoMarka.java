public class AutoMarka {
    String name;
    int year;
    int price;
    String color;
    public AutoMarka(){
    }
    public AutoMarka(String name){
        this.name=name;
    }
    public AutoMarka(String name,int year){
        this.name=name;
        this.year=year;
    }

    public AutoMarka(String name,int year,int price,String color){
        this.name=name;
        this.year=year;
        this.price=price;
        this.color=color;
    }
    void info(){
        System.out.println("Марка: "+name);
        System.out.println("Жылы:"+year);
        System.out.println("Баасы:"+price);
        System.out.println("Ону:"+color);
        System.out.println();
    }
}
