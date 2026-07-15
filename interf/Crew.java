package modul5.interf;
public class Crew implements ICrew {
    private String name;
    private boolean isAlive = true ; 

    public Crew(String name) {
        this.name = name;
        this.isAlive = true;
    }

    public void setAlive(boolean alive) {
        this.isAlive = alive;
    }

    public boolean isAlive() {
        return this.isAlive;
    }

    @Override
    public void doWork() {
        System.out.println("Crew " + this.name + " is doing work.");
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public void kick() { 
        System.out.println(this.name + " has been kicked from the spaceship!");
    }
    //Maulana ILham Al Amin
    //255150407111099

    public void callMeeting() { 
        if (!this.isAlive) {
            System.out.println(this.name + " is dead and cannot call a meeting!");
            return;
        }
        System.out.print(this.name + " found a corpse ");
        System.out.print("and calls a meeting. ");
        System.out.println("Let's find the impostor!");
    }
}
