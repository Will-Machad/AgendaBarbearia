import java.time.LocalDateTime;
import java.util.*;
//criando uma class para os barbeiros

public class Barbeiros {

     //get(para pegar o valor do atributo privado)
     //set (para definir o valor do atributo privado)
    private String[] nomes;

    public String[] getNomes() {
        return nomes;
    }
     //O nome do objeto (this.nome) vai receber o valor do parâmetro nome
    private void setNomes(String[]  nomes){
        this.nomes = nomes;
    }

}

class Agendamento{

    private LocalDateTime[] agenda;

    public LocalDateTime[] getAgenda(){
        return agenda;
    }

    private void setAgenda(LocalDateTime[]agenda){
       this.agenda = agenda;
    }
}



