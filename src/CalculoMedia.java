public class CalculoMedia {
    public static double calcularMedia(double nota1, double nota2, double nota3) {
        double soma = 0;
        double media = 0;

        if (nota1 >= 0 && nota1 <= 10) {
            soma += nota1;
        }

        if (nota2 >= 0 && nota2 <= 10) {
            soma += nota2;
        }

        if (nota3 >= 0 && nota3 <= 10) {
            soma += nota3;
        }

        media = soma / 3.0;

        if (media > 7) {
            System.out.println("Aprovado com media " + media);
        } else if (media == 7) {
            System.out.println("Aprovado com media exata");
        } else {
            System.out.println("Reprovado com media " + media);
        }

        return media;
    }

    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.print("Digite a nota 1: ");
        double n1 = sc.nextDouble();
        System.out.print("Digite a nota 2: ");
        double n2 = sc.nextDouble();
        System.out.print("Digite a nota 3: ");
        double n3 = sc.nextDouble();
        calcularMedia(n1, n2, n3);

    }
}