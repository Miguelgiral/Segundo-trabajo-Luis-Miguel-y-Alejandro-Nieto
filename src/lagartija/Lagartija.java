package lagartija;

public class Lagartija {

    public static void main(String[] args) {
        Lagartija1 l1 = new Lagartija1(0, true);
        
        MoscasAzules moscaAzul = new MoscasAzules(1);
        MoscasVerdes moscaVerde = new MoscasVerdes(2);
        Donas dona = new Donas(-3);
        
        System.out.println("La lagartija esta viva: " + l1.getviva());
        System.out.println("Estomago inicial: " + l1.getestomago());


        l1.comer(moscaAzul);
        System.out.println("Despues de comer mosca azul, estomago: " + l1.getestomago());


        l1.comer(moscaVerde);
        System.out.println("Despues de comer mosca verde, estomago: " + l1.getestomago());


        l1.comer(dona);
        System.out.println("Despues de comer dona, estomago: " + l1.getestomago());
        System.out.println("La lagartija esta viva: " + l1.getviva());

        System.out.println("La lagartija esta llena: " + l1.getllena());
    }
}