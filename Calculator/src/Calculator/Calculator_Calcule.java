package Calculator;

public class Calculator_Calcule {

    private double nr1;
    private double nr2;
    private double rezultat;
    private String operator;

    public void setNr1(double nr1) {
        this.nr1 = nr1;
    }

    public void setNr2(double nr2) {
        this.nr2 = nr2;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public double getRezultat() {
        return rezultat;
    }

    public double calculeaza() throws ArithmeticException {
        switch (operator) {
            case "+": rezultat = nr1 + nr2; break;
            case "-": rezultat = nr1 - nr2; break;
            case "*": rezultat = nr1 * nr2; break;
            case "/":
                if (nr2 == 0) {
                    throw new ArithmeticException("Alo Împărțire la zero domnu");
                }
                rezultat = nr1 / nr2;
                break;
            default:
                rezultat = 0;
                break;
        }
        rezultat = Math.round(rezultat * 100.0) / 100.0;
        return rezultat;
    }
    
    
}
