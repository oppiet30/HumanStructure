/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package human.basic.blood.org;

import structure.basic.org.Elements;

/**
 *
 * @author Tom
 */
public class Blood extends Elements {
  
    private Erythrocytes RedBloodCells= new Erythrocytes();
    private Thrombocytes BloodPlatelets = new Thrombocytes();
    private Leucocytes WhiteBloodCells = new Leucocytes();

    /**
     * @return the RedBloodCells
     */
    public Erythrocytes getRedBloodCells() {
        return RedBloodCells;
    }

    /**
     * @param RedBloodCells the RedBloodCells to set
     */
    public void setRedBloodCells(Erythrocytes RedBloodCells) {
        this.RedBloodCells = RedBloodCells;
    }

    /**
     * @return the BloodPlatelets
     */
    public Thrombocytes getBloodPlatelets() {
        return BloodPlatelets;
    }

    /**
     * @param BloodPlatelets the BloodPlatelets to set
     */
    public void setBloodPlatelets(Thrombocytes BloodPlatelets) {
        this.BloodPlatelets = BloodPlatelets;
    }

    /**
     * @return the WhiteBloodCells
     */
    public Leucocytes getWhiteBloodCells() {
        return WhiteBloodCells;
    }

    /**
     * @param WhiteBloodCells the WhiteBloodCells to set
     */
    public void setWhiteBloodCells(Leucocytes WhiteBloodCells) {
        this.WhiteBloodCells = WhiteBloodCells;
    }
    
}
