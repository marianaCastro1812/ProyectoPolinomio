
package proyectopolinomio;

import javax.swing.JOptionPane;
import static proyectopolinomio.ProyectoPolinomio.crearPoli;
import static proyectopolinomio.ProyectoPolinomio.vectorFinal;

/**
 *
 * @author Mariana Castro y Miguel Mejia 
 */
public class Forma2 {
        private int Du,VPF2[];

    //Metodos
        
    
    //Constructor
    public Forma2(int Terminos) {
        Du = Terminos * 2;
        this.VPF2 = new int[Du+1];
        VPF2[0]= Terminos;
        
    }
    public void menu(){
        int opc=0;
     do {
            
            opc = Integer.parseInt(JOptionPane.showInputDialog(" Menu Forma 2\n"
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
                    this.VPF2=InsertarTermino(this.VPF2, c, e);
                    

                    break;

                case 2:
                    int exp = Integer.parseInt(JOptionPane.showInputDialog("Ingrese Exponente a Eliminar"));
                    this.EliminarTermino(exp);
                    this.VPF2 = this.Ajustar(this.VPF2);

                    break;

                case 3:
                    this.MostrarForma(VPF2);

                    break;

                case 4:
                    this.MostrarPolinomio(VPF2);
                    break;
                    

               case 5:
                    int x = Integer.parseInt(JOptionPane.showInputDialog("Ingrese Numero a Evaluar"));
                    JOptionPane.showMessageDialog(null,this.EvaluarPolinimio(x));
               

                    break;
                case 6:
                    int datos[] = vectorFinal(crearPoli());
                    Forma2 ob = new Forma2(datos.length/2);
                    ob.llenarPoli(datos);
                    this.SumarPolinomio(ob);
                  

                    break;
                case 7:
                    int datos2[] = vectorFinal(crearPoli());
                    Forma2 ob2 = new Forma2(datos2.length/2);
                    ob2.llenarPoli(datos2);
                    this.MultiplicarPolinomio(ob2);
            

                    break;

                case 0:

                    break;

                default:
                    System.out.println("Esta opcion es invalida");
            }
        } while (opc!=0);
    }

    public int getDu() {
        return Du;
    }

    public void setDu(int Du) {
        this.Du = Du;
    }
    public int[] getVPF2() {

        return VPF2;
    }

    
    public int getVPF2p(int i) {
        return VPF2[i];
    }

    public void setVPF2p(int d, int i) {
         VPF2 [i]= d;
    }
    public int[] MultiplicarFormas( Forma1 m1,Forma3 m3){
        
        int resultado[] = new int[1];
        resultado[0]=0;
        
        
        
        
        for (int i = 1; i <m1.getVPF1().length; i++) {
          int exp =m1.getVPF1p(0) - (i - 1);
          if(m1.getVPF1p(i) != 0){
          Nodo p = m3.getPunta();
            while(p!=null){
                
                int c= m1.getVPF1p(i)*p.getCoe();
                int e= exp + p.getExp();
                resultado=InsertarTermino(resultado, c, e);
               
                p=p.getLiga();
                
            }
          }

            
            
        }
        this.VPF2=resultado;
        this.Du=resultado[0]*2;
        
        return VPF2;
    }
    
    public int EvaluarPolinimio(int x){
        int resultado=0;
        for (int i = 1; i < this.VPF2.length; i+=2) {
            resultado=resultado+(int)(VPF2[i] * Math.pow(x, VPF2[i+1]));
            
        }
        
        return resultado;
    }
    public void EliminarTermino(int e){
        if (e>this.VPF2[2]) {
            JOptionPane.showMessageDialog(null,"No existe ese Exponente");
            
        }
        for (int i = 2; i < this.VPF2.length; i+=2) {
            if (this.VPF2[i]==e){
                this.VPF2[i]=0;
                this.VPF2[i-1]=0;
            } 
            
        }
       
        
    }
    public int[] InsertarTermino(int[] VPF2, int c, int e){
        if(VPF2[0] == 0){

        int nuevo[] = new int[3];
        nuevo[0] = 1;
        nuevo[1] = c;
        nuevo[2] = e;

        return nuevo;
    }
        for (int i = 1; i < VPF2.length-1; i+=2) {
            if (VPF2[i+1]== e) {
                VPF2[i]=VPF2[i]+c;
                return VPF2;
                
            }
            
        }
        int nuevo[]= new int[VPF2.length+2];
        for (int i = 0; i < VPF2.length; i++) {
            nuevo[i]=VPF2[i];
            
        }
        int pos=VPF2.length;
        nuevo[pos]=c;
        nuevo[pos+1]=e;
        nuevo[0]=VPF2[0]+1;
        
        return nuevo;
     
    }
    public int[] MultiplicarPolinomio(Forma2 ob2){
        int resultado[] = new int[1];
        resultado[0]=0;
      
        
        for (int i = 1; i < this.Du; i+=2) {
            for (int j = 1; j<ob2.Du; j+=2) {
                int c=this.VPF2[i]*ob2.VPF2[j];
                int e=this.VPF2[i+1]+ob2.VPF2[j+1];
                resultado=InsertarTermino(resultado, c, e);
           
            }
         
            
        }
        
        
        this.VPF2=resultado;
        this.Du=resultado[0]*2;
        return resultado;
    }
    public int[] Ajustar(int[] VPF2){
        int cont=0;
        for (int i = 1; i < VPF2.length; i+=2) {
            if (VPF2[i]!=0){
                cont++;
            }
            
        }
        int nuevo[]= new int[(cont*2) + 1];
            nuevo[0]=cont;
            int k =1;
        for (int i = 1; i < VPF2.length; i+=2) {
            if( VPF2[i]!=0){
            nuevo[k]=VPF2[i];
            nuevo[k+1]=VPF2[i+1];
            k+=2;
                    
                    }
        }
        return nuevo;   
    }
    public void SumarPolinomio(Forma2 ob){
        int resultado[]= new int[1 + 2*(this.VPF2[0]+ob.VPF2[0])];
        int i=1;
        int j=1;
        int k=1;
        int cont=0;
      
             while(i <= this.Du && j <= ob.Du){

        int c1 = VPF2[i];
        int e1 = VPF2[i+1];

        int c2 = ob.VPF2[j];
        int e2 = ob.VPF2[j+1];

        if(e1 == e2){

            resultado[k] = c1 + c2;
            resultado[k+1] = e1;

            i += 2;
            j += 2;

        } else if(e1 > e2){

            resultado[k] = c1;
            resultado[k+1] = e1;

            i += 2;

        } else{

            resultado[k] = c2;
            resultado[k+1] = e2;

            j += 2;

        }

        k += 2;
        cont++;
    }

    resultado[0] = cont;
    this.VPF2=Ajustar(resultado);
    this.Du=cont*2;
    MostrarPolinomio(VPF2);

        }
        
    
    public void MostrarPolinomio(int[] VPF2) {
        System.out.println("\n");
        String poli = "";
        for (int i = 1; i < VPF2.length; i+=2) {
            if (VPF2[i] != 0) {

                if (i != 1 && VPF2[i] > 0) {
                    poli = poli + "+";

                }
                if (VPF2[i+1] > 1) {
                    poli = poli + VPF2[i] + "x^" + VPF2[i+1] ;

                } else {
                    if (VPF2[i+1] == 1) {
                        poli = poli + VPF2[i] + "x";

                    } else {
                        poli = poli + VPF2[i];
                    }
                }

            }

        }
        JOptionPane.showMessageDialog(null, poli);

    }

    public void MostrarForma(int[] VPF2) {
        System.out.println("\n");
        String poli = "";
        for (int i = 0; i < VPF2.length; i++) {

            poli += "|" + VPF2[i] + "|";
        }
        JOptionPane.showMessageDialog(null, poli);

    }

    
    public void llenarPoli( int[] datos){
        int j=0;
        for (int i = 1; i < this.VPF2.length; i++) {
            this.VPF2[i]=datos[j];
            j++;
            
        }
    

    
    
    }

}
