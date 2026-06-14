/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Main;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author ADMIN
 */
public class S14B4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        List<String> validPhone = new ArrayList<>();
        List<String> invalidPhone = new ArrayList<>();
        System.out.println("Nhap so dien thoai ngan cach nhau boi dau phay");
        String input = sc.nextLine();
        String[] phone = input.split(",");
        for (String s : phone) {
            try {
             InvalidPhoneNumberLengthException.InvalidPhoneNumberLengthException(s);
            validPhone.add(s);
            } catch (InvalidPhoneNumberLengthException e) {
                    invalidPhone.add(s);
            }
        }
        System.out.println("So dien thoai hop le");
        System.out.println(validPhone);
        System.out.println("So dien thoai khong hop le");
        System.out.println(invalidPhone);

    }
    
}
