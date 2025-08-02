package controller;

public interface ICtrl {
    /**
     * Inicia a execução do caso de uso, tipicamente criando e exibindo uma janela.
     */
    void iniciar();

    /**
     * Finaliza a execução do caso de uso, fechando a janela e notificando o pai, se necessário.
     */
    void finalizar();
    
    /**
     * Retorna um objeto de dados que possa ter sido produzido pelo caso de uso.
     */
    Object getBemTangivel();
}