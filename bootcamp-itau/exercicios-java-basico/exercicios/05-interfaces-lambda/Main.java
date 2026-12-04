import java.util.*;
public class Main {
    interface Canal { void enviar(String mensagem); }
    interface Tributavel { double imposto(double preco); }
    interface Area { double calcular(); }
    public static void main(String[] args) {
        System.out.println("=== Envio de marketing ===");
        List<Canal> canais=List.of(m->System.out.println("SMS: "+m),m->System.out.println("E-mail: "+m),m->System.out.println("Rede social: "+m),m->System.out.println("WhatsApp: "+m));
        canais.forEach(c->c.enviar("Conheça nossa novidade!"));
        System.out.println("\n=== Impostos ===");
        Map<String,Tributavel> taxas=Map.of("Alimentação",p->p*.01,"Saúde e bem-estar",p->p*.015,"Vestuário",p->p*.025,"Cultura",p->p*.04);
        taxas.forEach((tipo,regra)->System.out.printf("%s: imposto R$ %.2f%n",tipo,regra.imposto(100)));
        System.out.println("\n=== Áreas ===");
        List<Area> formas=List.of(()->5*5,()->4*6,()->Math.PI*3*3);
        formas.forEach(f->System.out.printf("Área: %.2f%n",f.calcular()));
    }
}
