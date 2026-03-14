//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
Scanner scanner=new Scanner(System.in);
    System.out.print("1-машинанын маркасы:");
    String name1=scanner.nextLine();
    System.out.print("1-машинанын жылы:");
    int year1=scanner.nextInt();
    System.out.println("1-машинынын баасы:");
    int price1=scanner.nextInt();
    System.out.println("1-машинанын ону:");
    String color1=scanner.nextLine();
    scanner.nextLine();



    AutoMarka car1=new AutoMarka();
    AutoMarka car2=new AutoMarka(name1);
    AutoMarka car3=new AutoMarka(name1,year1);
    AutoMarka car4=new AutoMarka(name1,year1,price1,color1);


    car4.info();

}
