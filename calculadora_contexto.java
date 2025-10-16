public final class calculadora_contexto {
    //Propriedade ´privada para conter a classe concreta
    private iEstrategia Estrategia;

    //Construtorr exigindo injeção de dependência para o contexto
    calculadora_contexto(iEstrategia Estrategia) {
        this.setEstrategia(Estrategia);
    }

    //Método para alterar a estratégia rodando
    public void setEstrategia(iEstrategia Estrategia) {
        this.Estrategia = Estrategia;
    }

    //Método que invoca a execução da estratégia 
    public double executar(double a, double b) {
        return this.Estrategia.calcular(a, b);
    }
}
