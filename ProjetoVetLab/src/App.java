import java.util.ArrayList;

import Dominio.Colaborador;

import Repositorio.ColaboradorRepositorio;


public class App {
    public static void main(String[] args) throws Exception {
        ColaboradorRepositorio colabo = new ColaboradorRepositorio();
        ArrayList<Colaborador> colaboradores = colabo.readAll();
        for (Colaborador colaborador : colaboradores) {
            System.out.println("Codigo: " + colaborador.getCodigo());
            System.out.println("Nome: " + colaborador.getNome());
            System.out.println("CPF: " + colaborador.getCpf());
            System.out.println("Email: " + colaborador.getEmail());
            System.out.println("Salario: " + colaborador.getSalario());
            System.out.println("Matricula: " + colaborador.getMatricula());
            
        }
    }
}
