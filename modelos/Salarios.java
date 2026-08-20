package modelos;

public class Salarios{
  public Integer id_funcionario;
  public Integer num_funcionarios;
  public Float salario_atual;

  public Salarios(Integer id_funcionario, Integer num_funcionario, Float salario_atual){
    this.id_funcionario = id_funcionario;
    this.num_funcionarios = num_funcionarios;
    this.salario_atual = salario_atual;
  }
}