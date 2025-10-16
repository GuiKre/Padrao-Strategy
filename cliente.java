public class cliente {
    public static void main(String[] args) {
        //Cenario: O programador de borda utiliza as estratégias disponíveis

        calculadora_contexto calculadora = new calculadora_contexto(new soma());
        System.out.println(calculadora.executar(10, 12));

        calculadora.setEstrategia(new multiplicacao());
        System.out.println(calculadora.executar(10, 12));

        calculadora.setEstrategia(new subtracao());
        System.out.println(calculadora.executar(10, 12));

        calculadora.setEstrategia(new divisao());
        System.out.println(calculadora.executar(10, 12));
    }
}
