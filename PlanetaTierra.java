package program;

public class PlanetaTierra {
    public static void main(String[] args) {
        Planeta p1 = new Planeta();
        System.out.println(p1.getNombre());

        Tierra t1 = new Tierra();
        System.out.println(t1.getPoblacion());

        Luna l1 = new Luna();
        l1.reflejarLuz();
    }
}

class Planeta {
    private String nombre; private double masa; private double radio; 
    private double distancia; private boolean atmosfera;
    public Planeta(){nombre="PlanetaX"; masa=5.9; radio=6000; distancia=100; atmosfera=true;}
    public String getNombre(){return nombre;} public void setNombre(String n){nombre=n;}
    public double getMasa(){return masa;} public void setMasa(double m){masa=m;}
    public double getRadio(){return radio;} public void setRadio(double r){radio=r;}
    public double getDistancia(){return distancia;} public void setDistancia(double d){distancia=d;}
    public boolean isAtmosfera(){return atmosfera;} public void setAtmosfera(boolean a){atmosfera=a;}
    public void orbitar(){System.out.println(nombre+" orbita...");}
    public void rotar(){System.out.println(nombre+" rota...");}
    public void girarSol(){System.out.println(nombre+" gira al sol...");}
    public void colisionar(){System.out.println(nombre+" colisiona...");}
    public void mostrar(){System.out.println(nombre+" "+masa);}
}

class Tierra {
    private long poblacion; private int continentes; private int oceanos; 
    private boolean vida; private String satelite;
    public Tierra(){poblacion=8000000000L; continentes=7; oceanos=5; vida=true; satelite="Luna";}
    public long getPoblacion(){return poblacion;} public void setPoblacion(long p){poblacion=p;}
    public int getContinentes(){return continentes;} public void setContinentes(int c){continentes=c;}
    public int getOceanos(){return oceanos;} public void setOceanos(int o){oceanos=o;}
    public boolean isVida(){return vida;} public void setVida(boolean v){vida=v;}
    public String getSatelite(){return satelite;} public void setSatelite(String s){satelite=s;}
    public void girar(){System.out.println("Tierra gira");}
    public void orbitar(){System.out.println("Tierra orbita");}
    public void soportar(){System.out.println("Tierra soporta vida");}
    public void mostrarPoblacion(){System.out.println("Población: "+poblacion);}
    public void mostrar(){System.out.println("Continentes: "+continentes);}
}

class Luna {
    private String nombre; private double radio; private double distancia; 
    private boolean agua; private String fase;
    public Luna(){nombre="Luna"; radio=1737; distancia=384400; agua=false; fase="Llena";}
    public String getNombre(){return nombre;} public void setNombre(String n){nombre=n;}
    public double getRadio(){return radio;} public void setRadio(double r){radio=r;}
    public double getDistancia(){return distancia;} public void setDistancia(double d){distancia=d;}
    public boolean isAgua(){return agua;} public void setAgua(boolean a){agua=a;}
    public String getFase(){return fase;} public void setFase(String f){fase=f;}
    public void orbitar(){System.out.println(nombre+" orbita");}
    public void reflejarLuz(){System.out.println(nombre+" refleja luz");}
    public void mareas(){System.out.println(nombre+" genera mareas");}
    public void cambiarFase(){System.out.println(nombre+" cambia fase");}
    public void mostrar(){System.out.println(nombre+" "+fase);}
}