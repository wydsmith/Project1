public class Faction extends NPC {

private String Assassin_Assocation;




public Faction(String name, int age, int HP, int AP, int SP, int MP, String friendly, String enemy, String neutral, int Human, int Oob, int Elf, int Orc, int Demor, int DemiElder, int Elder, int Skeletons, int Dragons, int villager_boy, int villager_girl, int villager_Man, int villager_Woman, int king, int queen, String Assassin_Assocation){
super(name, age, HP, AP, SP, MP, friendly, enemy, neutral, Human, Oob, Elf, Orc, Demor, DemiElder, Elder, Skeletons, Dragons, villager_boy, villager_girl, villager_Man, villager_Woman, king, queen);
this.Assassin_Assocation = Assassin_Assocation;
}
public String getAssassin_Assocation() {
    return Assassin_Assocation;
}


public void setAssassin_Assocation(String assassin_Assocation) {
    Assassin_Assocation = assassin_Assocation;
}


}