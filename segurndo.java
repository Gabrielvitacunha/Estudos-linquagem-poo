
import java.util.Scanner;

public class segurndo {
    public static void main(String[] args) {
        final double  TAXA = 1.15;

        byte    qualidade  =  5;
        short   estoque    = 1200;
        int     codigo     =  100234;
        long    vendasTotal   =  9876543210l;
        float   pesokg      = 1.75f;
        Double  preco;
        char    categoria  = 'E';
        boolean  ativo      = true;

        System.out.println("digite o preco do produto");
        Scanner entrada = new  Scanner(System.in);
        preco = entrada.nextDouble();
        entrada.close();

        System.out.println("\n --produto cadastrdo --");
        System.out.println("codigo(int):" + codigo);
        System.out.println("estoque(short)" + estoque);
        System.out.println("vendas totals(long)" + vendasTotal);
        System.out.println("Qualidade (byte)" + qualidade);
        System.out.println("peso em kg" + pesokg);
        System.out.println("preço(double)  R$"  + preco);
        System.out.printf("Preço conm taxa (Double): R$ %.2f%n\n",(preco * TAXA));
        System.out.println("categoria(char)" + categoria);
        System.out.println("Ativo(boolem):" + ativo);
        
    }
}
