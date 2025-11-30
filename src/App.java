public class App {
    public static void main(String[] args) throws Exception {
        char[] simbolo = new char[9];
        simbolo[0] = 'a';
        simbolo[1] = 'x';
        simbolo[4] = '@';
        simbolo[6] = ' ';
        simbolo[7] = '+';
        simbolo[8] ='Q';
        
        for (int i=0;i<simbolo.length;i++){
            System.out.printf("""
                    Índice: %s
                    Valor: %s 
                    """, i,simbolo[i]);
        }
    }
}
