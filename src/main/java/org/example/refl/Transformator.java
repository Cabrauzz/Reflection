package org.example.refl;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

public class Transformator {

  public <I, O> O transform(I input) throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException,
      InstantiationException, IllegalAccessException {
    Class<?> source = input.getClass();
    Class<?> target = Class.forName(source.getName() + "DTO");

    O targetClass = (O) target.getDeclaredConstructor().newInstance(); //classe que foi instanciada

    Field[] sourceFields = source.getDeclaredFields(); //pega os campos da classe de origem
    Field[] targetFields = target.getDeclaredFields(); //pega os campos da classe de destino

    Arrays.stream(sourceFields).forEach(sourceField -> {
      Arrays.stream(targetFields).forEach(targetField -> {
        if (sourceField.getName().equals(targetField.getName()) && sourceField.getType().equals(targetField.getType())) {
          sourceField.setAccessible(true);
          targetField.setAccessible(true);
          try {
            targetField.set(targetClass, sourceField.get(input));
          } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
          }
        }
      });
    });
    return targetClass;
  }

//  private void validateField(Field sourceField, Field targetField) {
//    if (sourceField.getName().equals(targetField.getName()) && sourceField.getType().equals(targetField.getType())) {
//      try {
//        sourceField.setAccessible(true);
//        targetField.setAccessible(true);
//        targetField.set(sourceField, sourceField.get(sourceField));
//      } catch (IllegalAccessException e) {
//        throw new RuntimeException("Error accessing field: " + sourceField.getName(), e);
//      }
//    }
//  }
}
