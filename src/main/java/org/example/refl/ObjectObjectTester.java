package org.example.refl;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.example.Pessoa;

public class ObjectObjectTester {
  public static void main(String[] args) throws JsonProcessingException {
    Pessoa pessoa = new Pessoa(1L, "João", "1234");
    ObjectToJson objectToJson = new ObjectToJson();
    System.out.println(objectToJson.tranformToJson(pessoa));


  }
}
