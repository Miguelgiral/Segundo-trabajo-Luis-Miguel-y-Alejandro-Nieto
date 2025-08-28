
package lagartija;

public class Lagartija1 {
    int estomago;
    boolean viva;
    
    public Lagartija1(int estomago, boolean viva){
        this.estomago = 0;
        this.viva=true;
          
    }
    public void comer(MoscasVerdes m2){
        estomago+= m2.getvalor();
        actualizarVida();
    }
    public void comer(MoscasAzules m1){
        estomago+= m1.getvalor();
        actualizarVida();
    }
    public void comer(Donas d){
        estomago+=d.getvalor();
        actualizarVida();
    }
    public void actualizarVida(){
        if(estomago < 0){
            viva = false;
        }else{
            viva = true;
        }
    }
    public int getestomago(){
        return estomago;
    }
    public boolean getviva(){
        return viva;
    }
    public boolean getllena(){
        return estomago >= 10;
    }
    
}
