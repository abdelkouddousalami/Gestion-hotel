package domain;
import java.util.Scanner;
import java.util.UUID;

public class Hotel {
    Scanner input = new Scanner(System.in);
    private final UUID indentifier;
    private String name ;
    private String adress;
    private String note;
    private int nbrChembre;

    Hotel(UUID indentifier, String name, String adress, String note, int nbrChembre){
        this.indentifier = UUID.randomUUID();
        this.name = name;
        this.adress = adress;
        this.note = note;
        this.nbrChembre = nbrChembre;
    }
       public UUID getIdenttifier() {
        return indentifier;
    }

    public String getName() {
        return name;
    }

    public String getAdress() {
        return adress;
    }
    public String getNote(){
        return note;
    }

    public int getNbrChembere() {
        return nbrChembre;
    }

    
}
