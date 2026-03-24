package proyectopolinomio;

import javax.swing.JOptionPane;
import static proyectopolinomio.ProyectoPolinomio.crearPoli;
import static proyectopolinomio.ProyectoPolinomio.vectorFinal;

/**
 *
 * @author Mariana Castro y Miguel Mejia
 */
public class Forma1 {

    private int Du, VPF1[];

    //Metodos
    //Constructor
    public Forma1(int Grado) {
        Du = Grado + 1;
        VPF1 = new int[Du + 1];
        VPF1[0] = Grado;
    }

    public void menu() {
        int opc = 0;
        do {

            opc = Integer.parseInt(JOptionPane.showInputDialog(" Menu Forma 1\n"
                    + "1. Insertar Termino\n"
                    + "2. Eliminar Termino\n"
                    + "3. Mostrar Forma\n"
                    + "4. Mostrar Polinomio\n"
                    + "5. Evaluar Polinomio\n"
                    + "6. Sumar dos Polinomios\n"
                    + "7. Multiplicar dos Polinomios\n"
                    + "0. Salir\n"
                    + "Ingrese una opcion"));

            switch (opc) {
                case 1:
                    int c = Integer.parseInt(JOptionPane.showInputDialog("Ingrese Coeficiente"));
                    int e = Integer.parseInt(JOptionPane.showInputDialog("Ingrese Exponente"));
                    this.Insertartermino(c, e);

                    break;

                case 2:
                    int exp = Integer.parseInt(JOptionPane.showInputDialog("Ingrese Exponente a Eliminar"));
                    this.EliminarTermino(exp);

                    
                    this.VPF1 = this.Ajustar(this.VPF1);
                    this.Du = this.VPF1[0] + 1;
                    

                    break;

                case 3:
                    this.MostrarForma(VPF1);

                    break;
                case 4:
                    this.MostrarPolinomio(VPF1);

                    break;
                case 5:
                    int x = Integer.parseInt(JOptionPane.showInputDialog("Ingrese Numero a Evaluar"));
                    JOptionPane.showMessageDialog(null,this.Evaluar(x));

                    break;

                case 6:
                    int datos[] = vectorFinal(crearPoli());
                    Forma1 ob = new Forma1(datos[1]);
                    ob.llenarPoli(datos);
                    this.SumarPoliminio(ob);
                    this.VPF1 = this.Ajustar(this.VPF1);

                    break;
                case 7:
                    int datos2[] = vectorFinal(crearPoli());
                    Forma1 ob2 = new Forma1(datos2[1]);
                    ob2.llenarPoli(datos2);
                    this.MultiplicarPoliminio(ob2);

                    break;

                case 0:

                    break;

                default:
                    System.out.println("Esta opcion es invalida");
            }
        } while (opc != 0);
    }

    public int getDu() {
        return Du;
    }

    public void setDu(int Du) {
        this.Du = Du;
    }

    public int[] getVPF1() {

        return VPF1;
    }

    public void setVPF1(int[] VPF1) {
        this.VPF1 = VPF1;
    }

    public int getVPF1p(int i) {
        return VPF1[i];
    }

    public void setVPF1p(int d, int i) {
        VPF1[i] = d;
    }
    public int Evaluar(int x){
        int resultado=0;
        for (int i = 1; i < this.VPF1.length; i++) {
           int exp=this.Du-i;
           resultado=resultado+(int)(VPF1[i] * Math.pow(x, exp));
           
        }
        return resultado;
    }

    public void EliminarTermino(int exp) {
        int grado = this.VPF1[0];
        int pos = (grado + 1) - exp;
        if (exp <= grado && exp >= 0) {

            this.VPF1[pos] = 0;

        }

    }
    

    public int[] Ajustar(int VPF1[]) {
        int cont = 0;
        for (int i = 1; i < this.VPF1.length; i++) {
            if (this.VPF1[i] == 0) {
                cont++;
            } else {
        break;
    }

        }
  
        int g = this.VPF1[0]  - cont;
        int nuevo[] = new int[g + 2];
        nuevo[0] = g;
        for (int i = 1; i < nuevo.length; i++) {
            nuevo[i] = VPF1[i+ cont];
        }
        return nuevo;
        

    }

    public void MostrarForma(int[] VPF1) {
//        System.out.println("\n");
        String poli = "";
        for (int i = 0; i < VPF1.length; i++) {

            poli += "|" + VPF1[i] + "|";
        }
        JOptionPane.showMessageDialog(null, poli);

    }

