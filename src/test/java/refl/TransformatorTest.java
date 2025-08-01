package refl;

import org.example.Endereco;
import org.example.Pessoa;
import org.example.PessoaDTO;
import org.example.refl.Transformator;
import org.junit.jupiter.api.Test;


import java.lang.reflect.InvocationTargetException;

import static org.junit.jupiter.api.Assertions.*;

public class TransformatorTest {


  Pessoa pessoa = new Pessoa(1L, "João", "1234");
  Endereco endereco = new Endereco(123, "Rua A");

  @Test
  void shouldrefletionTest() throws ClassNotFoundException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
    Transformator transformator = new Transformator();
    PessoaDTO pessoaDTO = transformator.transform(pessoa);

    assertInstanceOf(PessoaDTO.class, pessoaDTO);
    assertEquals(pessoa.getNome(), pessoaDTO.getNome());
    assertEquals(pessoa.getCpf(), pessoaDTO.getCpf());
  }

  @Test
  void shouldNotTransform() {
    assertThrows(ClassNotFoundException.class, () -> {
      Transformator transformator = new Transformator();
      transformator.transform(endereco);
    });
  }

  @Test
  void shouldTransformWhenSomeFieldIsNull() throws ClassNotFoundException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
    Pessoa pessoaSemCPF = new Pessoa("João");
    Transformator transformator = new Transformator();
    PessoaDTO pessoaDTOSemCPF = transformator.transform(pessoaSemCPF);
    assertEquals(pessoa.getNome(), pessoaDTOSemCPF.getNome());
    assertNull(pessoaDTOSemCPF.getCpf());
  }
}
