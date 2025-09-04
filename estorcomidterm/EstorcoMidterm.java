/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package estorcomidterm;

/**
 *
 * @author User
 */
public class EstorcoMidterm {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         
        Vegetable v1 = new Vegetable ("Talong", 80, "Small", 4);
        Vegetable v2 = new Vegetable ("Ampalaya", 70, "Small", 5);
        Vegetable v3 = new Vegetable ("Okra", 40, "Small", 3);
        Vegetable v4 = new Vegetable ("Cavage", 50, "Large",2);
        
        Vegetable[] v = new Vegetable[100];
        Array arr = new Array (v);
        
        arr.addElement(v1);
        arr.addElement(v2);
        arr.addElement(v3);
        arr.addElement(v4);
        arr.showAllElement();
        
    }
    }
    

