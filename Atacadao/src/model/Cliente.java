package model;




public class Cliente {

    
    private int id;
    private String nome;
    private String cpf;
    private String telefone;

    
    public Cliente(){}

    public Cliente(
        int id,
        String nome,
        String cpf,
        String telefone
    ){
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
    }
    

    public void setId(int id){this.id = id;}
    public void setNome(String nome){this.nome = nome;}
    public void setCpf(String cpf){this.cpf = cpf;}
    public void setTelefone(String telefone){this.telefone = telefone;}

    
    public int getId(){return id;}
    public String getNome(){return nome;}
    public String getCpf(){return cpf;}
    public String getTelefone(){return telefone;}

    
    public void PrintlnObject() {
        System.out.println("\n"+
                "\n----- CLIENTE --------------------------------------------------------------------------------------" +
                "\nID:          " + id +
                "\nNOME:        " + nome +
                "\nCPF:         " + cpf +
                "\nTELEFONE:    " + telefone +
                "\n----------------------------------------------------------------------------------------------------\n"
        );
    }

    public void PrintlnObject(String titulo) {
        String ObjectTitulo = "----- " + titulo + " ";
        int charactersCount = 100 - ObjectTitulo.length();
        for (int n = charactersCount; charactersCount > 0; charactersCount--) {ObjectTitulo += "-";}

        System.out.println("\n"+
                "\n" + ObjectTitulo +
                "\nID:          " + id +
                "\nNOME:        " + nome +
                "\nCPF:         " + cpf +
                "\nTELEFONE:    " + telefone +
                "\n----------------------------------------------------------------------------------------------------\n"
        );
    }
    
    
}