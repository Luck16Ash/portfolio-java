import java.util.*;
public class Main {
    static final int[][] FIXO={{5,3,0,0,7,0,0,0,0},{6,0,0,1,9,5,0,0,0},{0,9,8,0,0,0,0,6,0},{8,0,0,0,6,0,0,0,3},{4,0,0,8,0,3,0,0,1},{7,0,0,0,2,0,0,0,6},{0,6,0,0,0,0,2,8,0},{0,0,0,4,1,9,0,0,5},{0,0,0,0,8,0,0,7,9}};
    static int[][] g=new int[9][9];static boolean[][] fix=new boolean[9][9];static Scanner sc=new Scanner(System.in);
    public static void main(String[] args){for(int r=0;r<9;r++)for(int c=0;c<9;c++){g[r][c]=FIXO[r][c];fix[r][c]=g[r][c]!=0;}
        while(true){System.out.println("\n1-Iniciar/mostrar 2-Colocar 3-Remover 4-Verificar 5-Status 6-Limpar 7-Finalizar 0-Sair");int op=read("Opção: ");switch(op){
            case 1->mostrar();case 2->{int r=read("Linha (1-9): ")-1,c=read("Coluna (1-9): ")-1,n=read("Número: ");if(validPos(r,c)&&n>=1&&n<=9&&g[r][c]==0&&valido(r,c,n))g[r][c]=n;else System.out.println("Posição/valor inválido ou conflitante.");}
            case 3->{int r=read("Linha: ")-1,c=read("Coluna: ")-1;if(validPos(r,c)&&!fix[r][c])g[r][c]=0;else System.out.println("Posição fixa ou inválida.");}
            case 4->mostrar();case 5->status();case 6->{for(int r=0;r<9;r++)for(int c=0;c<9;c++)if(!fix[r][c])g[r][c]=0;}
            case 7->{if(completo()&&!temErro()){System.out.println("Sudoku concluído!");return;}System.out.println("Ainda há espaços vazios ou conflitos.");}
            case 0->{return;}default->System.out.println("Opção inválida.");
        }}
    }
    static int read(String p){System.out.print(p);return Integer.parseInt(sc.nextLine());}
    static boolean validPos(int r,int c){return r>=0&&r<9&&c>=0&&c<9;}
    static boolean valido(int r,int c,int n){for(int i=0;i<9;i++)if(g[r][i]==n||g[i][c]==n)return false;int br=r/3*3,bc=c/3*3;for(int i=br;i<br+3;i++)for(int j=bc;j<bc+3;j++)if(g[i][j]==n)return false;return true;}
    static boolean completo(){for(int[] row:g)for(int n:row)if(n==0)return false;return true;}
    static boolean temErro(){for(int r=0;r<9;r++)for(int c=0;c<9;c++){int n=g[r][c];if(n!=0){g[r][c]=0;boolean ok=valido(r,c,n);g[r][c]=n;if(!ok)return true;}}return false;}
    static void status(){System.out.println("Status: "+(completo()?"Completo":"Incompleto")+" | Erros: "+(temErro()?"sim":"não"));}
    static void mostrar(){for(int r=0;r<9;r++){for(int c=0;c<9;c++)System.out.print((g[r][c]==0?".":g[r][c])+" ");System.out.println();}}
}
