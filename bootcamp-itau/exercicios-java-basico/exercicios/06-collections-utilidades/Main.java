import java.util.*;
import java.time.*;
import java.time.format.*;
import java.util.regex.*;
public class Main {
    static Scanner sc=new Scanner(System.in);
    public static void main(String[] args){
        System.out.println("1-Calculadora em lote 2-Formatador de telefone 3-Gerador JSON/XML/YAML");
        int op=Integer.parseInt(sc.nextLine());
        switch(op){case 1->calculadora();case 2->telefone();case 3->serializador();default->System.out.println("Opção inválida.");}
    }
    static void calculadora(){
        System.out.print("Informe números separados por vírgula: ");String[] p=sc.nextLine().split(",");
        List<Double> ns=new ArrayList<>();for(String x:p)ns.add(Double.parseDouble(x.trim()));
        System.out.print("Operação (+ ou -): ");String op=sc.nextLine().trim();
        double total=ns.get(0);for(int i=1;i<ns.size();i++)total=op.equals("+")?total+ns.get(i):total-ns.get(i);
        System.out.println("Resultado: "+total);
    }
    static void telefone(){
        System.out.print("Telefone: ");String entrada=sc.nextLine().trim();
        String dig=entrada.replaceAll("\\D","");
        if(!dig.matches("\\d{8}|\\d{9}|\\d{10}|\\d{11}")){System.out.println("Número inválido.");return;}
        String fmt;
        if(dig.length()==8)fmt=dig.substring(0,4)+"-"+dig.substring(4);
        else if(dig.length()==9)fmt=dig.substring(0,5)+"-"+dig.substring(5);
        else if(dig.length()==10)fmt="("+dig.substring(0,2)+")"+dig.substring(2,6)+"-"+dig.substring(6);
        else fmt="("+dig.substring(0,2)+")"+dig.substring(2,7)+"-"+dig.substring(7);
        String tipo=(dig.length()==8||dig.length()==10)?"Telefone fixo":"Celular";
        System.out.println(tipo+": "+fmt);
    }
    static void serializador(){
        Map<String,String> dados=new LinkedHashMap<>();
        System.out.println("Informe campos no formato NOME;VALOR;TIPO. Linha vazia encerra.");
        while(true){String l=sc.nextLine();if(l.isBlank())break;String[] p=l.split(";",3);if(p.length==3)dados.put(p[0],p[1]+" ("+p[2]+")");else System.out.println("Formato inválido.");}
        System.out.println("JSON:"); System.out.println("{"); int i=0; for (var e : dados.entrySet()) System.out.printf("  \"%s\": \"%s\"%s%n", e.getKey(), e.getValue(), ++i < dados.size() ? "," : ""); System.out.println("}");
        System.out.println("XML:"); System.out.println("<dados>"); dados.forEach((k,v) -> System.out.println("  <campo nome=\"" + k + "\">" + v + "</campo>")); System.out.println("</dados>");
        System.out.println("YAML:"); dados.forEach((k,v) -> System.out.println(k + ": \"" + v + "\""));
    }
}
