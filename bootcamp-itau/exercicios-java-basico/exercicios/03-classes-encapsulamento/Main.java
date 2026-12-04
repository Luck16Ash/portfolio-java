import java.util.Scanner;

public class Main {
    static Scanner sc=new Scanner(System.in);
    public static void main(String[] args) {
        while(true){
            System.out.println("\n1-Conta bancária  2-Carro  3-Banho pet  0-Sair");
            int op=num("Opção: "); if(op==0) return;
            if(op==1) conta(); else if(op==2) carro(); else if(op==3) pet(); else System.out.println("Inválido.");
        }
    }
    static void conta(){
        double saldo=numD("Depósito inicial: "), limite=saldo<=500?50:saldo*.5, usado=0;
        while(true){
            System.out.println("1-Saldo 2-Limite 3-Depositar 4-Sacar 5-Pagar boleto 6-Usa cheque? 0-Voltar");
            int o=num("Opção: "); if(o==0)return;
            switch(o){
                case 1 -> System.out.printf("Saldo: R$ %.2f%n",saldo-usado);
                case 2 -> System.out.printf("Limite disponível: R$ %.2f%n",limite-usado);
                case 3 -> {double v=numD("Valor: ");if(v>0){if(usado>0){double taxa=usado*.2; saldo+=v; double quitado=Math.min(saldo,taxa+usado); saldo-=quitado; usado=Math.max(0,usado-(quitado-taxa));}else saldo+=v;}}
                case 4,5 -> {double v=numD("Valor: ");if(v>0 && v<=saldo+limite-usado){double deSaldo=Math.min(saldo,v);saldo-=deSaldo;usado+=v-deSaldo;}else System.out.println("Saldo/limite insuficiente.");}
                case 6 -> System.out.println(usado>0?"Está usando cheque especial.":"Não está usando cheque especial.");
            }
        }
    }
    static void carro(){
        boolean ligado=false; int marcha=0,vel=0;
        while(true){
            System.out.printf("%nCarro: %s | marcha %d | %d km/h%n1-Ligar 2-Desligar 3-Acelerar 4-Reduzir 5-Esquerda 6-Direita 7-Trocar marcha 8-Ver estado 0-Voltar%n",ligado?"ligado":"desligado",marcha,vel);
            int o=num("Opção: ");if(o==0)return;
            switch(o){
                case 1 -> {if(!ligado){ligado=true;System.out.println("Ligado.");}}
                case 2 -> {if(ligado&&marcha==0&&vel==0){ligado=false;System.out.println("Desligado.");}else System.out.println("Para desligar, pare e coloque em ponto morto.");}
                case 3 -> {int max=marcha*20;if(ligado&&marcha>0&&vel<max&&vel<120)vel++;else System.out.println("Não é possível acelerar nesta condição/marcha.");}
                case 4 -> {if(ligado&&vel>0)vel--;else System.out.println("Não é possível reduzir.");}
                case 5,6 -> System.out.println(ligado&&vel>=1&&vel<=40?(o==5?"Virando à esquerda.":"Virando à direita."):"Velocidade inadequada para virar.");
                case 7 -> {if(ligado){int nova=num("Nova marcha (0 a 6): ");if(nova>=0&&nova<=6&&Math.abs(nova-marcha)==1&&vel>=Math.max(0,nova*20-19)&&vel<=nova*20){marcha=nova;}else System.out.println("Troca inválida: não pule marchas e respeite a faixa de velocidade.");}}
                case 8 -> System.out.printf("Ligado=%s, marcha=%d, velocidade=%d%n",ligado,marcha,vel);
            }
        }
    }
    static void pet(){
        int agua=0,shampoo=0;boolean temPet=false,limpo=true;
        while(true){
            System.out.printf("%nÁgua %d/30L | Shampoo %d/10L | Pet=%s | Limpo=%s%n1-Colocar pet 2-Dar banho 3-Retirar pet 4-Abastecer água 5-Abastecer shampoo 6-Limpar máquina 0-Voltar%n",agua,shampoo,temPet,limpo);
            int o=num("Opção: ");if(o==0)return;
            switch(o){
                case 1 -> {if(!temPet&&limpo){temPet=true;limpo=false;}else System.out.println("Máquina ocupada ou precisa ser limpa.");}
                case 2 -> {if(temPet&&agua>=10&&shampoo>=2){agua-=10;shampoo-=2;limpo=true;System.out.println("Banho concluído.");}else System.out.println("Pet ausente ou insumos insuficientes.");}
                case 3 -> {if(temPet){temPet=false;if(!limpo)System.out.println("A máquina precisará ser limpa.");}}
                case 4 -> {if(agua+2<=30)agua+=2;else System.out.println("Capacidade máxima excedida.");}
                case 5 -> {if(shampoo+2<=10)shampoo+=2;else System.out.println("Capacidade máxima excedida.");}
                case 6 -> {if(!temPet&&agua>=3&&shampoo>=1){agua-=3;shampoo-=1;limpo=true;}else System.out.println("Retire o pet e verifique os insumos.");}
            }
        }
    }
    static int num(String p){System.out.print(p);return Integer.parseInt(sc.nextLine());}
    static double numD(String p){System.out.print(p);return Double.parseDouble(sc.nextLine().replace(',','.'));}
}
