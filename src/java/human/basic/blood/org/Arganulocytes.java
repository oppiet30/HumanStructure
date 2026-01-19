/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package human.basic.blood.org;

/**
 *
 * @author Tom
 */
public class Arganulocytes {
    private Lymphocytes pLymphocytes = new Lymphocytes();
    private Monocytes pMonocytes= new Monocytes();

    /**
     * @return the pLymphocytes
     */
    public Lymphocytes getpLymphocytes() {
        return pLymphocytes;
    }

    /**
     * @param pLymphocytes the pLymphocytes to set
     */
    public void setpLymphocytes(Lymphocytes pLymphocytes) {
        this.pLymphocytes = pLymphocytes;
    }

    /**
     * @return the pMonocytes
     */
    public Monocytes getpMonocytes() {
        return pMonocytes;
    }

    /**
     * @param pMonocytes the pMonocytes to set
     */
    public void setpMonocytes(Monocytes pMonocytes) {
        this.pMonocytes = pMonocytes;
    }
    
    
}
