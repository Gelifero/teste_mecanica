public class Canguru extends Mamifero {
    
    public Canguru(double peso, int idade, int membros, String corPelo) {
        super(peso, idade, membros, corPelo);
    }
    
    public void usarBolsa()
    {
        System.out.println("O canguru ta usando sua bolsa");
    }
    
    public void locomover()
    {
        System.out.println("O canguru está pulando");
    }
    
}
