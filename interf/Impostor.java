package modul5.interf;
public class Impostor implements IImpostor, ICrew {
    private final String name;

    public Impostor(String name) {
        this.name = name;
    }

    @Override
    public void kill(Crew crew) {
        crew.setAlive(false);
        System.out.println(crew.getName() + " has been killed!");
            if (crew instanceof Crew) {
        ((Crew) crew).setAlive(false);
    }
    }


    @Override
    public void doWork() {
        System.out.println("Impostor " + this.name + " is doing work.");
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
}
