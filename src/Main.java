public class Main {

    public static void main(String[] args) {

        Tarefa tarefa1 = new Tarefa("Estudar Conceito de Generics");
        Tarefa tarefa2 = new Tarefa("Fazer um exercicio de fixação");
        Tarefa tarefa3 = new Tarefa("Subir um repo e postar no Linkedln");

        No<Tarefa> no1 = new No<>(tarefa1);
        No<Tarefa> auxiliar = no1;
        No<Tarefa> no2 = new No<>(tarefa2);
        no1.setProximoNo(no2);
        No<Tarefa> no3 = new No<>(tarefa3);
        no2.setProximoNo(no3);

        while (auxiliar != null){
            System.out.println(auxiliar);
            auxiliar = auxiliar.getProximoNo();
        }

    }

}
