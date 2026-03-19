
public class Main {
    public static void main(String[] args) {
        Prova template = new Prova(
                "Prova SQL - Template",
                "TEMPLATE",
                "2026-03-10",
                "BASE"
        );

        template.adicionarQuestao(new Questao("Q1", "Select básico", 3));
        template.adicionarQuestao(new Questao("Q2", "Join entre tabelas", 3));
        template.adicionarQuestao(new Questao("Q3", "Subquery avançada", 4));

        System.out.println("TEMPLATE:");
        template.printResumo();

        Prova provaA = template.copiar();
        provaA.setTurma("2º INFO A");
        provaA.setData("2026-03-20");
        provaA.setVersao("V1");

        provaA.substituirQuestao("Q2",
                new Questao("Q2", "Nova questão de JOIN (diferente)", 3)
        );

        System.out.println("PROVA A:");
        provaA.printResumo();

        Prova provaB = template.copiar();
        provaB.setTurma("2º INFO B");
        provaB.setData("2026-03-21");
        provaB.setVersao("V1");

        provaB.substituirQuestao("Q3",
                new Questao("Q3", "Subquery avançada", 5)
        );

        System.out.println("PROVA B:");
        provaB.printResumo();

        System.out.println("TESTE DE CÓPIA PROFUNDA:");

        provaA.getQuestoes().get(0).setEnuciado("ALTERADO NA PROVA A");

        System.out.println("TEMPLATE (não pode mudar):");
        template.printResumo();

        System.out.println("PROVA A (alterada): ");
        provaA.printResumo();
    }
}

