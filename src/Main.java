import java.util.ArrayList;
import java.util.List;

class Colaborador {
    String nome;
    String cargo;

    Colaborador(String nome, String cargo) {
        this.nome = nome;
        this.cargo = cargo;
    }
}

class Tarefa {
    String descricao;
    String status;
    Colaborador responsavel;

    Tarefa(String descricao, Colaborador responsavel) {
        this.descricao = descricao;
        this.responsavel = responsavel;
        this.status = "Em andamento";
    }

    void concluir() {
        this.status = "Concluída";
    }
}

class Projeto {
    String nome;
    String prazo;
    List<Tarefa> tarefas = new ArrayList<>();

    Projeto(String nome, String prazo) {
        this.nome = nome;
        this.prazo = prazo;
    }

    void adicionarTarefa(Tarefa tarefa) {
        tarefas.add(tarefa);
    }

    void mostrarRelatorio() {
        System.out.println("Projeto: " + nome);
        System.out.println("Prazo: " + prazo);
        System.out.println("\nTarefas:");

        for (Tarefa tarefa : tarefas) {
            System.out.println("- " + tarefa.descricao);
            System.out.println("Responsável: " + tarefa.responsavel.nome + " - " + tarefa.responsavel.cargo);
            System.out.println("Status: " + tarefa.status);
            System.out.println();
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Colaborador ana = new Colaborador("Ana", "Analista de Sistemas");
        Colaborador joao = new Colaborador("João", "Desenvolvedor");
        Colaborador maria = new Colaborador("Maria", "Designer de Interface");

        Projeto projeto = new Projeto("Sistema de Gestão de Projetos e Equipes", "05/06/2026");

        Tarefa tarefa1 = new Tarefa("Levantar os requisitos do sistema", ana);
        Tarefa tarefa2 = new Tarefa("Desenvolver as funcionalidades principais", joao);
        Tarefa tarefa3 = new Tarefa("Criar a interface do sistema", maria);

        tarefa1.concluir();

        projeto.adicionarTarefa(tarefa1);
        projeto.adicionarTarefa(tarefa2);
        projeto.adicionarTarefa(tarefa3);

        projeto.mostrarRelatorio();
    }
}