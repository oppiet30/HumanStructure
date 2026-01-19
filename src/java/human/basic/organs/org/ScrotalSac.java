/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package human.basic.organs.org;

/**
 *
 * @author Tom
 */
public class ScrotalSac extends ReproductiveOrgans{
    private String Gender="MALE";
    private Testes Left=new Testes();
    private Testes Right=new Testes();

    /**
     * @return the Gender
     */
    public String getGender() {
        return Gender;
    }

    /**
     * @param Gender the Gender to set
     */
    public void setGender(String Gender) {
        this.Gender = Gender;
    }

    /**
     * @return the Left
     */
    public Testes getLeft() {
        return Left;
    }

    /**
     * @param Left the Left to set
     */
    public void setLeft(Testes Left) {
        this.Left = Left;
    }

    /**
     * @return the Right
     */
    public Testes getRight() {
        return Right;
    }

    /**
     * @param Right the Right to set
     */
    public void setRight(Testes Right) {
        this.Right = Right;
    }
    
}
