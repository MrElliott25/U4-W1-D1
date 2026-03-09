public class Esercizio3 {
    public static void main(String[] args){
        System.out.println(perimetroRettengolo(4.5, 3.2));
        System.out.println(pariDispari((4)));
        System.out.println(perimetroTriangolo(6,3));
    }

    static double perimetroRettengolo(double a, double b){
        return a*b;
    }

    static int pariDispari(int numero){
        return numero%2;
    }

    static double perimetroTriangolo(double a, double b){
        return (a*b)/2;
    }
}
