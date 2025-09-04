/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package estorcomidterm;

/**
 *
 * @author User
 */
public class Vegetable {
    public Object name;
    public double price;
    public Object types;
    public double weight;
    
    public Vegetable(Object name,double price, Object types,int weight) {
        this.name = name;
        this.price = price;
        this.types = types;
        this.weight = weight;
    }
    
    public Vegetable() {
        
    }
     @Override
   public String toString (){
       String info = String.format("Name: %s  \n"
               + "Price: %.2f \n"
               + "Types: %.2f \n"
               + "Weight: %.2f \n", name, price,types, weight);
       return info;
       
    }
      
}
