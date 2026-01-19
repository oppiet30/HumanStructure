/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package human.basic.blood.org;

/**
 *
 * @author Tom
 */
public class Polymorphonucleocytes extends Granulocytes{
    private Basophils pBasophils= new Basophils();
    private Neutrophils pNeutrophils=new Neutrophils();
    private Eosinophils pEosinophils= new Eosinophils();

    /**
     * @return the pBasophils
     */
    public Basophils getpBasophils() {
        return pBasophils;
    }

    /**
     * @param pBasophils the pBasophils to set
     */
    public void setpBasophils(Basophils pBasophils) {
        this.pBasophils = pBasophils;
    }

    /**
     * @return the pNeutrophils
     */
    public Neutrophils getpNeutrophils() {
        return pNeutrophils;
    }

    /**
     * @param pNeutrophils the pNeutrophils to set
     */
    public void setpNeutrophils(Neutrophils pNeutrophils) {
        this.pNeutrophils = pNeutrophils;
    }

    /**
     * @return the pEosinophils
     */
    public Eosinophils getpEosinophils() {
        return pEosinophils;
    }

    /**
     * @param pEosinophils the pEosinophils to set
     */
    public void setpEosinophils(Eosinophils pEosinophils) {
        this.pEosinophils = pEosinophils;
    }
    
}
