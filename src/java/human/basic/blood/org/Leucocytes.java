/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package human.basic.blood.org;

/**
 *
 * @author Tom
 */
public class Leucocytes {
  
    private Arganulocytes pArganulocytes= new Arganulocytes();
    private Granulocytes pGranulocytes=new Granulocytes();

    /**
     * @return the pArganulocytes
     */
    public Arganulocytes getpArganulocytes() {
        return pArganulocytes;
    }

    /**
     * @param pArganulocytes the pArganulocytes to set
     */
    public void setpArganulocytes(Arganulocytes pArganulocytes) {
        this.pArganulocytes = pArganulocytes;
    }

    /**
     * @return the pGranulocytes
     */
    public Granulocytes getpGranulocytes() {
        return pGranulocytes;
    }

    /**
     * @param pGranulocytes the pGranulocytes to set
     */
    public void setpGranulocytes(Granulocytes pGranulocytes) {
        this.pGranulocytes = pGranulocytes;
    }
    
}
