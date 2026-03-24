package proyectopolinomio;

import javax.swing.JOptionPane;

/**
 *
 * @author Mariana castro y Miguel Angel Mejia y Gepetto
 */
public class ProyectoPolinomio {

    public void main(String[] args) {            //8x^2-3x^5+2x-10

        int opc = 0;


        do {
            
            opc = Integer.parseInt(JOptionPane.showInputDialog(" Menu Principal\n"
                + "1. Forma 1\n"
                + "2. Forma 2\n"
                + "3. Forma 3\n"
                + "4. F1 = F2 + F3\n"
                + "5. F2 = F3 * F1 \n"
                + "0. Salir\n"
                + "Ingrese que Forma necesita"));
            
            switch (opc) {
                case 1:
                    int datos[]= vectorFinal(crearPoli());
                    Forma1 F1 = new Forma1(datos[1]);
                    F1.llenarPoli(datos);
                    F1.menu();
                    
                    break;

                case 2:
                    int datos2[]= vectorFinal(crearPoli());
                    Forma2 F2 = new Forma2(datos2.length/2);
                    F2.llenarPoli(datos2);
                    F2.menu();

                    break;

                case 3:
                    int datos3[]= vectorFinal(crearPoli());
                    Forma3 F3 = new Forma3();
                    F3.llenarPoli(datos3);
                    F3.menu();

                    break;

                case 4:
                    int dato[]= vectorFinal(crearPoli());
                    Forma3 s3 = new Forma3();
                    s3.llenarPoli(dato);
                    int dato2[]= vectorFinal(crearPoli());
                    Forma2 s2= new Forma2(dato2.length/2);
                    s2.llenarPoli(dato2);
                    Nodo p = s3.getPunta();
                    int exp3= p.getExp();
                    int exp2= s2.getVPF2p(2);
                    int g;
                    if  (exp2>exp3){
                        g=exp2;
                    }else{
                        g=exp3;
                    }
                     Forma1 s1 = new Forma1(g);
                     s1.SumarFormas(s2, s3);
                    

                    break;

                case 5:
                    
                    int datoa[]=vectorFinal(crearPoli());
                    Forma3 m3 = new Forma3();
                    m3.llenarPoli(datoa);
                    int datob[]=vectorFinal(crearPoli());
                    Forma1 m1= new Forma1(datob[1]);
                    m1.llenarPoli(datob);
                    
                    Nodo p1= m3.getPunta();
                    int cont=0;
                    
                    while(p1 != null){
                        p1=p1.getLiga();
                        cont++;
                    }
                    
                    
                    int cont2=0;
                    for (int i = 1; i < m1.getVPF1().length; i++) {
                        if(m1.getVPF1p(i)!=0){
                            cont2++;
                            
                        }
                    } 
                    
                    Forma2 m2= new Forma2 (cont * cont2);
                    m2.MultiplicarFormas(m1, m3);
                    
                    m2.MostrarPolinomio(m2.getVPF2());

                    break;
                    
                case 0:

                    break;

                default:
                    System.out.println("Esta opcion es invalida");
            }
        } while (opc!=0);
    }
    
    

    public static String[] crearPoli() {
        String Cadena = JOptionPane.showInputDialog("Ingrese el Polinomio");
        char Vc[] = Cadena.toCharArray();
        String Vs[] = new String[Vc.length], s = "";
        int j = 0;
//        for (int i = 0; i < Vc.length; i++) {
//           
//            System.out.print("|" + Vc[i] + "|");
//        }
//          System.out.println("\n");
        for (int i = 0; i < Vs.length; i++) {
            if ((Vc[i] == '-' && (s == "")) || Character.isDigit(Vc[i])) {

                s = s + Vc[i];
                if (i + 1 >= Vc.length && s != "") {
                    Vs[j] = s;
                    j++;
                    Vs[j] = Character.toString('0');
                    s = "";
                }
            } else {
                if ((Vc[i] == 'x' || Vc[i] == 'X') && (s != "")) {
                    if (Vc[i - 1] == '-') {
                        s = "-1";
                        Vs[j] = s;
                        j++;
                        s = "";

                    } else {
                        Vs[j] = s;
                        j++;
                        s = "";
                    }
                    if ((i + 1 >= Vc.length) || (Vc[i + 1] == '+' || Vc[i + 1] == '-')) {
                        Vs[j] = Character.toString('1');
                        j++;

                    }
                } else {
                    if ((Vc[i] == 'x' || Vc[i] == 'X') && ((s == "") || (s == "-"))) {
                        Vs[j] = Character.toString('1');
                        j++;
                        s = "";
                        if ((i + 1 >= Vc.length) || Vc[i + 1] != '^') {
                            Vs[j] = Character.toString('1');
                            j++;

                        }

                    }
                    if (Vc[i] == '^') {
                        Vs[j] = Character.toString(Vc[i + 1]);
                        j++;
                        i++;
                    } else {
                        if (((Vc[i] != 'x') && (s != "")) || ((i >= Vc.length))) {
                            Vs[j] = s;
                            j++;

                            Vs[j] = Character.toString('0');
                            j++;
                            s = "";
                            i--;
                        }
                    }

                }

            }

        }
   
//
//         System.out.println("\n");
//        for (int i = 0; i < Vc.length; i++) {
//
//           System.out.print("|" + Vs[i] + "|");
//        }

        return (Vs);
        
    }
    public static int[] vectorFinal(String Vs[]){
        int tam=NumeroTerminos(Vs);
        int Vcf[]= new int[tam];
        for (int i = 0; i < Vcf.length; i++) {
           
                Vcf[i]=Integer.parseInt(Vs[i]);
                
 
        }
        for (int i = 1; i<Vcf.length; i+=2) {
           for (int j = 1; j<Vcf.length-2; j+=2) {

        if ((Vcf[j]) < (Vcf[j + 2])) {  
            int tempc = Vcf[j-1];
            int tempe = Vcf[j];
            (Vcf [j-1]) = (Vcf[j+1]);
            (Vcf[j]) = (Vcf[j + 2]);
            (Vcf[j + 2]) = tempe;
            (Vcf[j + 1]) = tempc;
        }
    }
        
    }
        System.out.println("\n");
        for (int i = 0; i < Vcf.length; i++) {

           System.out.print("|" + Vcf[i] + "|");
        }
        System.out.println("\n");
        return Vcf;
    }
    public static int NumeroTerminos(String Vs[]){
        int cont = 0;
        for (int i = 0; i < Vs.length; i++) {

            if (Vs[i] != null ) {
                cont++;
                
            }
            
        }
        return cont;
    }
    

}
