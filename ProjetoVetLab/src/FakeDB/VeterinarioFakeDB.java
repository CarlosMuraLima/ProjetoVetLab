package FakeDB;

import java.util.ArrayList;

import Dominio.Veterinario;

public class VeterinarioFakeDB extends AbsFakeDB<Veterinario> {

    @Override
    protected void AutoPreencher() {
        if (this.instancia == null){
            this.instancia = new ArrayList<>();
        }

        this.instancia.add(new Veterinario(46,  "Kaique", "84523845905", "kaique123@gmail.com", "7523342058", "343573463"));
        this.instancia.add(new Veterinario(47,  "Kaido", "8452384905", "kaido123@gmail.com", "752334058", "33573463"));
        this.instancia.add(new Veterinario(48,  "Kaiu", "845113845905", "kaiu123@gmail.com", "75238342058", "3453573463"));

    }
    public VeterinarioFakeDB(){
        super();
    }
}
