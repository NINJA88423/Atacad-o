package model;




public class ProdutoVenda {

    
    private int id;
    private int id_produto;
    private int id_venda;
    private boolean preco_por_medida;
    private float quantidade;
    private float desconto;
    private float subtotal;

    
    public ProdutoVenda(){}

    public ProdutoVenda(
        int id,
        int id_produto,
        int id_venda,
        boolean preco_por_medida,
        float quantidade,
        float desconto,
        float subtotal
    ){
        this.id = id;
        this.id_produto = id_produto;
        this.id_venda = id_venda;
        this.preco_por_medida = preco_por_medida;
        this.quantidade = quantidade;
        this.desconto = desconto;
        this.subtotal = subtotal;
    }

    
    public void setId(int id){this.id = id;}
    public void setIdProduto(int id_produto){this.id_produto = id_produto;}
    public void setIdVenda(int id_venda){this.id_venda = id_venda;}
    public void setPrecoPorMedida(boolean preco_por_medida){this.preco_por_medida = preco_por_medida;}
    public void setQuantidade(float quantidade){this.quantidade = quantidade;}
    public void setDesconto(float desconto){this.desconto = desconto;}
    public void setSubtotal(float subtotal){this.subtotal = subtotal;}

    
    public int getId(){return id;}
    public int getIdProduto(){return id_produto;}
    public int getIdVenda(){return id_venda;}
    public boolean getPrecoPorMedida(){return preco_por_medida;}
    public float getQuantidade(){return quantidade;}
    public float getDesconto(){return desconto;}
    public float getSubtotal(){return subtotal;}

    
    public void PrintlnObject() {
        String QUANTIDADE;
        if (preco_por_medida) {QUANTIDADE = "QUANTIDADE:";} else {QUANTIDADE = "PESO:";}
        System.out.println("\n"+
                "\n----- PRODUTO VENDA --------------------------------------------------------------------------------" +
                "\nID:          " + id +
                "\nID PRODUTO:  " + id_produto +
                "\nID VENDA:    " + id_venda +
                "\n" + QUANTIDADE + "  " + quantidade +
                "\nDESCONTO:    " + desconto +
                "\nSUBTOTAL:    " + subtotal +
                "\n----------------------------------------------------------------------------------------------------\n"
        );
    }

    public void PrintlnObject(String titulo) {
        String ObjectTitulo = "----- " + titulo + " ";
        int charactersCount = 100 - ObjectTitulo.length();
        for (int n = charactersCount; charactersCount > 0; charactersCount--) {ObjectTitulo += "-";}
        String QUANTIDADE;
        if (preco_por_medida) {QUANTIDADE = "QUANTIDADE:";} else {QUANTIDADE = "PESO:";}
        System.out.println("\n"+
                "\n" + ObjectTitulo +
                "\nID:          " + id +
                "\nID PRODUTO:  " + id_produto +
                "\nID VENDA:    " + id_venda +
                "\n" + QUANTIDADE + "  " + quantidade +
                "\nDESCONTO:    " + desconto +
                "\nSUBTOTAL:    " + subtotal +
                "\n----------------------------------------------------------------------------------------------------\n"
        );
    }
    
    
}