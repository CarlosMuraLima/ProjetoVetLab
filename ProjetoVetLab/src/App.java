import java.util.ArrayList;

import Dominio.Veterinario;

import Repositorio.VeterinarioRepositorio;


public class App {
    public static void main(String[] args) throws Exception {
        VeterinarioRepositorio veteri = new VeterinarioRepositorio();
        ArrayList<Veterinario> veterinarios = veteri.readAll();
        for (Veterinario veterinario : veterinarios) {
            System.out.println("Codigo: " + veterinario.getCodigo());
            System.out.println("Nome: " + veterinario.getNome());
            System.out.println("CPF: " + veterinario.getCpf());
            System.out.println("Email: " + veterinario.getEmail());
            System.out.println("RG: " + veterinario.getRg());
            System.out.println("regCRMV: " + veterinario.getRegCRMV());
            
        }
    }
}
