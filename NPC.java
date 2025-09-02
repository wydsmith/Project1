public class NPC extends Character{
    private String friendly;
    private String enemy;
    private String neutral;
    private int Skeletons;
    private int Dragons;
    private int villager_Man;
    private int villager_Woman;
    private int villager_boy;
    private int villager_girl;
    private int queen;
    private int king;


    public NPC( String name, int age, int HP, int AP, int SP, int MP, String friendly, String enemy, String neutral, int Human, int Oob, int Elf, int Orc, int Demor, int DemiElder, int Elder, int Skeletons, int Dragons, int villager_boy, int villager_girl, int villager_Man, int villager_Woman, int king, int queen){
        super(name, age, HP, AP, SP, MP, Human, Oob, Elf, Orc, Demor, DemiElder, Elder);
        this.friendly = friendly;
        this.enemy = enemy;
        this.neutral = neutral;
        this.Dragons = Dragons;
        this.Skeletons = Skeletons;
        this.villager_Man = villager_Man;
        this.villager_Woman = villager_Woman;
        this.villager_boy = villager_boy;
        this.queen = queen;
        this.king = king;
    }

    public void enemy(){
        if (Character.isSpotted()){
            System.out.println(name + "Has Been Spotted!");
            System.out.println();
        }
    }

    public void friendly(){
        if (Character.attacksNPC()){
            System.out.println("A Friendly has Fled!");
        }
    }

    public void neutral(){
        if (Character.attacksNPC()){
            System.out.println("You have Provoked a Neutral!");
        }
        
    }
}





