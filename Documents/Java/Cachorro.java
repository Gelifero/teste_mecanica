public class Cachorro extends Mamifero {
    
    public Cachorro(double peso, int idade, int membros, String corPelo) {
        super(peso, idade, membros, corPelo);
    }
    
    public void enterrarOsso()
    {
        System.out.println("O cachorro enterrou seu osso");
    }
    
    public void abanarRabo()
    {
        System.out.println("O cachorro abanou o rabo");
    }
}