    public void MostrarPolinomio(int[] VPF1) {
//        System.out.println("\n");
        int du = VPF1[0] + 1;
        String poli = "";
        int exp;
        for (int i = 1; i < VPF1.length; i++) {
            exp = du - i;
            if (VPF1[i] != 0) {

                if (i != 1 && VPF1[i] > 0) {
                    poli = poli + "+";

                }
                if (exp > 1) {
                    poli = poli + VPF1[i] + "x^" + exp;

                } else {
                    if (exp == 1) {
                        poli = poli + VPF1[i] + "x";

                    } else {
                        poli = poli + VPF1[i];
                    }
                }

            }

        }
        JOptionPane.showMessageDialog(null, poli);

    }
    public int[] SumarFormas(Forma2 s2, Forma3 s3){
      int i=1;
      int k=1;
      int pos;
      Nodo p = s3.getPunta();
      while(i<s2.getVPF2().length && p!=null){
          
      
          if(s2.getVPF2p(i+1)==p.getExp()){
              pos=this.Du - s2.getVPF2p(i+1);
              this.VPF1[pos]=s2.getVPF2p(i)+p.getCoe();
              i+=2;
              p=p.getLiga();
             
              
          }else{
              if(s2.getVPF2p(i+1)>p.getExp()){
                  pos=this.Du - s2.getVPF2p(i+1);
                  this.VPF1[pos]=s2.getVPF2p(i);
                  i+=2;
                  
              }else{
                  pos=this.Du - p.getExp();
                  this.VPF1[pos]=p.getCoe();
                  p=p.getLiga();
                 
                  
              }
          }
          
      }
       while(i < s2.getVPF2().length){
        this.VPF1[k] = s2.getVPF2()[i];
        i += 2;
        k++;
    }

    while(p != null){
        this.VPF1[k] = p.getCoe();
        p = p.getLiga();
        k++;
    }
      MostrarPolinomio(VPF1);
      
        
        
        return VPF1;
    }
    public int[] SumarPoliminio(Forma1 ob) {
          int g;

    if (ob.VPF1[0] >= this.VPF1[0]) {
        g = ob.VPF1[0];
    } else {
        g = this.VPF1[0];
    }

    int resultado[] = new int[g + 2];
    resultado[0] = g;

    int i = 1;
    int j = 1;

    while (i < this.VPF1.length && j < ob.VPF1.length) {

        int exp1 = this.Du - i;
        int exp2 = ob.Du - j;

        if (exp1 == exp2) {

            resultado[(g + 1) - exp1] = this.VPF1[i] + ob.VPF1[j];
            i++;
            j++;

        } else if (exp1 > exp2) {

            resultado[(g + 1) - exp1] = this.VPF1[i];
            i++;

        } else {

            resultado[(g + 1) - exp2] = ob.VPF1[j];
            j++;

        }
    }

    while (i < this.VPF1.length) {

        int exp1 = this.Du - i;
        resultado[(g + 1) - exp1] = this.VPF1[i];
        i++;
    }

    while (j < ob.VPF1.length) {

        int exp2 = ob.Du - j;
        resultado[(g + 1) - exp2] = ob.VPF1[j];
        j++;
    }

    this.VPF1 = resultado;
    this.Du = resultado[0] + 1;

    MostrarPolinomio(VPF1);

    return resultado;
}

    

    public int[] MultiplicarPoliminio(Forma1 ob2) {
        int g = this.VPF1[0] + ob2.VPF1[0];

        int resultado[] = new int[g + 2];
        resultado[0] = g;
        int i = 1;

        while (i < this.VPF1.length) {
            int exp1 = this.Du - i;
            int j = 1;
            while (j < ob2.VPF1.length) {

                int exp2 = ob2.Du - j;
                int k = exp1 + exp2;
                resultado[(g + 1) - k] = (this.VPF1[i] * ob2.VPF1[j]) + resultado[(g + 1) - k];
                j++;
            }
            i++;

        }
        this.VPF1 = resultado;
    this.Du = resultado[0] + 1;
        MostrarPolinomio(VPF1);

        return resultado;
    }

    public int[] Insertartermino(int c, int e) {

        if (e > VPF1[0]) {

            int Duc = e + 1;

            int nuevo[] = new int[Duc + 1];
            nuevo[0] = e;
            nuevo[1] = c;
            int j = 1;
            int k = (nuevo[0] - 1);

            for (int i = 2; i < nuevo.length; i++) {
                int exp = Du - j;
                if (k == exp) {
                    nuevo[i] = VPF1[j];
                    j++;
                    k--;
                } else {
                    nuevo[i] = 0;
                    k--;
                }

            }
        this.VPF1 = nuevo;
        this.Du = nuevo[0] + 1;
        MostrarPolinomio(VPF1);

        } else {
            for (int i = 1; i < VPF1.length; i++) {
                int exp = Du - i;
                if (e == exp) {
                    VPF1[i] = VPF1[i] + c;
                }

            }
MostrarPolinomio(VPF1);
                    }
        return VPF1;
    }

    public void llenarPoli(int datos[]) {
        int k = VPF1[0];
        int i = 1;
        int j = 1;
        while (k >= 0 && i < VPF1.length) {

            if (j < datos.length && datos[j] == k) {
                VPF1[i] = datos[j - 1];
                j += 2;

            } else {
                VPF1[i] = 0;

            }

            k--;
            i++;

        }
//        System.out.println("\n");
//        for (i = 0; i < VPF1.length; i++) {
//
//            System.out.print("|" + VPF1[i] + "|");
//        }

    }
}
