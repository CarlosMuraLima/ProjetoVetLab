package FakeDB;

import java.util.ArrayList;

import Dominio.Colaborador;

public class ColaboradorFakeDB extends AbsFakeDB<Colaborador>{

    @Override
    protected void AutoPreencher() {
        if (this.instancia == null){
            this.instancia = new ArrayList<>();
        }
        this.instancia.add(new Colaborador(89, "Luizinho", "77777777707", "luizinho@outlook.com", 575674.43,"34436745765"));
        this.instancia.add(new Colaborador(75, "Pedroso", "77773347707", "pedrinho@outlook.com", 5575674.43,"3864745765"));
    }
    
    public ColaboradorFakeDB(){
        super();
    }
}
