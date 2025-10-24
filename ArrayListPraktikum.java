/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package arraylistpraktikum;
import java.util.*;

public class ArrayListPraktikum {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        ArrayList arr = new ArrayList();
        arr.add("Cindy");
        arr.add("Bob");
        arr.add("Emily");
        arr.add("20");
        arr.add(null);
        
        Object removedValue = arr.remove(0);
        System.out.println("Value yang di hapus "+ removedValue);
        System.out.println(arr);
        
        
        ArrayList arr1 = new ArrayList();
        arr.add("Cindy");
        arr.add("Bob");
        arr.add("Emily");
        arr.add("20");
        arr.add(null);
        System.out.println(arr1);
        System.out.println("Element yang terambil: ");
//        for (int i = 0; i < arr1.size(); i++) {
//            System.out.println(arr1.get(i) + " ");
//        }
        arr.addAll(arr1);
//        System.out.println(arr1);
        
        
        ArrayList<Integer> nilaiMahasiswa = new ArrayList();
        nilaiMahasiswa.add(90);
        nilaiMahasiswa.add(88);
        nilaiMahasiswa.add(95);
        nilaiMahasiswa.add(92);
        System.out.println(nilaiMahasiswa);
        nilaiMahasiswa.sort(null);
        System.out.println(nilaiMahasiswa);
    }
    
}
