/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

import javax.annotation.processing.Messager;

/**
 *
 * @author ADMIN
 */
public class InvalidPhoneNumberLengthException extends Exception{
      public InvalidPhoneNumberLengthException(String msg){
          super(msg);
      }
      
      public static void InvalidPhoneNumberLengthException(String phone)
              throws InvalidPhoneNumberLengthException{
          if(phone.matches(".*[^a-zA-Z0-9\\s].*"))    {
              throw new InvalidPhoneNumberLengthException("Sdt khong duoc chua ki tu dac biet");
          }
          
          if(phone.trim().length() != 10){
                      throw new InvalidPhoneNumberLengthException("Phai co do dai 10 chu so");
                  }
                  
                  for (int i = 0; i < phone.length(); i++) {
              if(Character.isAlphabetic(phone.charAt(i))){
                  throw new InvalidPhoneNumberLengthException("sdt khong duoc chua ki tu");
              } else if(Character.isWhitespace(phone.charAt(i))){
                  throw new InvalidPhoneNumberLengthException("Sdt khong duoc chua khoang trang");
              }
          }
              }
      
}
