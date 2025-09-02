
public class Character<E> {


   
    protected String name;
    private int age;
    private int HP;
    private int AP;
    private int SP;
    private int MP;
    private int Human;
    private int Elf;
    private int Oob;
    private int Orc;
    private int Demor;
    private int DemiElder;
    private int Elder;



    public Character( String name, int age, int HP, int AP, int SP, int MP, int Human, int Elf, int Oob, int Orc, int Demor, int DemiElder, int Elder){

        this.name = name;
        this.age = age;
        this.HP = HP;
        this.AP = AP;
        this.SP = SP;
        this.MP = MP;
        this.Human = Human;
        this.Elf = Elf;
        this.Oob = Oob;
        this.Orc = Orc;
        this.Demor = Demor;
        this.DemiElder = DemiElder;
        this.Elder = Elder;

    }



    public String getName(){
        return name;

    }

    public int getAge(){
        return age;
    }

    public int getHP(){
        return HP;
    }
    public int getSP(){
        return SP;
    }
    public int getAP(){
        return AP;
    }
    public int getMP(){
        return MP;

    }
    public int getHuman(){
        return Human;
    }
    public int getElf(){
        return Elf;
    }
    public int getOrc(){
        return Orc;
    }
    public int getOob(){
        return Oob;
    }
    public int getDemor(){
        return Demor;
    }
    public int getDemiElder(){
        return DemiElder;
    }
    public int getElder(){
        return Elder;
    }



    public static boolean isSpotted() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'isSpotted'");
    }



    public static boolean attacksNPC() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'attacksNPC'");
    }

    //     public static void Human(){
    //     int HP = 100;
    //     int AP = 33;
    //     int SP = 34;
    //     int MP = 9;
    // }

//     public static void Oob(){
//         int HP = 50;
//         int AP = 12;
//         int SP = 43;
//         int MP = 100;
//     }

//     public static void Elf(){
//         int HP = 100;
//         int AP = 23;
//         int SP = 34;
//         int MP = 66;

//     }

//     public static void Orc(){
//         int HP = 200;
//         int AP = 63;
//         int SP = 44;
//         int MP = 4;
//     }

//     public static void Demor(){
//         int HP = 900;
//         int AP = 900;
//         int SP = 900;
//         int MP = 900;
//     }

//     public static void DemiElder(){
//         int HP = 500;
//         int AP = 89;
//         int SP = 74;
//         int MP = 432;
//     }
// public static void Elder(){
//     int HP = 900;
//     int AP = 900;
//     int SP = 900;
//     int MP = 900;
// }
    }




