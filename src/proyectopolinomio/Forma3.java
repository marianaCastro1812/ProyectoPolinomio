package proyectopolinomio;
import javax.swing.JOptionPane;
import proyectopolinomio.Nodo;
import proyectopolinomio.ProyectoPolinomio;

/**
 *
 * @Mariana y Miguel
 */
public class Forma3 {

    private Nodo Punta;

    public Forma3() {
        this.Punta = null;
    }

    public void menu() {

        int opc = 0;

        do {

            opc = Integer.parseInt(JOptionPane.showInputDialog(
                    " Menu Forma 3\n"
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

                    int coe = Integer.parseInt(
                            JOptionPane.showInputDialog("Ingrese Coeficiente"));

                    int exp = Integer.parseInt(
                            JOptionPane.showInputDialog("Ingrese Exponente"));

                    this.insertarOrdenado(coe, exp);

                    break;

                case 2:

                    int expEliminar = Integer.parseInt(
                            JOptionPane.showInputDialog("Ingrese exponente a eliminar"));

                    this.eliminarTermino(expEliminar);

                    break;

                case 3:

                    this.mostrarForma();

                    break;

                case 4:

                    this.mostrarPolinomio();

                    break;

                case 5:

                    this.evaluarPolinomio();

                    break;

                case 6:

                    this.sumarPolinomios();

                    break;

                case 7:

                    this.multiplicarPolinomios();

                    break;

                case 0:

                    break;

                default:

                    JOptionPane.showMessageDialog(null,
                            "Esta opcion es invalida");
            }

        } while (opc != 0);
    }

    public Nodo getPunta() {
        return Punta;
    }

    public void setPunta(Nodo Punta) {
        this.Punta = Punta;
    }

    public void insertarOrdenado(int coe, int exp){
        
        

    Nodo nuevo = new Nodo(coe,exp);
     if(Punta != null && Punta.getExp() == exp){
        Punta.setCoe(Punta.getCoe() + coe);
        return;
    }

    if(Punta == null || exp > Punta.getExp()){

        nuevo.setLiga(Punta);
        Punta = nuevo;
        return;
    }

    Nodo p = Punta;

    while(p.getLiga() != null && p.getLiga().getExp() > exp){
        p = p.getLiga();
    }
    if(p.getLiga() != null && p.getLiga().getExp() == exp){
        p.getLiga().setCoe(p.getLiga().getCoe() + coe);
        return;
    }

    nuevo.setLiga(p.getLiga());
    p.setLiga(nuevo);
}

    public void llenarPoli(int Vcf[]) {

    for (int i = 0; i < Vcf.length - 1; i += 2) {

        int coef = Vcf[i];
        int expo = Vcf[i + 1];

        insertarOrdenado(coef, expo);
    }
}

    public void mostrarForma() {

        Nodo p = Punta;

        String salida = "";

        while (p != null) {

            salida += "[" + p.getCoe() + "|" + p.getExp() + "] -> ";

            p = p.getLiga();

        }

        salida += "null";

        JOptionPane.showMessageDialog(null, salida);

    }

    public String mostrarPolinomio() {

        Nodo p = Punta;

        String poli = "";

        while (p != null) {

            int c = p.getCoe();
            int e = p.getExp();

            if (c > 0 && poli.length() > 0) {
                poli += "+";
            }
            if (e == 0) {
                poli += c;
            } else 
                if (e == 1) {
                poli += c + "x";

            } else {
                poli += c + "x^" + e;

            }

            p = p.getLiga();
        }

       // JOptionPane.showMessageDialog(null, poli);
        return poli;
                

    }

    public void evaluarPolinomio() {

        int x = Integer.parseInt( JOptionPane.showInputDialog("Ingrese valor de X"));
        Nodo p = Punta;
        int resultado = 0;

        while (p != null) {
            resultado += p.getCoe() * Math.pow(x, p.getExp());
            p = p.getLiga();

        }

        JOptionPane.showMessageDialog(null, mostrarPolinomio() + "\n Resultado = " + resultado);
    }

    public void eliminarTermino(int exp) {

        Nodo p = Punta;
        Nodo anterior = null;

        while (p != null && p.getExp() != exp) {

            anterior = p;
            p = p.getLiga();

        }
        if (p == null) {
            JOptionPane.showMessageDialog(null, "No existe ese termino");
            return;
        }

        if (anterior == null) {
            Punta = p.getLiga();
            
        } else {
            anterior.setLiga(p.getLiga());

        }

    }
    
    public void sumarPolinomios() {

    String Vs[] = ProyectoPolinomio.crearPoli();
    int Vcf[] = ProyectoPolinomio.vectorFinal(Vs);

    Forma3 poli2 = new Forma3();
    poli2.llenarPoli(Vcf);

    Nodo p1 = this.Punta;
    Nodo p2 = poli2.getPunta();

    Forma3 resultado = new Forma3();

    while (p1 != null && p2 != null) {

        if (p1.getExp() == p2.getExp()) {

            int coef = p1.getCoe() + p2.getCoe();

            if(coef != 0){
                resultado.insertarOrdenado(coef, p1.getExp());
            }

            p1 = p1.getLiga();
            p2 = p2.getLiga();

        } 
        else if (p1.getExp() > p2.getExp()) {

            resultado.insertarOrdenado(p1.getCoe(), p1.getExp());
            p1 = p1.getLiga();

        } 
        else {

            resultado.insertarOrdenado(p2.getCoe(), p2.getExp());
            p2 = p2.getLiga();
        }
    }

    while (p1 != null) {

        resultado.insertarOrdenado(p1.getCoe(), p1.getExp());
        p1 = p1.getLiga();
    }

    while (p2 != null) {

        resultado.insertarOrdenado(p2.getCoe(), p2.getExp());
        p2 = p2.getLiga();
    }

    Nodo p = resultado.getPunta();

    String poli = "";

    while (p != null) {

        int c = p.getCoe();
        int e = p.getExp();

        if (c > 0 && poli.length() > 0) {
            poli += "+";
        }

        if (e == 0) {
            poli += c;
        } 
        else if (e == 1) {
            poli += c + "x";
        } 
        else {
            poli += c + "x^" + e;
        }

        p = p.getLiga();
    }
    this.Punta = resultado.getPunta();
    
    JOptionPane.showMessageDialog(null,
            "\n" + poli);
}

    public void multiplicarPolinomios() {

    String Vs[] = ProyectoPolinomio.crearPoli();
    int Vcf[] = ProyectoPolinomio.vectorFinal(Vs);

    Forma3 poli2 = new Forma3();
    poli2.llenarPoli(Vcf);

    Forma3 resultado = new Forma3();

    Nodo p1 = this.Punta;

    while (p1 != null) {

        Nodo p2 = poli2.getPunta();

        while (p2 != null) {

            int coef = p1.getCoe() * p2.getCoe();
            int exp = p1.getExp() + p2.getExp();

            Nodo r = resultado.getPunta();
            boolean encontrado = false;

            while (r != null) {

                if (r.getExp() == exp) {

                    r.setCoe(r.getCoe() + coef);
                    encontrado = true;
                    break;
                }

                r = r.getLiga();
            }

            if (!encontrado) {

                resultado.insertarOrdenado(coef, exp);
            }

            p2 = p2.getLiga();
        }

        p1 = p1.getLiga();
    }
    this.Punta = resultado.getPunta();

    resultado.mostrarPolinomio();
}

}

