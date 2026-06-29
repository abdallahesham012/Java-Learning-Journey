public class Constructor {
    private int age;
    private String name;
    private float amount;
    private String color;

    // *** no arg constructor *** // i can declare only one of the "" default or no args ""

    // Default Constructor >>>  String >> null, int,float >> zero, boolean >> false
    public Constructor()
    {
    }


    // no argument Constructor >>>  age >> 50, name >> Dodo, amount >> 2504.0
//    public Constructor()
//    {
//        this.age=50;
//        this.name="Dodo";
//        this.amount=2504f;
//    }


    // *** Parametrized constructor ***
    public Constructor(int age)
    {
        this.age=age;
    }

    public Constructor(int age,String name, float amount)
    {
        this.age=age;
        this.name=name;
        this.amount=amount;
    }


    // Constructor caning
    public Constructor(int age, String name, float amount, String color)
    {
        this(age,name,amount); // call the previous constructor
        this.color=color;
    }


    // Copy Constructor
    public Constructor(Constructor ob)
    {
        this.age=ob.age;
        this.name=ob.name;
        this.amount=ob.amount;
        //....

    }


    public void getValues()
    {
        System.out.println("age is " + age +"\nname is " + name + "\namount is "+ amount);
    }


}
