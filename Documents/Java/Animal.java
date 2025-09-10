


public class Animal {
    private double peso;
    private int idade;
    private int membros;
    
    public Animal (double peso, int idade, int membros)
    {
        this.peso = peso;
        this.idade = idade;
        this.membros = membros;
    }
    
    public double getPeso()
    {
        return peso;
    }
    
    public void setPeso(double peso)
    {
        this.peso = peso;
    }
    
    public int getIdade()
    {
        return idade;
    }
    
    public void setIdade(int idade)
    {
        this.idade = idade;
    }
    
    public int getMembros()
    {
        return membros;
    }
    
    public void setMembros(int membros)
    {
        this.membros = membros;
    }
    
    public void locomover()
    {
        System.out.println("O animal esta se locomovendo...");
    }
    
    public void alimentar(int pesoComida, String tipoAnimal)
    {
        System.out.println("A/O " + tipoAnimal + "esta comendo " + pesoComida + "kg");
    }
    
    public void alimentar()
    {
        System.out.println("O animal esta se alimentando");
    }
    public void emitirSom()
    {
        System.out.println("O animal esta emitindo som...");
    }
}
