/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package estorcomidterm;

/**
 *
 * @author User
 */

public class Array extends Object {
    Object[] lists;
    int count;
    
    public Array(Object[] lists) {
        this.lists = lists;
        count = 0;
    }
    
    
    
    public void addElement(Object o){
        lists[count] = o;
        count += 1;
    }
    
    public void addElementAfter(Object o, int index){
        shiftToRight(index);
        lists[index +1] = o;
        count +=1;
    }
    
    public void delete(){
        count -=1;
        lists[count] = null;
    }
    
    public void deleteElement(int index){
        lists[index] = null;
       shiftToLeft(index);
        count -= 1;   
    }
    
    public void showAllElement(){
        for (Object list : lists) {
            if (list != null){
            System.out.println(list);
        }
    }
 }
    
   public int findElement(Object o){
       for (int i = 0; i < count; i++) {
           if (o == lists[i]) {
            return i;   
           }
       }
        return -1;
    }

    private void shiftToLeft(int index) {
       for (int i = index; i < count; i++){
           lists[index] = lists[index + 1];
       }
    }

    private void shiftToRight(int index) {
        for (int i = count; i > index; i--) {
            lists[i] = lists[i-1];
        }
    }
    
}
    
    

      
    
