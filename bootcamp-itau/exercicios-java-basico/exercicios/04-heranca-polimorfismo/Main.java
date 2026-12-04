import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        ingresso(); usuarios(); relogios();
    }
    static void ingresso(){
        Scanner s=new Scanner(System.in);
        System.out.println("=== Ingressos ===");
        System.out.print("Filme: ");String filme=s.nextLine();
        double valor=lerD(s,"Valor base: ");
        System.out.print("Dublado? (s/n): ");boolean dub=s.nextLine().equalsIgnoreCase("s");
        System.out.printf("Inteira: R$ %.2f | Meia: R$ %.2f%n",new Ingresso(valor,filme,dub).valor(),new Meia(valor,filme,dub).valor());
        int pessoas=lerI(s,"Quantidade de pessoas na família: ");
        System.out.printf("Família: R$ %.2f%n",new Familia(valor,filme,dub,pessoas).valor());
    }
    static void usuarios(){
        System.out.println("\n=== Hierarquia de usuários ===");
        Usuario[] us={new Gerente("Ana","ana@email","123"),new Vendedor("Bia","bia@email","123"),new Atendente("Caio","caio@email","123")};
        for(Usuario u:us)System.out.println(u.getClass().getSimpleName()+" | "+u.nome+" | administrador="+u.admin);
    }
    static void relogios(){
        System.out.println("\n=== Relógios ===");
        Relogio br=new Brasileiro(18,30,5);Relogio us=new Americano(0,0,0);
        us.sincronizar(br);System.out.println("Brasil: "+br.formatar()+" | EUA: "+us.formatar());
    }
    static double lerD(Scanner s,String p){System.out.print(p);return Double.parseDouble(s.nextLine().replace(',','.'));}
    static int lerI(Scanner s,String p){System.out.print(p);return Integer.parseInt(s.nextLine());}
    static class Ingresso{double valor;String filme;boolean dublado;Ingresso(double v,String f,boolean d){valor=v;filme=f;dublado=d;}double valor(){return valor;}}
    static class Meia extends Ingresso{Meia(double v,String f,boolean d){super(v,f,d);}double valor(){return super.valor()/2;}}
    static class Familia extends Ingresso{int pessoas;Familia(double v,String f,boolean d,int p){super(v,f,d);pessoas=p;}double valor(){double t=valor*pessoas;return pessoas>3?t*.95:t;}}
    static class Usuario{String nome,email,senha;boolean admin;Usuario(String n,String e,String s,boolean a){nome=n;email=e;senha=s;admin=a;}}
    static class Gerente extends Usuario{Gerente(String n,String e,String s){super(n,e,s,true);}void gerarRelatorioFinanceiro(){}}
    static class Vendedor extends Usuario{int vendas;Vendedor(String n,String e,String s){super(n,e,s,false);}void realizarVenda(){vendas++;}}
    static class Atendente extends Usuario{double caixa;Atendente(String n,String e,String s){super(n,e,s,false);}void receberPagamento(double v){caixa+=v;}}
    static abstract class Relogio{int h,m,s;Relogio(int h,int m,int s){setHora(h);setMinuto(m);setSegundo(s);}void setHora(int v){if(v<0||v>23)throw new IllegalArgumentException("Hora inválida");h=v;}void setMinuto(int v){if(v<0||v>59)throw new IllegalArgumentException("Minuto inválido");m=v;}void setSegundo(int v){if(v<0||v>59)throw new IllegalArgumentException("Segundo inválido");s=v;}String formatar(){return "%02d:%02d:%02d".formatted(h,m,s);}abstract void sincronizar(Relogio outro);}
    static class Brasileiro extends Relogio{Brasileiro(int h,int m,int s){super(h,m,s);}void sincronizar(Relogio o){h=o.h;m=o.m;s=o.s;}}
    static class Americano extends Relogio{Americano(int h,int m,int s){super(h,m,s);}void sincronizar(Relogio o){h=o.h%12;if(h==0)h=12;m=o.m;s=o.s;}}
}
